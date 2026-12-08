/**
 */
package tools.vitruv.methodologisttemplate.model.hvac.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import tools.vitruv.methodologisttemplate.model.hvac.Fan;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fan</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.FanImpl#getFlowRate <em>Flow Rate</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.FanImpl#getPower <em>Power</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FanImpl extends HVACComponentImpl implements Fan {
    /**
     * The default value of the '{@link #getFlowRate() <em>Flow Rate</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getFlowRate()
     * @generated
     * @ordered
     */
    protected static final int FLOW_RATE_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getFlowRate() <em>Flow Rate</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getFlowRate()
     * @generated
     * @ordered
     */
    protected int flowRate = FLOW_RATE_EDEFAULT;

    /**
     * The default value of the '{@link #getPower() <em>Power</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getPower()
     * @generated
     * @ordered
     */
    protected static final int POWER_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getPower() <em>Power</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getPower()
     * @generated
     * @ordered
     */
    protected int power = POWER_EDEFAULT;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected FanImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return HvacPackage.Literals.FAN;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getFlowRate() {
        return flowRate;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setFlowRate(int newFlowRate) {
        int oldFlowRate = flowRate;
        flowRate = newFlowRate;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.FAN__FLOW_RATE, oldFlowRate, flowRate));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getPower() {
        return power;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setPower(int newPower) {
        int oldPower = power;
        power = newPower;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.FAN__POWER, oldPower, power));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case HvacPackage.FAN__FLOW_RATE:
                return getFlowRate();
            case HvacPackage.FAN__POWER:
                return getPower();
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
            case HvacPackage.FAN__FLOW_RATE:
                setFlowRate((Integer) newValue);
                return;
            case HvacPackage.FAN__POWER:
                setPower((Integer) newValue);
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
            case HvacPackage.FAN__FLOW_RATE:
                setFlowRate(FLOW_RATE_EDEFAULT);
                return;
            case HvacPackage.FAN__POWER:
                setPower(POWER_EDEFAULT);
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
            case HvacPackage.FAN__FLOW_RATE:
                return flowRate != FLOW_RATE_EDEFAULT;
            case HvacPackage.FAN__POWER:
                return power != POWER_EDEFAULT;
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
        result.append(" (flowRate: ");
        result.append(flowRate);
        result.append(", power: ");
        result.append(power);
        result.append(')');
        return result.toString();
    }
} // FanImpl
