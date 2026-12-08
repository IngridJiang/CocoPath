/**
 */
package tools.vitruv.methodologisttemplate.model.io;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Fire Damper Type</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getFireDamperType()
 * @model
 * @generated
 */
public enum FireDamperType implements Enumerator {
    /**
     * The '<em><b>MOTOR</b></em>' literal object.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #MOTOR_VALUE
     * @generated
     * @ordered
     */
    MOTOR(0, "MOTOR", "MOTOR"),

    /**
     * The '<em><b>FUSIBLE</b></em>' literal object.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #FUSIBLE_VALUE
     * @generated
     * @ordered
     */
    FUSIBLE(1, "FUSIBLE", "FUSIBLE");

    /**
     * The '<em><b>MOTOR</b></em>' literal value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #MOTOR
     * @model
     * @generated
     * @ordered
     */
    public static final int MOTOR_VALUE = 0;

    /**
     * The '<em><b>FUSIBLE</b></em>' literal value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #FUSIBLE
     * @model
     * @generated
     * @ordered
     */
    public static final int FUSIBLE_VALUE = 1;

    /**
     * An array of all the '<em><b>Fire Damper Type</b></em>' enumerators.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private static final FireDamperType[] VALUES_ARRAY = new FireDamperType[] {
        MOTOR, FUSIBLE,
    };

    /**
     * A public read-only list of all the '<em><b>Fire Damper Type</b></em>' enumerators.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public static final List<FireDamperType> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

    /**
     * Returns the '<em><b>Fire Damper Type</b></em>' literal with the specified literal value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param literal the literal.
     * @return the matching enumerator or <code>null</code>.
     * @generated
     */
    public static FireDamperType get(String literal) {
        for (int i = 0; i < VALUES_ARRAY.length; ++i) {
            FireDamperType result = VALUES_ARRAY[i];
            if (result.toString().equals(literal)) {
                return result;
            }
        }
        return null;
    }

    /**
     * Returns the '<em><b>Fire Damper Type</b></em>' literal with the specified name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param name the name.
     * @return the matching enumerator or <code>null</code>.
     * @generated
     */
    public static FireDamperType getByName(String name) {
        for (int i = 0; i < VALUES_ARRAY.length; ++i) {
            FireDamperType result = VALUES_ARRAY[i];
            if (result.getName().equals(name)) {
                return result;
            }
        }
        return null;
    }

    /**
     * Returns the '<em><b>Fire Damper Type</b></em>' literal with the specified integer value.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the integer value.
     * @return the matching enumerator or <code>null</code>.
     * @generated
     */
    public static FireDamperType get(int value) {
        switch (value) {
            case MOTOR_VALUE:
                return MOTOR;
            case FUSIBLE_VALUE:
                return FUSIBLE;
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
    private FireDamperType(int value, String name, String literal) {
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
} // FireDamperType
