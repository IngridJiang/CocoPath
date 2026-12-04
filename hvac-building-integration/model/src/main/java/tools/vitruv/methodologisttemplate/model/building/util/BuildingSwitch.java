/**
 */
package tools.vitruv.methodologisttemplate.model.building.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.util.Switch;
import tools.vitruv.methodologisttemplate.model.building.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage
 * @generated
 */
public class BuildingSwitch<T> extends Switch<T> {
    /**
     * The cached model package
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected static BuildingPackage modelPackage;

    /**
     * Creates an instance of the switch.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public BuildingSwitch() {
        if (modelPackage == null) {
            modelPackage = BuildingPackage.eINSTANCE;
        }
    }

    /**
     * Checks whether this is a switch for the given package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param ePackage the package in question.
     * @return whether this is a switch for the given package.
     * @generated
     */
    @Override
    protected boolean isSwitchFor(EPackage ePackage) {
        return ePackage == modelPackage;
    }

    /**
     * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the first non-null result returned by a <code>caseXXX</code> call.
     * @generated
     */
    @Override
    protected T doSwitch(int classifierID, EObject theEObject) {
        switch (classifierID) {
            case BuildingPackage.BUILDING: {
                Building building = (Building) theEObject;
                T result = caseBuilding(building);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case BuildingPackage.FIRE_COMPARTMENT: {
                FireCompartment fireCompartment = (FireCompartment) theEObject;
                T result = caseFireCompartment(fireCompartment);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case BuildingPackage.FIRE_WALL: {
                FireWall fireWall = (FireWall) theEObject;
                T result = caseFireWall(fireWall);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case BuildingPackage.WALL_PENETRATION: {
                WallPenetration wallPenetration = (WallPenetration) theEObject;
                T result = caseWallPenetration(wallPenetration);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case BuildingPackage.COMPLIANCE_ISSUE: {
                ComplianceIssue complianceIssue = (ComplianceIssue) theEObject;
                T result = caseComplianceIssue(complianceIssue);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            default:
                return defaultCase(theEObject);
        }
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Building</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Building</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseBuilding(Building object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Fire Compartment</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Fire Compartment</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseFireCompartment(FireCompartment object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Fire Wall</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Fire Wall</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseFireWall(FireWall object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Wall Penetration</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Wall Penetration</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseWallPenetration(WallPenetration object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Compliance Issue</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Compliance Issue</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseComplianceIssue(ComplianceIssue object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch, but this is the last case anyway.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject)
     * @generated
     */
    @Override
    public T defaultCase(EObject object) {
        return null;
    }
} // BuildingSwitch
