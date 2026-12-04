/**
 */
package tools.vitruv.methodologisttemplate.model.hvac.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import tools.vitruv.methodologisttemplate.model.hvac.Duct;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fire Damper</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.FireDamperImpl#getInstalledIn <em>Installed In</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FireDamperImpl extends HVACComponentImpl implements FireDamper {
    /**
     * The cached value of the '{@link #getInstalledIn() <em>Installed In</em>}' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getInstalledIn()
     * @generated
     * @ordered
     */
    protected Duct installedIn;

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
        return HvacPackage.Literals.FIRE_DAMPER;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Duct getInstalledIn() {
        if (installedIn != null && installedIn.eIsProxy()) {
            InternalEObject oldInstalledIn = (InternalEObject) installedIn;
            installedIn = (Duct) eResolveProxy(oldInstalledIn);
            if (installedIn != oldInstalledIn) {
                if (eNotificationRequired())
                    eNotify(new ENotificationImpl(
                            this,
                            Notification.RESOLVE,
                            HvacPackage.FIRE_DAMPER__INSTALLED_IN,
                            oldInstalledIn,
                            installedIn));
            }
        }
        return installedIn;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public Duct basicGetInstalledIn() {
        return installedIn;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public NotificationChain basicSetInstalledIn(Duct newInstalledIn, NotificationChain msgs) {
        Duct oldInstalledIn = installedIn;
        installedIn = newInstalledIn;
        if (eNotificationRequired()) {
            ENotificationImpl notification = new ENotificationImpl(
                    this, Notification.SET, HvacPackage.FIRE_DAMPER__INSTALLED_IN, oldInstalledIn, newInstalledIn);
            if (msgs == null) msgs = notification;
            else msgs.add(notification);
        }
        return msgs;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setInstalledIn(Duct newInstalledIn) {
        if (newInstalledIn != installedIn) {
            NotificationChain msgs = null;
            if (installedIn != null)
                msgs = ((InternalEObject) installedIn)
                        .eInverseRemove(this, HvacPackage.DUCT__FIRE_DAMPERS, Duct.class, msgs);
            if (newInstalledIn != null)
                msgs = ((InternalEObject) newInstalledIn)
                        .eInverseAdd(this, HvacPackage.DUCT__FIRE_DAMPERS, Duct.class, msgs);
            msgs = basicSetInstalledIn(newInstalledIn, msgs);
            if (msgs != null) msgs.dispatch();
        } else if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, HvacPackage.FIRE_DAMPER__INSTALLED_IN, newInstalledIn, newInstalledIn));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
        switch (featureID) {
            case HvacPackage.FIRE_DAMPER__INSTALLED_IN:
                if (installedIn != null)
                    msgs = ((InternalEObject) installedIn)
                            .eInverseRemove(this, HvacPackage.DUCT__FIRE_DAMPERS, Duct.class, msgs);
                return basicSetInstalledIn((Duct) otherEnd, msgs);
        }
        return super.eInverseAdd(otherEnd, featureID, msgs);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
        switch (featureID) {
            case HvacPackage.FIRE_DAMPER__INSTALLED_IN:
                return basicSetInstalledIn(null, msgs);
        }
        return super.eInverseRemove(otherEnd, featureID, msgs);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case HvacPackage.FIRE_DAMPER__INSTALLED_IN:
                if (resolve) return getInstalledIn();
                return basicGetInstalledIn();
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
            case HvacPackage.FIRE_DAMPER__INSTALLED_IN:
                setInstalledIn((Duct) newValue);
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
            case HvacPackage.FIRE_DAMPER__INSTALLED_IN:
                setInstalledIn((Duct) null);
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
            case HvacPackage.FIRE_DAMPER__INSTALLED_IN:
                return installedIn != null;
        }
        return super.eIsSet(featureID);
    }
} // FireDamperImpl
