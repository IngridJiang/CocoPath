/**
 */
package tools.vitruv.methodologisttemplate.model.building.impl;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;
import tools.vitruv.methodologisttemplate.model.building.BuildingPackage;
import tools.vitruv.methodologisttemplate.model.building.FireCompartment;
import tools.vitruv.methodologisttemplate.model.building.FireWall;
import tools.vitruv.methodologisttemplate.model.building.WallPenetration;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Fire Wall</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl#getPositionX <em>Position X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl#getThickness <em>Thickness</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl#getFireResistanceMinutes <em>Fire Resistance Minutes</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl#getSeparates <em>Separates</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl#getPenetrations <em>Penetrations</em>}</li>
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
     * The default value of the '{@link #getFireResistanceMinutes() <em>Fire Resistance Minutes</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getFireResistanceMinutes()
     * @generated
     * @ordered
     */
    protected static final int FIRE_RESISTANCE_MINUTES_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getFireResistanceMinutes() <em>Fire Resistance Minutes</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getFireResistanceMinutes()
     * @generated
     * @ordered
     */
    protected int fireResistanceMinutes = FIRE_RESISTANCE_MINUTES_EDEFAULT;

    /**
     * The cached value of the '{@link #getSeparates() <em>Separates</em>}' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getSeparates()
     * @generated
     * @ordered
     */
    protected EList<FireCompartment> separates;

    /**
     * The cached value of the '{@link #getPenetrations() <em>Penetrations</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getPenetrations()
     * @generated
     * @ordered
     */
    protected EList<WallPenetration> penetrations;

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
        return BuildingPackage.Literals.FIRE_WALL;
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
            eNotify(new ENotificationImpl(this, Notification.SET, BuildingPackage.FIRE_WALL__ID, oldId, id));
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
                    this, Notification.SET, BuildingPackage.FIRE_WALL__POSITION_X, oldPositionX, positionX));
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
                    this, Notification.SET, BuildingPackage.FIRE_WALL__THICKNESS, oldThickness, thickness));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getFireResistanceMinutes() {
        return fireResistanceMinutes;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setFireResistanceMinutes(int newFireResistanceMinutes) {
        int oldFireResistanceMinutes = fireResistanceMinutes;
        fireResistanceMinutes = newFireResistanceMinutes;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this,
                    Notification.SET,
                    BuildingPackage.FIRE_WALL__FIRE_RESISTANCE_MINUTES,
                    oldFireResistanceMinutes,
                    fireResistanceMinutes));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<FireCompartment> getSeparates() {
        if (separates == null) {
            separates = new EObjectResolvingEList<FireCompartment>(
                    FireCompartment.class, this, BuildingPackage.FIRE_WALL__SEPARATES);
        }
        return separates;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<WallPenetration> getPenetrations() {
        if (penetrations == null) {
            penetrations = new EObjectContainmentEList<WallPenetration>(
                    WallPenetration.class, this, BuildingPackage.FIRE_WALL__PENETRATIONS);
        }
        return penetrations;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
        switch (featureID) {
            case BuildingPackage.FIRE_WALL__PENETRATIONS:
                return ((InternalEList<?>) getPenetrations()).basicRemove(otherEnd, msgs);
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
            case BuildingPackage.FIRE_WALL__ID:
                return getId();
            case BuildingPackage.FIRE_WALL__POSITION_X:
                return getPositionX();
            case BuildingPackage.FIRE_WALL__THICKNESS:
                return getThickness();
            case BuildingPackage.FIRE_WALL__FIRE_RESISTANCE_MINUTES:
                return getFireResistanceMinutes();
            case BuildingPackage.FIRE_WALL__SEPARATES:
                return getSeparates();
            case BuildingPackage.FIRE_WALL__PENETRATIONS:
                return getPenetrations();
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
            case BuildingPackage.FIRE_WALL__ID:
                setId((String) newValue);
                return;
            case BuildingPackage.FIRE_WALL__POSITION_X:
                setPositionX((Integer) newValue);
                return;
            case BuildingPackage.FIRE_WALL__THICKNESS:
                setThickness((Integer) newValue);
                return;
            case BuildingPackage.FIRE_WALL__FIRE_RESISTANCE_MINUTES:
                setFireResistanceMinutes((Integer) newValue);
                return;
            case BuildingPackage.FIRE_WALL__SEPARATES:
                getSeparates().clear();
                getSeparates().addAll((Collection<? extends FireCompartment>) newValue);
                return;
            case BuildingPackage.FIRE_WALL__PENETRATIONS:
                getPenetrations().clear();
                getPenetrations().addAll((Collection<? extends WallPenetration>) newValue);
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
            case BuildingPackage.FIRE_WALL__ID:
                setId(ID_EDEFAULT);
                return;
            case BuildingPackage.FIRE_WALL__POSITION_X:
                setPositionX(POSITION_X_EDEFAULT);
                return;
            case BuildingPackage.FIRE_WALL__THICKNESS:
                setThickness(THICKNESS_EDEFAULT);
                return;
            case BuildingPackage.FIRE_WALL__FIRE_RESISTANCE_MINUTES:
                setFireResistanceMinutes(FIRE_RESISTANCE_MINUTES_EDEFAULT);
                return;
            case BuildingPackage.FIRE_WALL__SEPARATES:
                getSeparates().clear();
                return;
            case BuildingPackage.FIRE_WALL__PENETRATIONS:
                getPenetrations().clear();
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
            case BuildingPackage.FIRE_WALL__ID:
                return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
            case BuildingPackage.FIRE_WALL__POSITION_X:
                return positionX != POSITION_X_EDEFAULT;
            case BuildingPackage.FIRE_WALL__THICKNESS:
                return thickness != THICKNESS_EDEFAULT;
            case BuildingPackage.FIRE_WALL__FIRE_RESISTANCE_MINUTES:
                return fireResistanceMinutes != FIRE_RESISTANCE_MINUTES_EDEFAULT;
            case BuildingPackage.FIRE_WALL__SEPARATES:
                return separates != null && !separates.isEmpty();
            case BuildingPackage.FIRE_WALL__PENETRATIONS:
                return penetrations != null && !penetrations.isEmpty();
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
        result.append(", fireResistanceMinutes: ");
        result.append(fireResistanceMinutes);
        result.append(')');
        return result.toString();
    }
} // FireWallImpl
