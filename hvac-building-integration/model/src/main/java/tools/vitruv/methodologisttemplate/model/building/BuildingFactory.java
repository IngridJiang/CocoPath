/**
 */
package tools.vitruv.methodologisttemplate.model.building;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage
 * @generated
 */
public interface BuildingFactory extends EFactory {
    /**
     * The singleton instance of the factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    BuildingFactory eINSTANCE = tools.vitruv.methodologisttemplate.model.building.impl.BuildingFactoryImpl.init();

    /**
     * Returns a new object of class '<em>Building</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Building</em>'.
     * @generated
     */
    Building createBuilding();

    /**
     * Returns a new object of class '<em>Fire Compartment</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Fire Compartment</em>'.
     * @generated
     */
    FireCompartment createFireCompartment();

    /**
     * Returns a new object of class '<em>Fire Wall</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Fire Wall</em>'.
     * @generated
     */
    FireWall createFireWall();

    /**
     * Returns a new object of class '<em>Wall Penetration</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Wall Penetration</em>'.
     * @generated
     */
    WallPenetration createWallPenetration();

    /**
     * Returns a new object of class '<em>Compliance Issue</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Compliance Issue</em>'.
     * @generated
     */
    ComplianceIssue createComplianceIssue();

    /**
     * Returns the package supported by this factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the package supported by this factory.
     * @generated
     */
    BuildingPackage getBuildingPackage();
} // BuildingFactory
