/**
 */
package tools.vitruv.methodologisttemplate.model.io.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import tools.vitruv.methodologisttemplate.model.io.FireDamper;
import tools.vitruv.methodologisttemplate.model.io.FireDamperStatus;
import tools.vitruv.methodologisttemplate.model.io.FireDamperType;
import tools.vitruv.methodologisttemplate.model.io.IoPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fire Damper</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.FireDamperImpl#getStatus <em>Status</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.FireDamperImpl#getDamperType <em>Damper Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FireDamperImpl extends ComponentImpl implements FireDamper {
    /**
     * The default value of the '{@link #getStatus() <em>Status</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getStatus()
     * @generated
     * @ordered
     */
    protected static final FireDamperStatus STATUS_EDEFAULT = FireDamperStatus.OPEN;

    /**
     * The cached value of the '{@link #getStatus() <em>Status</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getStatus()
     * @generated
     * @ordered
     */
    protected FireDamperStatus status = STATUS_EDEFAULT;

    /**
     * The default value of the '{@link #getDamperType() <em>Damper Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getDamperType()
     * @generated
     * @ordered
     */
    protected static final FireDamperType DAMPER_TYPE_EDEFAULT = FireDamperType.MOTOR;

    /**
     * The cached value of the '{@link #getDamperType() <em>Damper Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getDamperType()
     * @generated
     * @ordered
     */
    protected FireDamperType damperType = DAMPER_TYPE_EDEFAULT;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected FireDamperImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return IoPackage.Literals.FIRE_DAMPER;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public FireDamperStatus getStatus() {
        return status;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setStatus(FireDamperStatus newStatus) {
        FireDamperStatus oldStatus = status;
        status = newStatus == null ? STATUS_EDEFAULT : newStatus;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, IoPackage.FIRE_DAMPER__STATUS, oldStatus, status));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public FireDamperType getDamperType() {
        return damperType;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setDamperType(FireDamperType newDamperType) {
        FireDamperType oldDamperType = damperType;
        damperType = newDamperType == null ? DAMPER_TYPE_EDEFAULT : newDamperType;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, IoPackage.FIRE_DAMPER__DAMPER_TYPE, oldDamperType, damperType));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case IoPackage.FIRE_DAMPER__STATUS:
                return getStatus();
            case IoPackage.FIRE_DAMPER__DAMPER_TYPE:
                return getDamperType();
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
            case IoPackage.FIRE_DAMPER__STATUS:
                setStatus((FireDamperStatus) newValue);
                return;
            case IoPackage.FIRE_DAMPER__DAMPER_TYPE:
                setDamperType((FireDamperType) newValue);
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
            case IoPackage.FIRE_DAMPER__STATUS:
                setStatus(STATUS_EDEFAULT);
                return;
            case IoPackage.FIRE_DAMPER__DAMPER_TYPE:
                setDamperType(DAMPER_TYPE_EDEFAULT);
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
            case IoPackage.FIRE_DAMPER__STATUS:
                return status != STATUS_EDEFAULT;
            case IoPackage.FIRE_DAMPER__DAMPER_TYPE:
                return damperType != DAMPER_TYPE_EDEFAULT;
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
        result.append(" (status: ");
        result.append(status);
        result.append(", damperType: ");
        result.append(damperType);
        result.append(')');
        return result.toString();
    }
} // FireDamperImpl
