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
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;
import tools.vitruv.methodologisttemplate.model.hvac.Room;
import tools.vitruv.methodologisttemplate.model.hvac.Size;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Room</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.RoomImpl#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.RoomImpl#getSize <em>Size</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.impl.RoomImpl#getDucts <em>Ducts</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RoomImpl extends MinimalEObjectImpl.Container implements Room {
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
     * The cached value of the '{@link #getSize() <em>Size</em>}' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getSize()
     * @generated
     * @ordered
     */
    protected Size size;

    /**
     * The cached value of the '{@link #getDucts() <em>Ducts</em>}' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getDucts()
     * @generated
     * @ordered
     */
    protected EList<Duct> ducts;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected RoomImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return HvacPackage.Literals.ROOM;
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
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.ROOM__NAME, oldName, name));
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
                    new ENotificationImpl(this, Notification.SET, HvacPackage.ROOM__SIZE, oldSize, newSize);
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
                        .eInverseRemove(this, EOPPOSITE_FEATURE_BASE - HvacPackage.ROOM__SIZE, null, msgs);
            if (newSize != null)
                msgs = ((InternalEObject) newSize)
                        .eInverseAdd(this, EOPPOSITE_FEATURE_BASE - HvacPackage.ROOM__SIZE, null, msgs);
            msgs = basicSetSize(newSize, msgs);
            if (msgs != null) msgs.dispatch();
        } else if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, HvacPackage.ROOM__SIZE, newSize, newSize));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<Duct> getDucts() {
        if (ducts == null) {
            ducts = new EObjectWithInverseResolvingEList<Duct>(
                    Duct.class, this, HvacPackage.ROOM__DUCTS, HvacPackage.DUCT__LOCATED_IN);
        }
        return ducts;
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
            case HvacPackage.ROOM__DUCTS:
                return ((InternalEList<InternalEObject>) (InternalEList<?>) getDucts()).basicAdd(otherEnd, msgs);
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
            case HvacPackage.ROOM__SIZE:
                return basicSetSize(null, msgs);
            case HvacPackage.ROOM__DUCTS:
                return ((InternalEList<?>) getDucts()).basicRemove(otherEnd, msgs);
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
            case HvacPackage.ROOM__NAME:
                return getName();
            case HvacPackage.ROOM__SIZE:
                return getSize();
            case HvacPackage.ROOM__DUCTS:
                return getDucts();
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
            case HvacPackage.ROOM__NAME:
                setName((String) newValue);
                return;
            case HvacPackage.ROOM__SIZE:
                setSize((Size) newValue);
                return;
            case HvacPackage.ROOM__DUCTS:
                getDucts().clear();
                getDucts().addAll((Collection<? extends Duct>) newValue);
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
            case HvacPackage.ROOM__NAME:
                setName(NAME_EDEFAULT);
                return;
            case HvacPackage.ROOM__SIZE:
                setSize((Size) null);
                return;
            case HvacPackage.ROOM__DUCTS:
                getDucts().clear();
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
            case HvacPackage.ROOM__NAME:
                return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
            case HvacPackage.ROOM__SIZE:
                return size != null;
            case HvacPackage.ROOM__DUCTS:
                return ducts != null && !ducts.isEmpty();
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
} // RoomImpl
