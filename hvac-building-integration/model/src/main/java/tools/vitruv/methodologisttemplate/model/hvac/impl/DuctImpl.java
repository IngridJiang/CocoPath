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
import org.eclipse.emf.ecore.util.EObjectWithInverseResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;
import tools.vitruv.methodologisttemplate.model.hvac.Duct;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;
import tools.vitruv.methodologisttemplate.model.hvac.Position;
import tools.vitruv.methodologisttemplate.model.hvac.Room;
import tools.vitruv.methodologisttemplate.model.hvac.Size;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Duct</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl#getPosition <em>Position</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl#getSize <em>Size</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl#getLocatedIn <em>Located In</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl#getFireDampers <em>Fire Dampers</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DuctImpl extends MinimalEObjectImpl.Container implements Duct {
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
     * The cached value of the '{@link #getPosition() <em>Position</em>}' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getPosition()
     * @generated
     * @ordered
     */
    protected Position position;

    /**
     * The cached value of the '{@link #getSize() <em>Size</em>}' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getSize()
     * @generated
     * @ordered
     */
    protected Size size;

    /**
     * The cached value of the '{@link #getLocatedIn() <em>Located In</em>}' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getLocatedIn()
     * @generated
     * @ordered
     */
    protected Room locatedIn;

    /**
     * The cached value of the '{@link #getFireDampers() <em>Fire Dampers</em>}' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getFireDampers()
     * @generated
     * @ordered
     */
    protected EList<FireDamper> fireDampers;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected DuctImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return HvacPackage.Literals.DUCT;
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
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.DUCT__ID, oldId, id));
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
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.DUCT__NAME, oldName, name));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Position getPosition() {
        return position;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public NotificationChain basicSetPosition(Position newPosition, NotificationChain msgs) {
        Position oldPosition = position;
        position = newPosition;
        if (eNotificationRequired()) {
            ENotificationImpl notification =
                    new ENotificationImpl(this, Notification.SET, HvacPackage.DUCT__POSITION, oldPosition, newPosition);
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
    public void setPosition(Position newPosition) {
        if (newPosition != position) {
            NotificationChain msgs = null;
            if (position != null)
                msgs = ((InternalEObject) position)
                        .eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HvacPackage.DUCT__POSITION, null, msgs);
            if (newPosition != null)
                msgs = ((InternalEObject) newPosition)
                        .eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HvacPackage.DUCT__POSITION, null, msgs);
            msgs = basicSetPosition(newPosition, msgs);
            if (msgs != null) msgs.dispatch();
        } else if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, HvacPackage.DUCT__POSITION, newPosition, newPosition));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Size getSize() {
        return size;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public NotificationChain basicSetSize(Size newSize, NotificationChain msgs) {
        Size oldSize = size;
        size = newSize;
        if (eNotificationRequired()) {
            ENotificationImpl notification =
                    new ENotificationImpl(this, Notification.SET, HvacPackage.DUCT__SIZE, oldSize, newSize);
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
    public void setSize(Size newSize) {
        if (newSize != size) {
            NotificationChain msgs = null;
            if (size != null)
                msgs = ((InternalEObject) size)
                        .eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HvacPackage.DUCT__SIZE, null, msgs);
            if (newSize != null)
                msgs = ((InternalEObject) newSize)
                        .eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HvacPackage.DUCT__SIZE, null, msgs);
            msgs = basicSetSize(newSize, msgs);
            if (msgs != null) msgs.dispatch();
        } else if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.DUCT__SIZE, newSize, newSize));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Room getLocatedIn() {
        if (locatedIn != null && locatedIn.eIsProxy()) {
            InternalEObject oldLocatedIn = (InternalEObject) locatedIn;
            locatedIn = (Room) eResolveProxy(oldLocatedIn);
            if (locatedIn != oldLocatedIn) {
                if (eNotificationRequired())
                    eNotify(new ENotificationImpl(
                            this, Notification.RESOLVE, HvacPackage.DUCT__LOCATED_IN, oldLocatedIn, locatedIn));
            }
        }
        return locatedIn;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public Room basicGetLocatedIn() {
        return locatedIn;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public NotificationChain basicSetLocatedIn(Room newLocatedIn, NotificationChain msgs) {
        Room oldLocatedIn = locatedIn;
        locatedIn = newLocatedIn;
        if (eNotificationRequired()) {
            ENotificationImpl notification = new ENotificationImpl(
                    this, Notification.SET, HvacPackage.DUCT__LOCATED_IN, oldLocatedIn, newLocatedIn);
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
    public void setLocatedIn(Room newLocatedIn) {
        if (newLocatedIn != locatedIn) {
            NotificationChain msgs = null;
            if (locatedIn != null)
                msgs = ((InternalEObject) locatedIn).eInverseRemove(this, HvacPackage.ROOM__DUCTS, Room.class, msgs);
            if (newLocatedIn != null)
                msgs = ((InternalEObject) newLocatedIn).eInverseAdd(this, HvacPackage.ROOM__DUCTS, Room.class, msgs);
            msgs = basicSetLocatedIn(newLocatedIn, msgs);
            if (msgs != null) msgs.dispatch();
        } else if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, HvacPackage.DUCT__LOCATED_IN, newLocatedIn, newLocatedIn));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<FireDamper> getFireDampers() {
        if (fireDampers == null) {
            fireDampers = new EObjectWithInverseResolvingEList<FireDamper>(
                    FireDamper.class, this, HvacPackage.DUCT__FIRE_DAMPERS, HvacPackage.FIRE_DAMPER__INSTALLED_IN);
        }
        return fireDampers;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @SuppressWarnings("unchecked")
    @Override
    public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
        switch (featureID) {
            case HvacPackage.DUCT__LOCATED_IN:
                if (locatedIn != null)
                    msgs = ((InternalEObject) locatedIn)
                            .eInverseRemove(this, HvacPackage.ROOM__DUCTS, Room.class, msgs);
                return basicSetLocatedIn((Room) otherEnd, msgs);
            case HvacPackage.DUCT__FIRE_DAMPERS:
                return ((InternalEList<InternalEObject>) (InternalEList<?>) getFireDampers()).basicAdd(otherEnd, msgs);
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
            case HvacPackage.DUCT__POSITION:
                return basicSetPosition(null, msgs);
            case HvacPackage.DUCT__SIZE:
                return basicSetSize(null, msgs);
            case HvacPackage.DUCT__LOCATED_IN:
                return basicSetLocatedIn(null, msgs);
            case HvacPackage.DUCT__FIRE_DAMPERS:
                return ((InternalEList<?>) getFireDampers()).basicRemove(otherEnd, msgs);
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
            case HvacPackage.DUCT__ID:
                return getId();
            case HvacPackage.DUCT__NAME:
                return getName();
            case HvacPackage.DUCT__POSITION:
                return getPosition();
            case HvacPackage.DUCT__SIZE:
                return getSize();
            case HvacPackage.DUCT__LOCATED_IN:
                if (resolve) return getLocatedIn();
                return basicGetLocatedIn();
            case HvacPackage.DUCT__FIRE_DAMPERS:
                return getFireDampers();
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
            case HvacPackage.DUCT__ID:
                setId((String) newValue);
                return;
            case HvacPackage.DUCT__NAME:
                setName((String) newValue);
                return;
            case HvacPackage.DUCT__POSITION:
                setPosition((Position) newValue);
                return;
            case HvacPackage.DUCT__SIZE:
                setSize((Size) newValue);
                return;
            case HvacPackage.DUCT__LOCATED_IN:
                setLocatedIn((Room) newValue);
                return;
            case HvacPackage.DUCT__FIRE_DAMPERS:
                getFireDampers().clear();
                getFireDampers().addAll((Collection<? extends FireDamper>) newValue);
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
            case HvacPackage.DUCT__ID:
                setId(ID_EDEFAULT);
                return;
            case HvacPackage.DUCT__NAME:
                setName(NAME_EDEFAULT);
                return;
            case HvacPackage.DUCT__POSITION:
                setPosition((Position) null);
                return;
            case HvacPackage.DUCT__SIZE:
                setSize((Size) null);
                return;
            case HvacPackage.DUCT__LOCATED_IN:
                setLocatedIn((Room) null);
                return;
            case HvacPackage.DUCT__FIRE_DAMPERS:
                getFireDampers().clear();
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
            case HvacPackage.DUCT__ID:
                return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
            case HvacPackage.DUCT__NAME:
                return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
            case HvacPackage.DUCT__POSITION:
                return position != null;
            case HvacPackage.DUCT__SIZE:
                return size != null;
            case HvacPackage.DUCT__LOCATED_IN:
                return locatedIn != null;
            case HvacPackage.DUCT__FIRE_DAMPERS:
                return fireDampers != null && !fireDampers.isEmpty();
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
        result.append(", name: ");
        result.append(name);
        result.append(')');
        return result.toString();
    }
} // DuctImpl
