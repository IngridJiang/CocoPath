/**
 */
package tools.vitruv.methodologisttemplate.model.io;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Actuator</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Actuator#getActuatorType <em>Actuator Type</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Actuator#getControls <em>Controls</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getActuator()
 * @model
 * @generated
 */
public interface Actuator extends Component {
    /**
     * Returns the value of the '<em><b>Actuator Type</b></em>' attribute.
     * The literals are from the enumeration {@link tools.vitruv.methodologisttemplate.model.io.ActuatorType}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Actuator Type</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.io.ActuatorType
     * @see #setActuatorType(ActuatorType)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getActuator_ActuatorType()
     * @model required="true"
     * @generated
     */
    ActuatorType getActuatorType();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.Actuator#getActuatorType <em>Actuator Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Actuator Type</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.io.ActuatorType
     * @see #getActuatorType()
     * @generated
     */
    void setActuatorType(ActuatorType value);

    /**
     * Returns the value of the '<em><b>Controls</b></em>' reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.io.Component}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Controls</em>' reference list.
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getActuator_Controls()
     * @model
     * @generated
     */
    EList<Component> getControls();
} // Actuator
