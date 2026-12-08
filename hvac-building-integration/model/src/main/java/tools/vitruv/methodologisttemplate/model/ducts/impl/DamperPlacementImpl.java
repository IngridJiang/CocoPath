/**
 */
package tools.vitruv.methodologisttemplate.model.ducts.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage;
import tools.vitruv.methodologisttemplate.model.ducts.FireWall;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Damper Placement</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DamperPlacementImpl#getHvacElementId <em>Hvac Element Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DamperPlacementImpl#getX <em>X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DamperPlacementImpl#getWall <em>Wall</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DamperPlacementImpl extends MinimalEObjectImpl.Container implements DamperPlacement {
    /**
     * The default value of the '{@link #getHvacElementId() <em>Hvac Element Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getHvacElementId()
     * @generated
     * @ordered
     */
    protected static final String HVAC_ELEMENT_ID_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getHvacElementId() <em>Hvac Element Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getHvacElementId()
     * @generated
     * @ordered
     */
    protected String hvacElementId = HVAC_ELEMENT_ID_EDEFAULT;

    /**
     * The default value of the '{@link #getX() <em>X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getX()
     * @generated
     * @ordered
     */
    protected static final int X_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getX() <em>X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getX()
     * @generated
     * @ordered
     */
    protected int x = X_EDEFAULT;

    /**
     * The cached value of the '{@link #getWall() <em>Wall</em>}' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getWall()
     * @generated
     * @ordered
     */
    protected FireWall wall;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected DamperPlacementImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return DuctsPackage.Literals.DAMPER_PLACEMENT;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getHvacElementId() {
        return hvacElementId;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setHvacElementId(String newHvacElementId) {
        String oldHvacElementId = hvacElementId;
        hvacElementId = newHvacElementId;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this,
                    Notification.SET,
                    DuctsPackage.DAMPER_PLACEMENT__HVAC_ELEMENT_ID,
                    oldHvacElementId,
                    hvacElementId));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getX() {
        return x;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setX(int newX) {
        int oldX = x;
        x = newX;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, DuctsPackage.DAMPER_PLACEMENT__X, oldX, x));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public FireWall getWall() {
        if (wall != null && wall.eIsProxy()) {
            InternalEObject oldWall = (InternalEObject) wall;
            wall = (FireWall) eResolveProxy(oldWall);
            if (wall != oldWall) {
                if (eNotificationRequired())
                    eNotify(new ENotificationImpl(
                            this, Notification.RESOLVE, DuctsPackage.DAMPER_PLACEMENT__WALL, oldWall, wall));
            }
        }
        return wall;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public FireWall basicGetWall() {
        return wall;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setWall(FireWall newWall) {
        FireWall oldWall = wall;
        wall = newWall;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, DuctsPackage.DAMPER_PLACEMENT__WALL, oldWall, wall));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case DuctsPackage.DAMPER_PLACEMENT__HVAC_ELEMENT_ID:
                return getHvacElementId();
            case DuctsPackage.DAMPER_PLACEMENT__X:
                return getX();
            case DuctsPackage.DAMPER_PLACEMENT__WALL:
                if (resolve) return getWall();
                return basicGetWall();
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
            case DuctsPackage.DAMPER_PLACEMENT__HVAC_ELEMENT_ID:
                setHvacElementId((String) newValue);
                return;
            case DuctsPackage.DAMPER_PLACEMENT__X:
                setX((Integer) newValue);
                return;
            case DuctsPackage.DAMPER_PLACEMENT__WALL:
                setWall((FireWall) newValue);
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
            case DuctsPackage.DAMPER_PLACEMENT__HVAC_ELEMENT_ID:
                setHvacElementId(HVAC_ELEMENT_ID_EDEFAULT);
                return;
            case DuctsPackage.DAMPER_PLACEMENT__X:
                setX(X_EDEFAULT);
                return;
            case DuctsPackage.DAMPER_PLACEMENT__WALL:
                setWall((FireWall) null);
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
            case DuctsPackage.DAMPER_PLACEMENT__HVAC_ELEMENT_ID:
                return HVAC_ELEMENT_ID_EDEFAULT == null
                        ? hvacElementId != null
                        : !HVAC_ELEMENT_ID_EDEFAULT.equals(hvacElementId);
            case DuctsPackage.DAMPER_PLACEMENT__X:
                return x != X_EDEFAULT;
            case DuctsPackage.DAMPER_PLACEMENT__WALL:
                return wall != null;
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
        result.append(" (hvacElementId: ");
        result.append(hvacElementId);
        result.append(", x: ");
        result.append(x);
        result.append(')');
        return result.toString();
    }
} // DamperPlacementImpl
