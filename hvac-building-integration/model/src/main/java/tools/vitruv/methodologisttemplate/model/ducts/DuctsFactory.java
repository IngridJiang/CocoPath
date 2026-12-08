/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage
 * @generated
 */
public interface DuctsFactory extends EFactory {
    /**
     * The singleton instance of the factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    DuctsFactory eINSTANCE = tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsFactoryImpl.init();

    /**
     * Returns a new object of class '<em>Duct Network</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Duct Network</em>'.
     * @generated
     */
    DuctNetwork createDuctNetwork();

    /**
     * Returns a new object of class '<em>Room</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Room</em>'.
     * @generated
     */
    Room createRoom();

    /**
     * Returns a new object of class '<em>Fire Wall</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Fire Wall</em>'.
     * @generated
     */
    FireWall createFireWall();

    /**
     * Returns a new object of class '<em>Duct Segment</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Duct Segment</em>'.
     * @generated
     */
    DuctSegment createDuctSegment();

    /**
     * Returns a new object of class '<em>Damper Placement</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Damper Placement</em>'.
     * @generated
     */
    DamperPlacement createDamperPlacement();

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
    DuctsPackage getDuctsPackage();
} // DuctsFactory
