/**
 */
package tools.vitruv.methodologisttemplate.model.io.impl;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import tools.vitruv.methodologisttemplate.model.io.Component;
import tools.vitruv.methodologisttemplate.model.io.IoPackage;
import tools.vitruv.methodologisttemplate.model.io.Sensor;
import tools.vitruv.methodologisttemplate.model.io.SensorType;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Sensor</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.SensorImpl#getSensorType <em>Sensor Type</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.SensorImpl#getUnit <em>Unit</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.SensorImpl#getMonitors <em>Monitors</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SensorImpl extends ComponentImpl implements Sensor {
    /**
     * The default value of the '{@link #getSensorType() <em>Sensor Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getSensorType()
     * @generated
     * @ordered
     */
    protected static final SensorType SENSOR_TYPE_EDEFAULT = SensorType.TEMPERATURE;

    /**
     * The cached value of the '{@link #getSensorType() <em>Sensor Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getSensorType()
     * @generated
     * @ordered
     */
    protected SensorType sensorType = SENSOR_TYPE_EDEFAULT;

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
     * The cached value of the '{@link #getMonitors() <em>Monitors</em>}' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getMonitors()
     * @generated
     * @ordered
     */
    protected EList<Component> monitors;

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
        return IoPackage.Literals.SENSOR;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public SensorType getSensorType() {
        return sensorType;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setSensorType(SensorType newSensorType) {
        SensorType oldSensorType = sensorType;
        sensorType = newSensorType == null ? SENSOR_TYPE_EDEFAULT : newSensorType;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, IoPackage.SENSOR__SENSOR_TYPE, oldSensorType, sensorType));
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
            eNotify(new ENotificationImpl(this, Notification.SET, IoPackage.SENSOR__UNIT, oldUnit, unit));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<Component> getMonitors() {
        if (monitors == null) {
            monitors = new EObjectResolvingEList<Component>(Component.class, this, IoPackage.SENSOR__MONITORS);
        }
        return monitors;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case IoPackage.SENSOR__SENSOR_TYPE:
                return getSensorType();
            case IoPackage.SENSOR__UNIT:
                return getUnit();
            case IoPackage.SENSOR__MONITORS:
                return getMonitors();
        }
        return super.eGet(featureID, resolve, coreType);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @SuppressWarnings("unchecked")
    @Override
    public void eSet(int featureID, Object newValue) {
        switch (featureID) {
            case IoPackage.SENSOR__SENSOR_TYPE:
                setSensorType((SensorType) newValue);
                return;
            case IoPackage.SENSOR__UNIT:
                setUnit((String) newValue);
                return;
            case IoPackage.SENSOR__MONITORS:
                getMonitors().clear();
                getMonitors().addAll((Collection<? extends Component>) newValue);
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
            case IoPackage.SENSOR__SENSOR_TYPE:
                setSensorType(SENSOR_TYPE_EDEFAULT);
                return;
            case IoPackage.SENSOR__UNIT:
                setUnit(UNIT_EDEFAULT);
                return;
            case IoPackage.SENSOR__MONITORS:
                getMonitors().clear();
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
            case IoPackage.SENSOR__SENSOR_TYPE:
                return sensorType != SENSOR_TYPE_EDEFAULT;
            case IoPackage.SENSOR__UNIT:
                return UNIT_EDEFAULT == null ? unit != null : !UNIT_EDEFAULT.equals(unit);
            case IoPackage.SENSOR__MONITORS:
                return monitors != null && !monitors.isEmpty();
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
