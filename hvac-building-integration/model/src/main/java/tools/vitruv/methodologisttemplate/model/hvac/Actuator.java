/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Actuator</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Actuator#getActuatorType <em>Actuator Type</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getActuator()
 * @model
 * @generated
 */
public interface Actuator extends HVACComponent {
    /**
     * Returns the value of the '<em><b>Actuator Type</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Actuator Type</em>' attribute.
     * @see #setActuatorType(String)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getActuator_ActuatorType()
     * @model
     * @generated
     */
    String getActuatorType();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Actuator#getActuatorType <em>Actuator Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Actuator Type</em>' attribute.
     * @see #getActuatorType()
     * @generated
     */
    void setActuatorType(String value);
} // Actuator
