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
import org.eclipse.emf.ecore.util.InternalEList;
import tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue;
import tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork;
import tools.vitruv.methodologisttemplate.model.ducts.DuctSegment;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage;
import tools.vitruv.methodologisttemplate.model.ducts.FireWall;
import tools.vitruv.methodologisttemplate.model.ducts.Room;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Duct Network</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl#getRooms <em>Rooms</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl#getFireWalls <em>Fire Walls</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl#getSegments <em>Segments</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl#getIssues <em>Issues</em>}</li>
 * </ul>
 *
 * @generated
 */
public class DuctNetworkImpl extends MinimalEObjectImpl.Container implements DuctNetwork {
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
     * The cached value of the '{@link #getFireWalls() <em>Fire Walls</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getFireWalls()
     * @generated
     * @ordered
     */
    protected EList<FireWall> fireWalls;

    /**
     * The cached value of the '{@link #getSegments() <em>Segments</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getSegments()
     * @generated
     * @ordered
     */
    protected EList<DuctSegment> segments;

    /**
     * The cached value of the '{@link #getIssues() <em>Issues</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getIssues()
     * @generated
     * @ordered
     */
    protected EList<ComplianceIssue> issues;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected DuctNetworkImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return DuctsPackage.Literals.DUCT_NETWORK;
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
            eNotify(new ENotificationImpl(this, Notification.SET, DuctsPackage.DUCT_NETWORK__NAME, oldName, name));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<Room> getRooms() {
        if (rooms == null) {
            rooms = new EObjectContainmentEList<Room>(Room.class, this, DuctsPackage.DUCT_NETWORK__ROOMS);
        }
        return rooms;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<FireWall> getFireWalls() {
        if (fireWalls == null) {
            fireWalls =
                    new EObjectContainmentEList<FireWall>(FireWall.class, this, DuctsPackage.DUCT_NETWORK__FIRE_WALLS);
        }
        return fireWalls;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<DuctSegment> getSegments() {
        if (segments == null) {
            segments = new EObjectContainmentEList<DuctSegment>(
                    DuctSegment.class, this, DuctsPackage.DUCT_NETWORK__SEGMENTS);
        }
        return segments;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<ComplianceIssue> getIssues() {
        if (issues == null) {
            issues = new EObjectContainmentEList<ComplianceIssue>(
                    ComplianceIssue.class, this, DuctsPackage.DUCT_NETWORK__ISSUES);
        }
        return issues;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
        switch (featureID) {
            case DuctsPackage.DUCT_NETWORK__ROOMS:
                return ((InternalEList<?>) getRooms()).basicRemove(otherEnd, msgs);
            case DuctsPackage.DUCT_NETWORK__FIRE_WALLS:
                return ((InternalEList<?>) getFireWalls()).basicRemove(otherEnd, msgs);
            case DuctsPackage.DUCT_NETWORK__SEGMENTS:
                return ((InternalEList<?>) getSegments()).basicRemove(otherEnd, msgs);
            case DuctsPackage.DUCT_NETWORK__ISSUES:
                return ((InternalEList<?>) getIssues()).basicRemove(otherEnd, msgs);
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
            case DuctsPackage.DUCT_NETWORK__NAME:
                return getName();
            case DuctsPackage.DUCT_NETWORK__ROOMS:
                return getRooms();
            case DuctsPackage.DUCT_NETWORK__FIRE_WALLS:
                return getFireWalls();
            case DuctsPackage.DUCT_NETWORK__SEGMENTS:
                return getSegments();
            case DuctsPackage.DUCT_NETWORK__ISSUES:
                return getIssues();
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
            case DuctsPackage.DUCT_NETWORK__NAME:
                setName((String) newValue);
                return;
            case DuctsPackage.DUCT_NETWORK__ROOMS:
                getRooms().clear();
                getRooms().addAll((Collection<? extends Room>) newValue);
                return;
            case DuctsPackage.DUCT_NETWORK__FIRE_WALLS:
                getFireWalls().clear();
                getFireWalls().addAll((Collection<? extends FireWall>) newValue);
                return;
            case DuctsPackage.DUCT_NETWORK__SEGMENTS:
                getSegments().clear();
                getSegments().addAll((Collection<? extends DuctSegment>) newValue);
                return;
            case DuctsPackage.DUCT_NETWORK__ISSUES:
                getIssues().clear();
                getIssues().addAll((Collection<? extends ComplianceIssue>) newValue);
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
            case DuctsPackage.DUCT_NETWORK__NAME:
                setName(NAME_EDEFAULT);
                return;
            case DuctsPackage.DUCT_NETWORK__ROOMS:
                getRooms().clear();
                return;
            case DuctsPackage.DUCT_NETWORK__FIRE_WALLS:
                getFireWalls().clear();
                return;
            case DuctsPackage.DUCT_NETWORK__SEGMENTS:
                getSegments().clear();
                return;
            case DuctsPackage.DUCT_NETWORK__ISSUES:
                getIssues().clear();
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
            case DuctsPackage.DUCT_NETWORK__NAME:
                return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
            case DuctsPackage.DUCT_NETWORK__ROOMS:
                return rooms != null && !rooms.isEmpty();
            case DuctsPackage.DUCT_NETWORK__FIRE_WALLS:
                return fireWalls != null && !fireWalls.isEmpty();
            case DuctsPackage.DUCT_NETWORK__SEGMENTS:
                return segments != null && !segments.isEmpty();
            case DuctsPackage.DUCT_NETWORK__ISSUES:
                return issues != null && !issues.isEmpty();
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
} // DuctNetworkImpl
