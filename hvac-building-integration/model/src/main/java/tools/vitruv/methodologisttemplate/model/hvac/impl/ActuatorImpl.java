/**
 */
package tools.vitruv.methodologisttemplate.model.hvac.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import tools.vitruv.methodologisttemplate.model.hvac.Actuator;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Actuator</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.ActuatorImpl#getActuatorType <em>Actuator Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ActuatorImpl extends HVACComponentImpl implements Actuator {
    /**
     * The default value of the '{@link #getActuatorType() <em>Actuator Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getActuatorType()
     * @generated
     * @ordered
     */
    protected static final String ACTUATOR_TYPE_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getActuatorType() <em>Actuator Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getActuatorType()
     * @generated
     * @ordered
     */
    protected String actuatorType = ACTUATOR_TYPE_EDEFAULT;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected ActuatorImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return HvacPackage.Literals.ACTUATOR;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getActuatorType() {
        return actuatorType;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setActuatorType(String newActuatorType) {
        String oldActuatorType = actuatorType;
        actuatorType = newActuatorType;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, HvacPackage.ACTUATOR__ACTUATOR_TYPE, oldActuatorType, actuatorType));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case HvacPackage.ACTUATOR__ACTUATOR_TYPE:
                return getActuatorType();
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
            case HvacPackage.ACTUATOR__ACTUATOR_TYPE:
                setActuatorType((String) newValue);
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
            case HvacPackage.ACTUATOR__ACTUATOR_TYPE:
                setActuatorType(ACTUATOR_TYPE_EDEFAULT);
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
            case HvacPackage.ACTUATOR__ACTUATOR_TYPE:
                return ACTUATOR_TYPE_EDEFAULT == null
                        ? actuatorType != null
                        : !ACTUATOR_TYPE_EDEFAULT.equals(actuatorType);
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
        result.append(" (actuatorType: ");
        result.append(actuatorType);
        result.append(')');
        return result.toString();
    }
} // ActuatorImpl
