/**
 */
package tools.vitruv.methodologisttemplate.model.ducts.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage;
import tools.vitruv.methodologisttemplate.model.ducts.FireWall;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fire Wall</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.FireWallImpl#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.FireWallImpl#getPositionX <em>Position X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.FireWallImpl#getThickness <em>Thickness</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FireWallImpl extends MinimalEObjectImpl.Container implements FireWall {
    /**
     * The default value of the '{@link #getId() <em>Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getId()
     * @generated
     * @ordered
     */
    protected static final String ID_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getId()
     * @generated
     * @ordered
     */
    protected String id = ID_EDEFAULT;

    /**
     * The default value of the '{@link #getPositionX() <em>Position X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getPositionX()
     * @generated
     * @ordered
     */
    protected static final int POSITION_X_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getPositionX() <em>Position X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getPositionX()
     * @generated
     * @ordered
     */
    protected int positionX = POSITION_X_EDEFAULT;

    /**
     * The default value of the '{@link #getThickness() <em>Thickness</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getThickness()
     * @generated
     * @ordered
     */
    protected static final int THICKNESS_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getThickness() <em>Thickness</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getThickness()
     * @generated
     * @ordered
     */
    protected int thickness = THICKNESS_EDEFAULT;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected FireWallImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return DuctsPackage.Literals.FIRE_WALL;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getId() {
        return id;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setId(String newId) {
        String oldId = id;
        id = newId;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, DuctsPackage.FIRE_WALL__ID, oldId, id));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getPositionX() {
        return positionX;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setPositionX(int newPositionX) {
        int oldPositionX = positionX;
        positionX = newPositionX;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, DuctsPackage.FIRE_WALL__POSITION_X, oldPositionX, positionX));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getThickness() {
        return thickness;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setThickness(int newThickness) {
        int oldThickness = thickness;
        thickness = newThickness;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, DuctsPackage.FIRE_WALL__THICKNESS, oldThickness, thickness));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case DuctsPackage.FIRE_WALL__ID:
                return getId();
            case DuctsPackage.FIRE_WALL__POSITION_X:
                return getPositionX();
            case DuctsPackage.FIRE_WALL__THICKNESS:
                return getThickness();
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
            case DuctsPackage.FIRE_WALL__ID:
                setId((String) newValue);
                return;
            case DuctsPackage.FIRE_WALL__POSITION_X:
                setPositionX((Integer) newValue);
                return;
            case DuctsPackage.FIRE_WALL__THICKNESS:
                setThickness((Integer) newValue);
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
            case DuctsPackage.FIRE_WALL__ID:
                setId(ID_EDEFAULT);
                return;
            case DuctsPackage.FIRE_WALL__POSITION_X:
                setPositionX(POSITION_X_EDEFAULT);
                return;
            case DuctsPackage.FIRE_WALL__THICKNESS:
                setThickness(THICKNESS_EDEFAULT);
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
            case DuctsPackage.FIRE_WALL__ID:
                return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
            case DuctsPackage.FIRE_WALL__POSITION_X:
                return positionX != POSITION_X_EDEFAULT;
            case DuctsPackage.FIRE_WALL__THICKNESS:
                return thickness != THICKNESS_EDEFAULT;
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
        result.append(" (id: ");
        result.append(id);
        result.append(", positionX: ");
        result.append(positionX);
        result.append(", thickness: ");
        result.append(thickness);
        result.append(')');
        return result.toString();
    }
} // FireWallImpl
