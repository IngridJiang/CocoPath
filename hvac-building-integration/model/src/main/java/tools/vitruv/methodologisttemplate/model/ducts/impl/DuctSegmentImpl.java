/**
 */
package tools.vitruv.methodologisttemplate.model.ducts.impl;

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
import tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement;
import tools.vitruv.methodologisttemplate.model.ducts.DuctKind;
import tools.vitruv.methodologisttemplate.model.ducts.DuctSegment;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Duct Segment</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl#getKind <em>Kind</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl#getStartX <em>Start X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl#getEndX <em>End X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl#getConnectedTo <em>Connected To</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl#getDampers <em>Dampers</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DuctSegmentImpl extends MinimalEObjectImpl.Container implements DuctSegment {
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
     * The default value of the '{@link #getKind() <em>Kind</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getKind()
     * @generated
     * @ordered
     */
    protected static final DuctKind KIND_EDEFAULT = DuctKind.SUPPLY_AIR;

    /**
     * The cached value of the '{@link #getKind() <em>Kind</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getKind()
     * @generated
     * @ordered
     */
    protected DuctKind kind = KIND_EDEFAULT;

    /**
     * The default value of the '{@link #getStartX() <em>Start X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getStartX()
     * @generated
     * @ordered
     */
    protected static final int START_X_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getStartX() <em>Start X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getStartX()
     * @generated
     * @ordered
     */
    protected int startX = START_X_EDEFAULT;

    /**
     * The default value of the '{@link #getEndX() <em>End X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getEndX()
     * @generated
     * @ordered
     */
    protected static final int END_X_EDEFAULT = 0;

    /**
     * The cached value of the '{@link #getEndX() <em>End X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getEndX()
     * @generated
     * @ordered
     */
    protected int endX = END_X_EDEFAULT;

    /**
     * The cached value of the '{@link #getConnectedTo() <em>Connected To</em>}' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getConnectedTo()
     * @generated
     * @ordered
     */
    protected EList<DuctSegment> connectedTo;

    /**
     * The cached value of the '{@link #getDampers() <em>Dampers</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getDampers()
     * @generated
     * @ordered
     */
    protected EList<DamperPlacement> dampers;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected DuctSegmentImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return DuctsPackage.Literals.DUCT_SEGMENT;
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
            eNotify(new ENotificationImpl(this, Notification.SET, DuctsPackage.DUCT_SEGMENT__ID, oldId, id));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public DuctKind getKind() {
        return kind;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setKind(DuctKind newKind) {
        DuctKind oldKind = kind;
        kind = newKind == null ? KIND_EDEFAULT : newKind;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, DuctsPackage.DUCT_SEGMENT__KIND, oldKind, kind));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getStartX() {
        return startX;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setStartX(int newStartX) {
        int oldStartX = startX;
        startX = newStartX;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, DuctsPackage.DUCT_SEGMENT__START_X, oldStartX, startX));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public int getEndX() {
        return endX;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setEndX(int newEndX) {
        int oldEndX = endX;
        endX = newEndX;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, DuctsPackage.DUCT_SEGMENT__END_X, oldEndX, endX));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<DuctSegment> getConnectedTo() {
        if (connectedTo == null) {
            connectedTo = new EObjectResolvingEList<DuctSegment>(
                    DuctSegment.class, this, DuctsPackage.DUCT_SEGMENT__CONNECTED_TO);
        }
        return connectedTo;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<DamperPlacement> getDampers() {
        if (dampers == null) {
            dampers = new EObjectContainmentEList<DamperPlacement>(
                    DamperPlacement.class, this, DuctsPackage.DUCT_SEGMENT__DAMPERS);
        }
        return dampers;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
        switch (featureID) {
            case DuctsPackage.DUCT_SEGMENT__DAMPERS:
                return ((InternalEList<?>) getDampers()).basicRemove(otherEnd, msgs);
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
            case DuctsPackage.DUCT_SEGMENT__ID:
                return getId();
            case DuctsPackage.DUCT_SEGMENT__KIND:
                return getKind();
            case DuctsPackage.DUCT_SEGMENT__START_X:
                return getStartX();
            case DuctsPackage.DUCT_SEGMENT__END_X:
                return getEndX();
            case DuctsPackage.DUCT_SEGMENT__CONNECTED_TO:
                return getConnectedTo();
            case DuctsPackage.DUCT_SEGMENT__DAMPERS:
                return getDampers();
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
            case DuctsPackage.DUCT_SEGMENT__ID:
                setId((String) newValue);
                return;
            case DuctsPackage.DUCT_SEGMENT__KIND:
                setKind((DuctKind) newValue);
                return;
            case DuctsPackage.DUCT_SEGMENT__START_X:
                setStartX((Integer) newValue);
                return;
            case DuctsPackage.DUCT_SEGMENT__END_X:
                setEndX((Integer) newValue);
                return;
            case DuctsPackage.DUCT_SEGMENT__CONNECTED_TO:
                getConnectedTo().clear();
                getConnectedTo().addAll((Collection<? extends DuctSegment>) newValue);
                return;
            case DuctsPackage.DUCT_SEGMENT__DAMPERS:
                getDampers().clear();
                getDampers().addAll((Collection<? extends DamperPlacement>) newValue);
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
            case DuctsPackage.DUCT_SEGMENT__ID:
                setId(ID_EDEFAULT);
                return;
            case DuctsPackage.DUCT_SEGMENT__KIND:
                setKind(KIND_EDEFAULT);
                return;
            case DuctsPackage.DUCT_SEGMENT__START_X:
                setStartX(START_X_EDEFAULT);
                return;
            case DuctsPackage.DUCT_SEGMENT__END_X:
                setEndX(END_X_EDEFAULT);
                return;
            case DuctsPackage.DUCT_SEGMENT__CONNECTED_TO:
                getConnectedTo().clear();
                return;
            case DuctsPackage.DUCT_SEGMENT__DAMPERS:
                getDampers().clear();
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
            case DuctsPackage.DUCT_SEGMENT__ID:
                return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
            case DuctsPackage.DUCT_SEGMENT__KIND:
                return kind != KIND_EDEFAULT;
            case DuctsPackage.DUCT_SEGMENT__START_X:
                return startX != START_X_EDEFAULT;
            case DuctsPackage.DUCT_SEGMENT__END_X:
                return endX != END_X_EDEFAULT;
            case DuctsPackage.DUCT_SEGMENT__CONNECTED_TO:
                return connectedTo != null && !connectedTo.isEmpty();
            case DuctsPackage.DUCT_SEGMENT__DAMPERS:
                return dampers != null && !dampers.isEmpty();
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
        result.append(", kind: ");
        result.append(kind);
        result.append(", startX: ");
        result.append(startX);
        result.append(", endX: ");
        result.append(endX);
        result.append(')');
        return result.toString();
    }
} // DuctSegmentImpl
