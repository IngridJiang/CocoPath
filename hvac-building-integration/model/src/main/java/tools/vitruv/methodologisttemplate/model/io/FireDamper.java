/**
 */
package tools.vitruv.methodologisttemplate.model.io;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Fire Damper</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.FireDamper#getStatus <em>Status</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.FireDamper#getDamperType <em>Damper Type</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getFireDamper()
 * @model
 * @generated
 */
public interface FireDamper extends Component {
    /**
     * Returns the value of the '<em><b>Status</b></em>' attribute.
     * The literals are from the enumeration {@link tools.vitruv.methodologisttemplate.model.io.FireDamperStatus}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Status</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamperStatus
     * @see #setStatus(FireDamperStatus)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getFireDamper_Status()
     * @model
     * @generated
     */
    FireDamperStatus getStatus();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.FireDamper#getStatus <em>Status</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Status</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamperStatus
     * @see #getStatus()
     * @generated
     */
    void setStatus(FireDamperStatus value);

    /**
     * Returns the value of the '<em><b>Damper Type</b></em>' attribute.
     * The literals are from the enumeration {@link tools.vitruv.methodologisttemplate.model.io.FireDamperType}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Damper Type</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamperType
     * @see #setDamperType(FireDamperType)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getFireDamper_DamperType()
     * @model required="true"
     * @generated
     */
    FireDamperType getDamperType();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.FireDamper#getDamperType <em>Damper Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Damper Type</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamperType
     * @see #getDamperType()
     * @generated
     */
    void setDamperType(FireDamperType value);
} // FireDamper
