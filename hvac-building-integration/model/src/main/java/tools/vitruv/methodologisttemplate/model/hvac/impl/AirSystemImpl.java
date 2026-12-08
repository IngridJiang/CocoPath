/**
 */
package tools.vitruv.methodologisttemplate.model.hvac.impl;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.Duct;
import tools.vitruv.methodologisttemplate.model.hvac.HVACComponent;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;
import tools.vitruv.methodologisttemplate.model.hvac.Room;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Air System</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.AirSystemImpl#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.AirSystemImpl#getRooms <em>Rooms</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.AirSystemImpl#getDucts <em>Ducts</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.AirSystemImpl#getComponents <em>Components</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AirSystemImpl extends MinimalEObjectImpl.Container implements AirSystem {
    /**
     * The default value of the '{@link #getName() <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getName()
     * @generated
     * @ordered
     */
    protected static final String NAME_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getName()
     * @generated
     * @ordered
     */
    protected String name = NAME_EDEFAULT;

    /**
     * The cached value of the '{@link #getRooms() <em>Rooms</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getRooms()
     * @generated
     * @ordered
     */
    protected EList<Room> rooms;

    /**
     * The cached value of the '{@link #getDucts() <em>Ducts</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getDucts()
     * @generated
     * @ordered
     */
    protected EList<Duct> ducts;

    /**
     * The cached value of the '{@link #getComponents() <em>Components</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getComponents()
     * @generated
     * @ordered
     */
    protected EList<HVACComponent> components;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected AirSystemImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return HvacPackage.Literals.AIR_SYSTEM;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setName(String newName) {
        String oldName = name;
        name = newName;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.AIR_SYSTEM__NAME, oldName, name));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<Room> getRooms() {
        if (rooms == null) {
            rooms = new EObjectContainmentEList<Room>(Room.class, this, HvacPackage.AIR_SYSTEM__ROOMS);
        }
        return rooms;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<Duct> getDucts() {
        if (ducts == null) {
            ducts = new EObjectContainmentEList<Duct>(Duct.class, this, HvacPackage.AIR_SYSTEM__DUCTS);
        }
        return ducts;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<HVACComponent> getComponents() {
        if (components == null) {
            components = new EObjectContainmentEList<HVACComponent>(
                    HVACComponent.class, this, HvacPackage.AIR_SYSTEM__COMPONENTS);
        }
        return components;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
        switch (featureID) {
            case HvacPackage.AIR_SYSTEM__ROOMS:
                return ((InternalEList<?>) getRooms()).basicRemove(otherEnd, msgs);
            case HvacPackage.AIR_SYSTEM__DUCTS:
                return ((InternalEList<?>) getDucts()).basicRemove(otherEnd, msgs);
            case HvacPackage.AIR_SYSTEM__COMPONENTS:
                return ((InternalEList<?>) getComponents()).basicRemove(otherEnd, msgs);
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
            case HvacPackage.AIR_SYSTEM__NAME:
                return getName();
            case HvacPackage.AIR_SYSTEM__ROOMS:
                return getRooms();
            case HvacPackage.AIR_SYSTEM__DUCTS:
                return getDucts();
            case HvacPackage.AIR_SYSTEM__COMPONENTS:
                return getComponents();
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
            case HvacPackage.AIR_SYSTEM__NAME:
                setName((String) newValue);
                return;
            case HvacPackage.AIR_SYSTEM__ROOMS:
                getRooms().clear();
                getRooms().addAll((Collection<? extends Room>) newValue);
                return;
            case HvacPackage.AIR_SYSTEM__DUCTS:
                getDucts().clear();
                getDucts().addAll((Collection<? extends Duct>) newValue);
                return;
            case HvacPackage.AIR_SYSTEM__COMPONENTS:
                getComponents().clear();
                getComponents().addAll((Collection<? extends HVACComponent>) newValue);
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
            case HvacPackage.AIR_SYSTEM__NAME:
                setName(NAME_EDEFAULT);
                return;
            case HvacPackage.AIR_SYSTEM__ROOMS:
                getRooms().clear();
                return;
            case HvacPackage.AIR_SYSTEM__DUCTS:
                getDucts().clear();
                return;
            case HvacPackage.AIR_SYSTEM__COMPONENTS:
                getComponents().clear();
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
            case HvacPackage.AIR_SYSTEM__NAME:
                return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
            case HvacPackage.AIR_SYSTEM__ROOMS:
                return rooms != null && !rooms.isEmpty();
            case HvacPackage.AIR_SYSTEM__DUCTS:
                return ducts != null && !ducts.isEmpty();
            case HvacPackage.AIR_SYSTEM__COMPONENTS:
                return components != null && !components.isEmpty();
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
        result.append(" (name: ");
        result.append(name);
        result.append(')');
        return result.toString();
    }
} // AirSystemImpl
