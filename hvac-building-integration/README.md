# Case Study: HVAC-Ducts (transitive propagation)

This case study extends the hvacio example (IO automation and HVAC metamodels) with a third metamodel,
`ducts`. One user interaction in the first consistency preservation rule (CPR) decides what a second,
transitively triggered CPR creates in a different metamodel. CocoPath explores all paths through both CPRs.

## Motivation

**Symbolic execution.** In the brake case studies, every user input is checked in the CPR that asks for it.
Here, the input is checked twice: by `io2hvac`, which writes it to the hvac model, and by `hvac2ducts`,
which reads it from there and writes to the ducts model. Path exploration therefore has to follow the
input through an intermediate model. Galette keeps the taint tag on `hvac::Position.x`, so constraints from
both CPRs end up on the same symbolic variable. `hvac2ducts` also asks a second question, but only on some
paths, so the number of symbolic variables differs between paths.

**Domain.** Fire dampers belong where a duct crosses a fire wall. Placing one requires a duct at that
position, of a kind that takes fire dampers, and without a damper at that wall already. If no duct runs
there, a new one has to be laid out. These rules give `hvac2ducts` several branch points that depend on the
user input. *DRAFT: the domain rules are simplified and not checked against standards (e.g., DIN EN 1366-2).*

## Metamodels and CPRs

| Metamodel | Role |
|---|---|
| `io` | automation view: `AutomationSystem` with `FireDamper` components |
| `hvac` | functional view: `AirSystem`, `Room`, `Duct`, `FireDamper` with `Position` |
| `ducts` | installation view: `DuctNetwork` with `Room`, `FireWall`, `DuctSegment` (kind: supply air, exhaust air, smoke extraction), `DamperPlacement`, `ComplianceIssue` |

1. **`io2hvac`** (`CreateAndInsertFireDamperRoutine`): inserting an `io::FireDamper` asks for x, y and z.
   x becomes the symbolic variable `CreateAndInsertFireDamperRoutine:execute:fireDamperX_fd1`
   (domain [-1, 1001]). A valid x lies in the room and in the hvac duct (`0 <= x <= 1000`,
   `100 <= x <= 700`); otherwise x falls back to 0. The result is written to `hvac::Position.x`.
2. **`hvac2ducts`** (`PlaceFireDamperRoutine`), triggered by the new `hvac::FireDamper`
   (`TRANSITIVE_CYCLIC`), reads x and applies four rules:
   1. the damper must sit at a fire wall;
   2. the segment there must not be a smoke extraction duct (it needs a smoke control damper);
   3. a segment has at most one damper per fire wall;
   4. if no segment runs at x, the user chooses how to lay out a new one (symbolic variable
      `PlaceFireDamperRoutine:updateModels:ductChoice_fd1`, domain [-1, 2]):
      - 0: extend the nearest compatible segment that ends at most 100 before the wall;
      - 1: lay a new segment from the room border through the wall to an outlet 30 behind it, which must
        end inside the next room;
      - other values are invalid.

A valid placement creates a `DamperPlacement`; a violated rule creates a `ComplianceIssue`. The hvac
model treats the duct [100, 700] as one functional duct, while the ducts model may still have gaps in its
installation layout. This is why rule 4 can apply to an x that `io2hvac` accepts.

The reactions are kept in `consistency/src/main/reactions/` for reference. The build uses the generated
Java in `consistency/src/main/java`, where both routines carry hand-added `SymbolicHooks` calls.

## Scenarios

Duct kind, occupancy and layout are concrete model data, not symbolic inputs. To reach every rule
outcome, `Test.SCENARIOS` defines three duct networks, and the exploration runs once per scenario. The
hvac model is the same in all of them (room length 1000, hvac duct [100, 700]). Fire walls are 20 thick,
and rooms lie between them.

| Scenario | Fire walls (x) | S1 | S2 | Tests |
|---|---|---|---|---|
| baseline | 200, 300, 450, 600 | supply air [100, 380], damper at W1 | smoke extraction [520, 700] | occupied wall, valid placement, merge, new duct, smoke extraction |
| smoke-first | 200, 300, 450, 600 | smoke extraction [100, 380] | supply air [520, 700] | smoke extraction in S1, no compatible duct to merge with |
| tight | 200, 300, 450, 490 | exhaust air [100, 340], damper at W2 | exhaust air [480, 700] | exhaust air, merge gap too large (110), room too short for an outlet |

Layout of the baseline scenario along x (one character = 20; `*` = existing damper):

```
x      0    100  200  300  400  500  600  700  800  900  1000
walls            W1   W2     W3      W4
                 ||   ||     ||      ||
S1          [====*========]
S2                               [========]
```

In every scenario, W3 lies outside all segments, so the branch structure is the same and only the outcomes
differ.

## Paths

Each scenario yields 15 paths, 45 in total. A path is a distinct sequence of branch outcomes, so several
paths can end in the same outcome.

| # | x | choice | baseline | smoke-first | tight |
|---|---|---|---|---|---|
| 1 | x < 0 | – | not at a fire wall | same | same |
| 2 | x > 1000 | – | not at a fire wall | same | same |
| 3 | 0 <= x < 100 | – | not at a fire wall | same | same |
| 4 | 700 < x <= 1000 | – | not at a fire wall | same | same |
| 5 | 100 <= x < 200 | – | not at a fire wall | same | same |
| 6 | W1 [200, 220] | – | S1 already has a damper | smoke extraction duct | placed in S1 |
| 7 | 220 < x < 300 | – | not at a fire wall | same | same |
| 8 | W2 [300, 320] | – | placed in S1 | smoke extraction duct | S1 already has a damper |
| 9 | 320 < x < 450 | – | not at a fire wall | same | same |
| 10 | W3 [450, 470] | 0 | placed in segment merged with S1 | no compatible duct to merge with | no compatible duct to merge with |
| 11 | W3 [450, 470] | 1 | placed in new segment | placed in new segment | room too short for an outlet |
| 12 | W3 [450, 470] | other | invalid choice | invalid choice | invalid choice |
| 13 | between W3 and W4 | – | not at a fire wall | same | same |
| 14 | W4 | – | smoke extraction duct | placed in S2 | placed in S2 |
| 15 | after W4, x <= 700 | – | not at a fire wall | same | same |

W4 lies at [600, 620] in baseline and smoke-first and at [490, 510] in tight; paths 13 and 15 shift
accordingly.

Paths 1–4 fail in `io2hvac`, which replaces x with the untainted constant 0, so `hvac2ducts` records no
constraint on them. Paths 5–15 carry constraints from both CPRs on the same variable. Only paths 10–12 ask
the second question and carry constraints on the choice variable.

`PathExplorer.exploreAllBranches` finds these paths by generational search: it negates every branch after
its unchanged prefix and solves with Z3. Z3 tends to return boundary values, e.g. x = 200, 221 or 450.
Each scenario takes 16 executions, because x = 321 runs twice with different choice values and the same
constraints; the duplicate is discarded.

## Running

```bash
cd knarr-runtime
./run-symbolic-execution-adapted.sh --hvac      # or: .\run-symbolic-execution-adapted.ps1 -Hvac
```

The script builds this module, selects it in `knarr-runtime/pom.xml` (`switch-dependency.py hvac`) and
runs `AutomaticHvacPathExploration`. Output in `knarr-runtime/`:

- `execution_paths_hvac.json`: all 45 paths, with `scenario` as an index into `Test.scenarioNames()`;
- `execution_paths_hvac_<scenario>.json`: paths of one scenario;
- `galette-output-hvac-<scenario>-<x>_<choice>/`: merged models and `outcome.txt` per execution.

## Limitations

- The ducts model is one-dimensional (x only); y and z are fixed at 50.
- The merge gap (100) and outlet length (30) are illustrative values, not domain values.
- Duct kind, occupancy and layout are covered by fixed scenarios, not explored symbolically.
- `hvac2ducts` only reacts to inserted dampers; moving or deleting a damper is not propagated.
