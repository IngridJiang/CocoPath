/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Sensor</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Sensor#getSensorType <em>Sensor Type</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Sensor#getUnit <em>Unit</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getSensor()
 * @model
 * @generated
 */
public interface Sensor extends HVACComponent {
    /**
     * Returns the value of the '<em><b>Sensor Type</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Sensor Type</em>' attribute.
     * @see #setSensorType(String)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getSensor_SensorType()
     * @model
     * @generated
     */
    String getSensorType();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Sensor#getSensorType <em>Sensor Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Sensor Type</em>' attribute.
     * @see #getSensorType()
     * @generated
     */
    void setSensorType(String value);

    /**
     * Returns the value of the '<em><b>Unit</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Unit</em>' attribute.
     * @see #setUnit(String)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getSensor_Unit()
     * @model
     * @generated
     */
    String getUnit();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Sensor#getUnit <em>Unit</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Unit</em>' attribute.
     * @see #getUnit()
     * @generated
     */
    void setUnit(String value);
} // Sensor
