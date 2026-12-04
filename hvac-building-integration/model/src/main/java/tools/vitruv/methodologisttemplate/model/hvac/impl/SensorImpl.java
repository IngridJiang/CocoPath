/**
 */
package tools.vitruv.methodologisttemplate.model.hvac.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;
import tools.vitruv.methodologisttemplate.model.hvac.Sensor;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Sensor</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.SensorImpl#getSensorType <em>Sensor Type</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.SensorImpl#getUnit <em>Unit</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SensorImpl extends HVACComponentImpl implements Sensor {
    /**
     * The default value of the '{@link #getSensorType() <em>Sensor Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getSensorType()
     * @generated
     * @ordered
     */
    protected static final String SENSOR_TYPE_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getSensorType() <em>Sensor Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getSensorType()
     * @generated
     * @ordered
     */
    protected String sensorType = SENSOR_TYPE_EDEFAULT;

    /**
     * The default value of the '{@link #getUnit() <em>Unit</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getUnit()
     * @generated
     * @ordered
     */
    protected static final String UNIT_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getUnit() <em>Unit</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getUnit()
     * @generated
     * @ordered
     */
    protected String unit = UNIT_EDEFAULT;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected SensorImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return HvacPackage.Literals.SENSOR;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getSensorType() {
        return sensorType;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setSensorType(String newSensorType) {
        String oldSensorType = sensorType;
        sensorType = newSensorType;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, HvacPackage.SENSOR__SENSOR_TYPE, oldSensorType, sensorType));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getUnit() {
        return unit;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setUnit(String newUnit) {
        String oldUnit = unit;
        unit = newUnit;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.SENSOR__UNIT, oldUnit, unit));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case HvacPackage.SENSOR__SENSOR_TYPE:
                return getSensorType();
            case HvacPackage.SENSOR__UNIT:
                return getUnit();
        }
        return super.eGet(featureID, resolve, coreType);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void eSet(int featureID, Object newValue) {
        switch (featureID) {
            case HvacPackage.SENSOR__SENSOR_TYPE:
                setSensorType((String) newValue);
                return;
            case HvacPackage.SENSOR__UNIT:
                setUnit((String) newValue);
                return;
        }
        super.eSet(featureID, newValue);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void eUnset(int featureID) {
        switch (featureID) {
            case HvacPackage.SENSOR__SENSOR_TYPE:
                setSensorType(SENSOR_TYPE_EDEFAULT);
                return;
            case HvacPackage.SENSOR__UNIT:
                setUnit(UNIT_EDEFAULT);
                return;
        }
        super.eUnset(featureID);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public boolean eIsSet(int featureID) {
        switch (featureID) {
            case HvacPackage.SENSOR__SENSOR_TYPE:
                return SENSOR_TYPE_EDEFAULT == null ? sensorType != null : !SENSOR_TYPE_EDEFAULT.equals(sensorType);
            case HvacPackage.SENSOR__UNIT:
                return UNIT_EDEFAULT == null ? unit != null : !UNIT_EDEFAULT.equals(unit);
        }
        return super.eIsSet(featureID);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String toString() {
        if (eIsProxy()) return super.toString();

        StringBuilder result = new StringBuilder(super.toString());
        result.append(" (sensorType: ");
        result.append(sensorType);
        result.append(", unit: ");
        result.append(unit);
        result.append(')');
        return result.toString();
    }
} // SensorImpl
