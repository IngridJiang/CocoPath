/**
 */
package tools.vitruv.methodologisttemplate.model.building.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import tools.vitruv.methodologisttemplate.model.building.BuildingPackage;
import tools.vitruv.methodologisttemplate.model.building.WallPenetration;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Wall Penetration</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.WallPenetrationImpl#getHvacElementId <em>Hvac Element Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.WallPenetrationImpl#getY <em>Y</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.WallPenetrationImpl#getZ <em>Z</em>}</li>
 * </ul>
 *
 * @generated
 */
public class WallPenetrationImpl extends MinimalEObjectImpl.Container implements WallPenetration {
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
     * The default value of the '{@link #getY() <em>Y</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getY()
     * @generated
     * @ordered
     */
    protected static final int Y_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getY() <em>Y</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getY()
     * @generated
     * @ordered
     */
    protected int y = Y_EDEFAULT;

    /**
     * The default value of the '{@link #getZ() <em>Z</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getZ()
     * @generated
     * @ordered
     */
    protected static final int Z_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getZ() <em>Z</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getZ()
     * @generated
     * @ordered
     */
    protected int z = Z_EDEFAULT;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected WallPenetrationImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return BuildingPackage.Literals.WALL_PENETRATION;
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
                    BuildingPackage.WALL_PENETRATION__HVAC_ELEMENT_ID,
                    oldHvacElementId,
                    hvacElementId));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getY() {
        return y;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setY(int newY) {
        int oldY = y;
        y = newY;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, BuildingPackage.WALL_PENETRATION__Y, oldY, y));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getZ() {
        return z;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setZ(int newZ) {
        int oldZ = z;
        z = newZ;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, BuildingPackage.WALL_PENETRATION__Z, oldZ, z));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case BuildingPackage.WALL_PENETRATION__HVAC_ELEMENT_ID:
                return getHvacElementId();
            case BuildingPackage.WALL_PENETRATION__Y:
                return getY();
            case BuildingPackage.WALL_PENETRATION__Z:
                return getZ();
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
            case BuildingPackage.WALL_PENETRATION__HVAC_ELEMENT_ID:
                setHvacElementId((String) newValue);
                return;
            case BuildingPackage.WALL_PENETRATION__Y:
                setY((Integer) newValue);
                return;
            case BuildingPackage.WALL_PENETRATION__Z:
                setZ((Integer) newValue);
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
            case BuildingPackage.WALL_PENETRATION__HVAC_ELEMENT_ID:
                setHvacElementId(HVAC_ELEMENT_ID_EDEFAULT);
                return;
            case BuildingPackage.WALL_PENETRATION__Y:
                setY(Y_EDEFAULT);
                return;
            case BuildingPackage.WALL_PENETRATION__Z:
                setZ(Z_EDEFAULT);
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
            case BuildingPackage.WALL_PENETRATION__HVAC_ELEMENT_ID:
                return HVAC_ELEMENT_ID_EDEFAULT == null
                        ? hvacElementId != null
                        : !HVAC_ELEMENT_ID_EDEFAULT.equals(hvacElementId);
            case BuildingPackage.WALL_PENETRATION__Y:
                return y != Y_EDEFAULT;
            case BuildingPackage.WALL_PENETRATION__Z:
                return z != Z_EDEFAULT;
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
        result.append(", y: ");
        result.append(y);
        result.append(", z: ");
        result.append(z);
        result.append(')');
        return result.toString();
    }
} // WallPenetrationImpl
