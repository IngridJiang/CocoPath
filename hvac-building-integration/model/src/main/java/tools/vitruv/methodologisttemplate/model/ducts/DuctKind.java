/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Duct Kind</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctKind()
 * @model
 * @generated
 */
public enum DuctKind implements Enumerator {
    /**
     * The '<em><b>SUPPLY AIR</b></em>' literal object.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #SUPPLY_AIR_VALUE
     * @generated
     * @ordered
     */
    SUPPLY_AIR(0, "SUPPLY_AIR", "SUPPLY_AIR"),

    /**
     * The '<em><b>EXHAUST AIR</b></em>' literal object.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #EXHAUST_AIR_VALUE
     * @generated
     * @ordered
     */
    EXHAUST_AIR(1, "EXHAUST_AIR", "EXHAUST_AIR"),

    /**
     * The '<em><b>SMOKE EXTRACTION</b></em>' literal object.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #SMOKE_EXTRACTION_VALUE
     * @generated
     * @ordered
     */
    SMOKE_EXTRACTION(2, "SMOKE_EXTRACTION", "SMOKE_EXTRACTION");

    /**
     * The '<em><b>SUPPLY AIR</b></em>' literal value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #SUPPLY_AIR
     * @model
     * @generated
     * @ordered
     */
    public static final int SUPPLY_AIR_VALUE = 0;

    /**
     * The '<em><b>EXHAUST AIR</b></em>' literal value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #EXHAUST_AIR
     * @model
     * @generated
     * @ordered
     */
    public static final int EXHAUST_AIR_VALUE = 1;

    /**
     * The '<em><b>SMOKE EXTRACTION</b></em>' literal value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #SMOKE_EXTRACTION
     * @model
     * @generated
     * @ordered
     */
    public static final int SMOKE_EXTRACTION_VALUE = 2;

    /**
     * An array of all the '<em><b>Duct Kind</b></em>' enumerators.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private static final DuctKind[] VALUES_ARRAY = new DuctKind[] {
        SUPPLY_AIR, EXHAUST_AIR, SMOKE_EXTRACTION,
    };

    /**
     * A public read-only list of all the '<em><b>Duct Kind</b></em>' enumerators.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public static final List<DuctKind> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

    /**
     * Returns the '<em><b>Duct Kind</b></em>' literal with the specified literal value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param literal the literal.
     * @return the matching enumerator or <code>null</code>.
     * @generated
     */
    public static DuctKind get(String literal) {
        for (int i = 0; i < VALUES_ARRAY.length; ++i) {
            DuctKind result = VALUES_ARRAY[i];
            if (result.toString().equals(literal)) {
                return result;
            }
        }
        return null;
    }

    /**
     * Returns the '<em><b>Duct Kind</b></em>' literal with the specified name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param name the name.
     * @return the matching enumerator or <code>null</code>.
     * @generated
     */
    public static DuctKind getByName(String name) {
        for (int i = 0; i < VALUES_ARRAY.length; ++i) {
            DuctKind result = VALUES_ARRAY[i];
            if (result.getName().equals(name)) {
                return result;
            }
        }
        return null;
    }

    /**
     * Returns the '<em><b>Duct Kind</b></em>' literal with the specified integer value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the integer value.
     * @return the matching enumerator or <code>null</code>.
     * @generated
     */
    public static DuctKind get(int value) {
        switch (value) {
            case SUPPLY_AIR_VALUE:
                return SUPPLY_AIR;
            case EXHAUST_AIR_VALUE:
                return EXHAUST_AIR;
            case SMOKE_EXTRACTION_VALUE:
                return SMOKE_EXTRACTION;
        }
        return null;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private final int value;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private final String name;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private final String literal;

    /**
     * Only this class can construct instances.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private DuctKind(int value, String name, String literal) {
        this.value = value;
        this.name = name;
        this.literal = literal;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getValue() {
        return value;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getLiteral() {
        return literal;
    }

    /**
     * Returns the literal value of the enumerator, which is its string representation.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String toString() {
        return literal;
    }
} // DuctKind
