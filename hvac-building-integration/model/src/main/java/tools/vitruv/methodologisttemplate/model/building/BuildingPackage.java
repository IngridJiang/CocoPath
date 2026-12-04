/**
 */
package tools.vitruv.methodologisttemplate.model.building;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.building.BuildingFactory
 * @model kind="package"
 * @generated
 */
public interface BuildingPackage extends EPackage {
    /**
     * The package name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNAME = "building";

    /**
     * The package namespace URI.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNS_URI = "http://vitruv.tools/methodologisttemplate/building";

    /**
     * The package namespace name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNS_PREFIX = "building";

    /**
     * The singleton instance of the package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    BuildingPackage eINSTANCE = tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl.init();

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.BuildingImpl <em>Building</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingImpl
     * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getBuilding()
     * @generated
     */
    int BUILDING = 0;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int BUILDING__NAME = 0;

    /**
     * The feature id for the '<em><b>Compartments</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int BUILDING__COMPARTMENTS = 1;

    /**
     * The feature id for the '<em><b>Walls</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int BUILDING__WALLS = 2;

    /**
     * The feature id for the '<em><b>Issues</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int BUILDING__ISSUES = 3;

    /**
     * The number of structural features of the '<em>Building</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int BUILDING_FEATURE_COUNT = 4;

    /**
     * The number of operations of the '<em>Building</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int BUILDING_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.FireCompartmentImpl <em>Fire Compartment</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.building.impl.FireCompartmentImpl
     * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getFireCompartment()
     * @generated
     */
    int FIRE_COMPARTMENT = 1;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_COMPARTMENT__NAME = 0;

    /**
     * The number of structural features of the '<em>Fire Compartment</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_COMPARTMENT_FEATURE_COUNT = 1;

    /**
     * The number of operations of the '<em>Fire Compartment</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_COMPARTMENT_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl <em>Fire Wall</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl
     * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getFireWall()
     * @generated
     */
    int FIRE_WALL = 2;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL__ID = 0;

    /**
     * The feature id for the '<em><b>Position X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL__POSITION_X = 1;

    /**
     * The feature id for the '<em><b>Thickness</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL__THICKNESS = 2;

    /**
     * The feature id for the '<em><b>Fire Resistance Minutes</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL__FIRE_RESISTANCE_MINUTES = 3;

    /**
     * The feature id for the '<em><b>Separates</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL__SEPARATES = 4;

    /**
     * The feature id for the '<em><b>Penetrations</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL__PENETRATIONS = 5;

    /**
     * The number of structural features of the '<em>Fire Wall</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL_FEATURE_COUNT = 6;

    /**
     * The number of operations of the '<em>Fire Wall</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.WallPenetrationImpl <em>Wall Penetration</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.building.impl.WallPenetrationImpl
     * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getWallPenetration()
     * @generated
     */
    int WALL_PENETRATION = 3;

    /**
     * The feature id for the '<em><b>Hvac Element Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int WALL_PENETRATION__HVAC_ELEMENT_ID = 0;

    /**
     * The feature id for the '<em><b>Y</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int WALL_PENETRATION__Y = 1;

    /**
     * The feature id for the '<em><b>Z</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int WALL_PENETRATION__Z = 2;

    /**
     * The number of structural features of the '<em>Wall Penetration</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int WALL_PENETRATION_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>Wall Penetration</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int WALL_PENETRATION_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.ComplianceIssueImpl <em>Compliance Issue</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.building.impl.ComplianceIssueImpl
     * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getComplianceIssue()
     * @generated
     */
    int COMPLIANCE_ISSUE = 4;

    /**
     * The feature id for the '<em><b>Element Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPLIANCE_ISSUE__ELEMENT_ID = 0;

    /**
     * The feature id for the '<em><b>Message</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPLIANCE_ISSUE__MESSAGE = 1;

    /**
     * The number of structural features of the '<em>Compliance Issue</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPLIANCE_ISSUE_FEATURE_COUNT = 2;

    /**
     * The number of operations of the '<em>Compliance Issue</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPLIANCE_ISSUE_OPERATION_COUNT = 0;

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.building.Building <em>Building</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Building</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.Building
     * @generated
     */
    EClass getBuilding();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.Building#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.Building#getName()
     * @see #getBuilding()
     * @generated
     */
    EAttribute getBuilding_Name();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.building.Building#getCompartments <em>Compartments</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Compartments</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.Building#getCompartments()
     * @see #getBuilding()
     * @generated
     */
    EReference getBuilding_Compartments();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.building.Building#getWalls <em>Walls</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Walls</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.Building#getWalls()
     * @see #getBuilding()
     * @generated
     */
    EReference getBuilding_Walls();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.building.Building#getIssues <em>Issues</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Issues</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.Building#getIssues()
     * @see #getBuilding()
     * @generated
     */
    EReference getBuilding_Issues();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.building.FireCompartment <em>Fire Compartment</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Fire Compartment</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireCompartment
     * @generated
     */
    EClass getFireCompartment();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.FireCompartment#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireCompartment#getName()
     * @see #getFireCompartment()
     * @generated
     */
    EAttribute getFireCompartment_Name();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.building.FireWall <em>Fire Wall</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Fire Wall</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireWall
     * @generated
     */
    EClass getFireWall();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getId <em>Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireWall#getId()
     * @see #getFireWall()
     * @generated
     */
    EAttribute getFireWall_Id();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getPositionX <em>Position X</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Position X</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireWall#getPositionX()
     * @see #getFireWall()
     * @generated
     */
    EAttribute getFireWall_PositionX();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getThickness <em>Thickness</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Thickness</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireWall#getThickness()
     * @see #getFireWall()
     * @generated
     */
    EAttribute getFireWall_Thickness();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getFireResistanceMinutes <em>Fire Resistance Minutes</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Fire Resistance Minutes</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireWall#getFireResistanceMinutes()
     * @see #getFireWall()
     * @generated
     */
    EAttribute getFireWall_FireResistanceMinutes();

    /**
     * Returns the meta object for the reference list '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getSeparates <em>Separates</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference list '<em>Separates</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireWall#getSeparates()
     * @see #getFireWall()
     * @generated
     */
    EReference getFireWall_Separates();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getPenetrations <em>Penetrations</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Penetrations</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.FireWall#getPenetrations()
     * @see #getFireWall()
     * @generated
     */
    EReference getFireWall_Penetrations();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration <em>Wall Penetration</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Wall Penetration</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.WallPenetration
     * @generated
     */
    EClass getWallPenetration();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getHvacElementId <em>Hvac Element Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Hvac Element Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.WallPenetration#getHvacElementId()
     * @see #getWallPenetration()
     * @generated
     */
    EAttribute getWallPenetration_HvacElementId();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getY <em>Y</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Y</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.WallPenetration#getY()
     * @see #getWallPenetration()
     * @generated
     */
    EAttribute getWallPenetration_Y();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getZ <em>Z</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Z</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.WallPenetration#getZ()
     * @see #getWallPenetration()
     * @generated
     */
    EAttribute getWallPenetration_Z();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.building.ComplianceIssue <em>Compliance Issue</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Compliance Issue</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.ComplianceIssue
     * @generated
     */
    EClass getComplianceIssue();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.ComplianceIssue#getElementId <em>Element Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Element Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.ComplianceIssue#getElementId()
     * @see #getComplianceIssue()
     * @generated
     */
    EAttribute getComplianceIssue_ElementId();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.building.ComplianceIssue#getMessage <em>Message</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Message</em>'.
     * @see tools.vitruv.methodologisttemplate.model.building.ComplianceIssue#getMessage()
     * @see #getComplianceIssue()
     * @generated
     */
    EAttribute getComplianceIssue_Message();

    /**
     * Returns the factory that creates the instances of the model.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the factory that creates the instances of the model.
     * @generated
     */
    BuildingFactory getBuildingFactory();

    /**
     * <!-- begin-user-doc -->
     * Defines literals for the meta objects that represent
     * <ul>
     *   <li>each class,</li>
     *   <li>each feature of each class,</li>
     *   <li>each operation of each class,</li>
     *   <li>each enum,</li>
     *   <li>and each data type</li>
     * </ul>
     * <!-- end-user-doc -->
     * @generated
     */
    interface Literals {
        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.BuildingImpl <em>Building</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingImpl
         * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getBuilding()
         * @generated
         */
        EClass BUILDING = eINSTANCE.getBuilding();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute BUILDING__NAME = eINSTANCE.getBuilding_Name();

        /**
         * The meta object literal for the '<em><b>Compartments</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference BUILDING__COMPARTMENTS = eINSTANCE.getBuilding_Compartments();

        /**
         * The meta object literal for the '<em><b>Walls</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference BUILDING__WALLS = eINSTANCE.getBuilding_Walls();

        /**
         * The meta object literal for the '<em><b>Issues</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference BUILDING__ISSUES = eINSTANCE.getBuilding_Issues();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.FireCompartmentImpl <em>Fire Compartment</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.building.impl.FireCompartmentImpl
         * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getFireCompartment()
         * @generated
         */
        EClass FIRE_COMPARTMENT = eINSTANCE.getFireCompartment();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FIRE_COMPARTMENT__NAME = eINSTANCE.getFireCompartment_Name();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl <em>Fire Wall</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.building.impl.FireWallImpl
         * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getFireWall()
         * @generated
         */
        EClass FIRE_WALL = eINSTANCE.getFireWall();

        /**
         * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FIRE_WALL__ID = eINSTANCE.getFireWall_Id();

        /**
         * The meta object literal for the '<em><b>Position X</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FIRE_WALL__POSITION_X = eINSTANCE.getFireWall_PositionX();

        /**
         * The meta object literal for the '<em><b>Thickness</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FIRE_WALL__THICKNESS = eINSTANCE.getFireWall_Thickness();

        /**
         * The meta object literal for the '<em><b>Fire Resistance Minutes</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FIRE_WALL__FIRE_RESISTANCE_MINUTES = eINSTANCE.getFireWall_FireResistanceMinutes();

        /**
         * The meta object literal for the '<em><b>Separates</b></em>' reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference FIRE_WALL__SEPARATES = eINSTANCE.getFireWall_Separates();

        /**
         * The meta object literal for the '<em><b>Penetrations</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference FIRE_WALL__PENETRATIONS = eINSTANCE.getFireWall_Penetrations();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.WallPenetrationImpl <em>Wall Penetration</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.building.impl.WallPenetrationImpl
         * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getWallPenetration()
         * @generated
         */
        EClass WALL_PENETRATION = eINSTANCE.getWallPenetration();

        /**
         * The meta object literal for the '<em><b>Hvac Element Id</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute WALL_PENETRATION__HVAC_ELEMENT_ID = eINSTANCE.getWallPenetration_HvacElementId();

        /**
         * The meta object literal for the '<em><b>Y</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute WALL_PENETRATION__Y = eINSTANCE.getWallPenetration_Y();

        /**
         * The meta object literal for the '<em><b>Z</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute WALL_PENETRATION__Z = eINSTANCE.getWallPenetration_Z();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.building.impl.ComplianceIssueImpl <em>Compliance Issue</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.building.impl.ComplianceIssueImpl
         * @see tools.vitruv.methodologisttemplate.model.building.impl.BuildingPackageImpl#getComplianceIssue()
         * @generated
         */
        EClass COMPLIANCE_ISSUE = eINSTANCE.getComplianceIssue();

        /**
         * The meta object literal for the '<em><b>Element Id</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute COMPLIANCE_ISSUE__ELEMENT_ID = eINSTANCE.getComplianceIssue_ElementId();

        /**
         * The meta object literal for the '<em><b>Message</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute COMPLIANCE_ISSUE__MESSAGE = eINSTANCE.getComplianceIssue_Message();
    }
} // BuildingPackage
