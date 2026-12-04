/**
 */
package tools.vitruv.methodologisttemplate.model.building.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.impl.EPackageImpl;
import tools.vitruv.methodologisttemplate.model.building.Building;
import tools.vitruv.methodologisttemplate.model.building.BuildingFactory;
import tools.vitruv.methodologisttemplate.model.building.BuildingPackage;
import tools.vitruv.methodologisttemplate.model.building.ComplianceIssue;
import tools.vitruv.methodologisttemplate.model.building.FireCompartment;
import tools.vitruv.methodologisttemplate.model.building.FireWall;
import tools.vitruv.methodologisttemplate.model.building.WallPenetration;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class BuildingPackageImpl extends EPackageImpl implements BuildingPackage {
    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass buildingEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass fireCompartmentEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass fireWallEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass wallPenetrationEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass complianceIssueEClass = null;

    /**
     * Creates an instance of the model <b>Package</b>, registered with
     * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
     * package URI value.
     * <p>Note: the correct way to create the package is via the static
     * factory method {@link #init init()}, which also performs
     * initialization of the package, or returns the registered package,
     * if one already exists.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.emf.ecore.EPackage.Registry
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#eNS_URI
     * @see #init()
     * @generated
     */
    private BuildingPackageImpl() {
        super(eNS_URI, BuildingFactory.eINSTANCE);
    }
    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private static boolean isInited = false;

    /**
     * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
     *
     * <p>This method is used to initialize {@link BuildingPackage#eINSTANCE} when that field is accessed.
     * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #eNS_URI
     * @see #createPackageContents()
     * @see #initializePackageContents()
     * @generated
     */
    public static BuildingPackage init() {
        if (isInited) return (BuildingPackage) EPackage.Registry.INSTANCE.getEPackage(BuildingPackage.eNS_URI);

        // Obtain or create and register package
        Object registeredBuildingPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
        BuildingPackageImpl theBuildingPackage = registeredBuildingPackage instanceof BuildingPackageImpl
                ? (BuildingPackageImpl) registeredBuildingPackage
                : new BuildingPackageImpl();

        isInited = true;

        // Create package meta-data objects
        theBuildingPackage.createPackageContents();

        // Initialize created meta-data
        theBuildingPackage.initializePackageContents();

        // Mark meta-data to indicate it can't be changed
        theBuildingPackage.freeze();

        // Update the registry and return the package
        EPackage.Registry.INSTANCE.put(BuildingPackage.eNS_URI, theBuildingPackage);
        return theBuildingPackage;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getBuilding() {
        return buildingEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getBuilding_Name() {
        return (EAttribute) buildingEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getBuilding_Compartments() {
        return (EReference) buildingEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getBuilding_Walls() {
        return (EReference) buildingEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getBuilding_Issues() {
        return (EReference) buildingEClass.getEStructuralFeatures().get(3);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getFireCompartment() {
        return fireCompartmentEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireCompartment_Name() {
        return (EAttribute) fireCompartmentEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getFireWall() {
        return fireWallEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireWall_Id() {
        return (EAttribute) fireWallEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireWall_PositionX() {
        return (EAttribute) fireWallEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireWall_Thickness() {
        return (EAttribute) fireWallEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireWall_FireResistanceMinutes() {
        return (EAttribute) fireWallEClass.getEStructuralFeatures().get(3);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getFireWall_Separates() {
        return (EReference) fireWallEClass.getEStructuralFeatures().get(4);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getFireWall_Penetrations() {
        return (EReference) fireWallEClass.getEStructuralFeatures().get(5);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getWallPenetration() {
        return wallPenetrationEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getWallPenetration_HvacElementId() {
        return (EAttribute) wallPenetrationEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getWallPenetration_Y() {
        return (EAttribute) wallPenetrationEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getWallPenetration_Z() {
        return (EAttribute) wallPenetrationEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getComplianceIssue() {
        return complianceIssueEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getComplianceIssue_ElementId() {
        return (EAttribute) complianceIssueEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getComplianceIssue_Message() {
        return (EAttribute) complianceIssueEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public BuildingFactory getBuildingFactory() {
        return (BuildingFactory) getEFactoryInstance();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private boolean isCreated = false;

    /**
     * Creates the meta-model objects for the package.  This method is
     * guarded to have no affect on any invocation but its first.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public void createPackageContents() {
        if (isCreated) return;
        isCreated = true;

        // Create classes and their features
        buildingEClass = createEClass(BUILDING);
        createEAttribute(buildingEClass, BUILDING__NAME);
        createEReference(buildingEClass, BUILDING__COMPARTMENTS);
        createEReference(buildingEClass, BUILDING__WALLS);
        createEReference(buildingEClass, BUILDING__ISSUES);

        fireCompartmentEClass = createEClass(FIRE_COMPARTMENT);
        createEAttribute(fireCompartmentEClass, FIRE_COMPARTMENT__NAME);

        fireWallEClass = createEClass(FIRE_WALL);
        createEAttribute(fireWallEClass, FIRE_WALL__ID);
        createEAttribute(fireWallEClass, FIRE_WALL__POSITION_X);
        createEAttribute(fireWallEClass, FIRE_WALL__THICKNESS);
        createEAttribute(fireWallEClass, FIRE_WALL__FIRE_RESISTANCE_MINUTES);
        createEReference(fireWallEClass, FIRE_WALL__SEPARATES);
        createEReference(fireWallEClass, FIRE_WALL__PENETRATIONS);

        wallPenetrationEClass = createEClass(WALL_PENETRATION);
        createEAttribute(wallPenetrationEClass, WALL_PENETRATION__HVAC_ELEMENT_ID);
        createEAttribute(wallPenetrationEClass, WALL_PENETRATION__Y);
        createEAttribute(wallPenetrationEClass, WALL_PENETRATION__Z);

        complianceIssueEClass = createEClass(COMPLIANCE_ISSUE);
        createEAttribute(complianceIssueEClass, COMPLIANCE_ISSUE__ELEMENT_ID);
        createEAttribute(complianceIssueEClass, COMPLIANCE_ISSUE__MESSAGE);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private boolean isInitialized = false;

    /**
     * Complete the initialization of the package and its meta-model.  This
     * method is guarded to have no affect on any invocation but its first.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public void initializePackageContents() {
        if (isInitialized) return;
        isInitialized = true;

        // Initialize package
        setName(eNAME);
        setNsPrefix(eNS_PREFIX);
        setNsURI(eNS_URI);

        // Create type parameters

        // Set bounds for type parameters

        // Add supertypes to classes

        // Initialize classes, features, and operations; add parameters
        initEClass(
                buildingEClass, Building.class, "Building", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getBuilding_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                1,
                1,
                Building.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getBuilding_Compartments(),
                this.getFireCompartment(),
                null,
                "compartments",
                null,
                0,
                -1,
                Building.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                IS_COMPOSITE,
                !IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getBuilding_Walls(),
                this.getFireWall(),
                null,
                "walls",
                null,
                0,
                -1,
                Building.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                IS_COMPOSITE,
                !IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getBuilding_Issues(),
                this.getComplianceIssue(),
                null,
                "issues",
                null,
                0,
                -1,
                Building.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                IS_COMPOSITE,
                !IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                fireCompartmentEClass,
                FireCompartment.class,
                "FireCompartment",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getFireCompartment_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                1,
                1,
                FireCompartment.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                fireWallEClass, FireWall.class, "FireWall", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getFireWall_Id(),
                ecorePackage.getEString(),
                "id",
                null,
                1,
                1,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getFireWall_PositionX(),
                ecorePackage.getEInt(),
                "positionX",
                null,
                1,
                1,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getFireWall_Thickness(),
                ecorePackage.getEInt(),
                "thickness",
                null,
                1,
                1,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getFireWall_FireResistanceMinutes(),
                ecorePackage.getEInt(),
                "fireResistanceMinutes",
                null,
                0,
                1,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getFireWall_Separates(),
                this.getFireCompartment(),
                null,
                "separates",
                null,
                0,
                2,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getFireWall_Penetrations(),
                this.getWallPenetration(),
                null,
                "penetrations",
                null,
                0,
                -1,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                IS_COMPOSITE,
                !IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                wallPenetrationEClass,
                WallPenetration.class,
                "WallPenetration",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getWallPenetration_HvacElementId(),
                ecorePackage.getEString(),
                "hvacElementId",
                null,
                0,
                1,
                WallPenetration.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getWallPenetration_Y(),
                ecorePackage.getEInt(),
                "y",
                null,
                0,
                1,
                WallPenetration.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getWallPenetration_Z(),
                ecorePackage.getEInt(),
                "z",
                null,
                0,
                1,
                WallPenetration.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                complianceIssueEClass,
                ComplianceIssue.class,
                "ComplianceIssue",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getComplianceIssue_ElementId(),
                ecorePackage.getEString(),
                "elementId",
                null,
                0,
                1,
                ComplianceIssue.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getComplianceIssue_Message(),
                ecorePackage.getEString(),
                "message",
                null,
                0,
                1,
                ComplianceIssue.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        // Create resource
        createResource(eNS_URI);
    }
} // BuildingPackageImpl
