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
import org.eclipse.emf.ecore.util.InternalEList;
import tools.vitruv.methodologisttemplate.model.building.Building;
import tools.vitruv.methodologisttemplate.model.building.BuildingPackage;
import tools.vitruv.methodologisttemplate.model.building.ComplianceIssue;
import tools.vitruv.methodologisttemplate.model.building.FireCompartment;
import tools.vitruv.methodologisttemplate.model.building.FireWall;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Building</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.BuildingImpl#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.BuildingImpl#getCompartments <em>Compartments</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.BuildingImpl#getWalls <em>Walls</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.BuildingImpl#getIssues <em>Issues</em>}</li>
 * </ul>
 *
 * @generated
 */
public class BuildingImpl extends MinimalEObjectImpl.Container implements Building {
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
     * The cached value of the '{@link #getCompartments() <em>Compartments</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getCompartments()
     * @generated
     * @ordered
     */
    protected EList<FireCompartment> compartments;

    /**
     * The cached value of the '{@link #getWalls() <em>Walls</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getWalls()
     * @generated
     * @ordered
     */
    protected EList<FireWall> walls;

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
    protected BuildingImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return BuildingPackage.Literals.BUILDING;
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
            eNotify(new ENotificationImpl(this, Notification.SET, BuildingPackage.BUILDING__NAME, oldName, name));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<FireCompartment> getCompartments() {
        if (compartments == null) {
            compartments = new EObjectContainmentEList<FireCompartment>(
                    FireCompartment.class, this, BuildingPackage.BUILDING__COMPARTMENTS);
        }
        return compartments;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<FireWall> getWalls() {
        if (walls == null) {
            walls = new EObjectContainmentEList<FireWall>(FireWall.class, this, BuildingPackage.BUILDING__WALLS);
        }
        return walls;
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
                    ComplianceIssue.class, this, BuildingPackage.BUILDING__ISSUES);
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
            case BuildingPackage.BUILDING__COMPARTMENTS:
                return ((InternalEList<?>) getCompartments()).basicRemove(otherEnd, msgs);
            case BuildingPackage.BUILDING__WALLS:
                return ((InternalEList<?>) getWalls()).basicRemove(otherEnd, msgs);
            case BuildingPackage.BUILDING__ISSUES:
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
            case BuildingPackage.BUILDING__NAME:
                return getName();
            case BuildingPackage.BUILDING__COMPARTMENTS:
                return getCompartments();
            case BuildingPackage.BUILDING__WALLS:
                return getWalls();
            case BuildingPackage.BUILDING__ISSUES:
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
            case BuildingPackage.BUILDING__NAME:
                setName((String) newValue);
                return;
            case BuildingPackage.BUILDING__COMPARTMENTS:
                getCompartments().clear();
                getCompartments().addAll((Collection<? extends FireCompartment>) newValue);
                return;
            case BuildingPackage.BUILDING__WALLS:
                getWalls().clear();
                getWalls().addAll((Collection<? extends FireWall>) newValue);
                return;
            case BuildingPackage.BUILDING__ISSUES:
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
            case BuildingPackage.BUILDING__NAME:
                setName(NAME_EDEFAULT);
                return;
            case BuildingPackage.BUILDING__COMPARTMENTS:
                getCompartments().clear();
                return;
            case BuildingPackage.BUILDING__WALLS:
                getWalls().clear();
                return;
            case BuildingPackage.BUILDING__ISSUES:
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
            case BuildingPackage.BUILDING__NAME:
                return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
            case BuildingPackage.BUILDING__COMPARTMENTS:
                return compartments != null && !compartments.isEmpty();
            case BuildingPackage.BUILDING__WALLS:
                return walls != null && !walls.isEmpty();
            case BuildingPackage.BUILDING__ISSUES:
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
} // BuildingImpl
