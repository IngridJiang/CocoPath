/**
 */
package tools.vitruv.methodologisttemplate.model.io;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Sensor</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Sensor#getSensorType <em>Sensor Type</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Sensor#getUnit <em>Unit</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Sensor#getMonitors <em>Monitors</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getSensor()
 * @model
 * @generated
 */
public interface Sensor extends Component {
    /**
     * Returns the value of the '<em><b>Sensor Type</b></em>' attribute.
     * The literals are from the enumeration {@link tools.vitruv.methodologisttemplate.model.io.SensorType}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Sensor Type</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.io.SensorType
     * @see #setSensorType(SensorType)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getSensor_SensorType()
     * @model required="true"
     * @generated
     */
    SensorType getSensorType();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.Sensor#getSensorType <em>Sensor Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Sensor Type</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.io.SensorType
     * @see #getSensorType()
     * @generated
     */
    void setSensorType(SensorType value);

    /**
     * Returns the value of the '<em><b>Unit</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Unit</em>' attribute.
     * @see #setUnit(String)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getSensor_Unit()
     * @model
     * @generated
     */
    String getUnit();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.Sensor#getUnit <em>Unit</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Unit</em>' attribute.
     * @see #getUnit()
     * @generated
     */
    void setUnit(String value);

    /**
     * Returns the value of the '<em><b>Monitors</b></em>' reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.io.Component}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Monitors</em>' reference list.
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getSensor_Monitors()
     * @model
     * @generated
     */
    EList<Component> getMonitors();
} // Sensor
