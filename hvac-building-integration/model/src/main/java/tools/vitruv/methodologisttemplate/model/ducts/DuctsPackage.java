/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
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
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsFactory
 * @model kind="package"
 * @generated
 */
public interface DuctsPackage extends EPackage {
    /**
     * The package name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNAME = "ducts";

    /**
     * The package namespace URI.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNS_URI = "http://vitruv.tools/methodologisttemplate/ducts";

    /**
     * The package namespace name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNS_PREFIX = "ducts";

    /**
     * The singleton instance of the package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    DuctsPackage eINSTANCE = tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl.init();

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl <em>Duct Network</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getDuctNetwork()
     * @generated
     */
    int DUCT_NETWORK = 0;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_NETWORK__NAME = 0;

    /**
     * The feature id for the '<em><b>Rooms</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_NETWORK__ROOMS = 1;

    /**
     * The feature id for the '<em><b>Fire Walls</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_NETWORK__FIRE_WALLS = 2;

    /**
     * The feature id for the '<em><b>Segments</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_NETWORK__SEGMENTS = 3;

    /**
     * The feature id for the '<em><b>Issues</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_NETWORK__ISSUES = 4;

    /**
     * The number of structural features of the '<em>Duct Network</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_NETWORK_FEATURE_COUNT = 5;

    /**
     * The number of operations of the '<em>Duct Network</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_NETWORK_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.RoomImpl <em>Room</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.RoomImpl
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getRoom()
     * @generated
     */
    int ROOM = 1;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ROOM__NAME = 0;

    /**
     * The feature id for the '<em><b>Start X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ROOM__START_X = 1;

    /**
     * The feature id for the '<em><b>End X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ROOM__END_X = 2;

    /**
     * The number of structural features of the '<em>Room</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ROOM_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>Room</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ROOM_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.FireWallImpl <em>Fire Wall</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.FireWallImpl
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getFireWall()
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
     * The number of structural features of the '<em>Fire Wall</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>Fire Wall</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_WALL_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl <em>Duct Segment</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getDuctSegment()
     * @generated
     */
    int DUCT_SEGMENT = 3;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_SEGMENT__ID = 0;

    /**
     * The feature id for the '<em><b>Kind</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_SEGMENT__KIND = 1;

    /**
     * The feature id for the '<em><b>Start X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_SEGMENT__START_X = 2;

    /**
     * The feature id for the '<em><b>End X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_SEGMENT__END_X = 3;

    /**
     * The feature id for the '<em><b>Connected To</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_SEGMENT__CONNECTED_TO = 4;

    /**
     * The feature id for the '<em><b>Dampers</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_SEGMENT__DAMPERS = 5;

    /**
     * The number of structural features of the '<em>Duct Segment</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_SEGMENT_FEATURE_COUNT = 6;

    /**
     * The number of operations of the '<em>Duct Segment</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_SEGMENT_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DamperPlacementImpl <em>Damper Placement</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DamperPlacementImpl
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getDamperPlacement()
     * @generated
     */
    int DAMPER_PLACEMENT = 4;

    /**
     * The feature id for the '<em><b>Hvac Element Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DAMPER_PLACEMENT__HVAC_ELEMENT_ID = 0;

    /**
     * The feature id for the '<em><b>X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DAMPER_PLACEMENT__X = 1;

    /**
     * The feature id for the '<em><b>Wall</b></em>' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DAMPER_PLACEMENT__WALL = 2;

    /**
     * The number of structural features of the '<em>Damper Placement</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DAMPER_PLACEMENT_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>Damper Placement</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DAMPER_PLACEMENT_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.ComplianceIssueImpl <em>Compliance Issue</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.ComplianceIssueImpl
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getComplianceIssue()
     * @generated
     */
    int COMPLIANCE_ISSUE = 5;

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
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctKind <em>Duct Kind</em>}' enum.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctKind
     * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getDuctKind()
     * @generated
     */
    int DUCT_KIND = 6;

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork <em>Duct Network</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Duct Network</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork
     * @generated
     */
    EClass getDuctNetwork();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getName()
     * @see #getDuctNetwork()
     * @generated
     */
    EAttribute getDuctNetwork_Name();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getRooms <em>Rooms</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Rooms</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getRooms()
     * @see #getDuctNetwork()
     * @generated
     */
    EReference getDuctNetwork_Rooms();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getFireWalls <em>Fire Walls</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Fire Walls</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getFireWalls()
     * @see #getDuctNetwork()
     * @generated
     */
    EReference getDuctNetwork_FireWalls();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getSegments <em>Segments</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Segments</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getSegments()
     * @see #getDuctNetwork()
     * @generated
     */
    EReference getDuctNetwork_Segments();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getIssues <em>Issues</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Issues</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getIssues()
     * @see #getDuctNetwork()
     * @generated
     */
    EReference getDuctNetwork_Issues();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.ducts.Room <em>Room</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Room</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.Room
     * @generated
     */
    EClass getRoom();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.Room#getName()
     * @see #getRoom()
     * @generated
     */
    EAttribute getRoom_Name();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getStartX <em>Start X</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Start X</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.Room#getStartX()
     * @see #getRoom()
     * @generated
     */
    EAttribute getRoom_StartX();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getEndX <em>End X</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>End X</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.Room#getEndX()
     * @see #getRoom()
     * @generated
     */
    EAttribute getRoom_EndX();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall <em>Fire Wall</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Fire Wall</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.FireWall
     * @generated
     */
    EClass getFireWall();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getId <em>Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.FireWall#getId()
     * @see #getFireWall()
     * @generated
     */
    EAttribute getFireWall_Id();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getPositionX <em>Position X</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Position X</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.FireWall#getPositionX()
     * @see #getFireWall()
     * @generated
     */
    EAttribute getFireWall_PositionX();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getThickness <em>Thickness</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Thickness</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.FireWall#getThickness()
     * @see #getFireWall()
     * @generated
     */
    EAttribute getFireWall_Thickness();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment <em>Duct Segment</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Duct Segment</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctSegment
     * @generated
     */
    EClass getDuctSegment();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getId <em>Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getId()
     * @see #getDuctSegment()
     * @generated
     */
    EAttribute getDuctSegment_Id();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getKind <em>Kind</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Kind</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getKind()
     * @see #getDuctSegment()
     * @generated
     */
    EAttribute getDuctSegment_Kind();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getStartX <em>Start X</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Start X</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getStartX()
     * @see #getDuctSegment()
     * @generated
     */
    EAttribute getDuctSegment_StartX();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getEndX <em>End X</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>End X</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getEndX()
     * @see #getDuctSegment()
     * @generated
     */
    EAttribute getDuctSegment_EndX();

    /**
     * Returns the meta object for the reference list '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getConnectedTo <em>Connected To</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference list '<em>Connected To</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getConnectedTo()
     * @see #getDuctSegment()
     * @generated
     */
    EReference getDuctSegment_ConnectedTo();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getDampers <em>Dampers</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Dampers</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getDampers()
     * @see #getDuctSegment()
     * @generated
     */
    EReference getDuctSegment_Dampers();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement <em>Damper Placement</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Damper Placement</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement
     * @generated
     */
    EClass getDamperPlacement();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getHvacElementId <em>Hvac Element Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Hvac Element Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getHvacElementId()
     * @see #getDamperPlacement()
     * @generated
     */
    EAttribute getDamperPlacement_HvacElementId();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getX <em>X</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>X</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getX()
     * @see #getDamperPlacement()
     * @generated
     */
    EAttribute getDamperPlacement_X();

    /**
     * Returns the meta object for the reference '{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getWall <em>Wall</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference '<em>Wall</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getWall()
     * @see #getDamperPlacement()
     * @generated
     */
    EReference getDamperPlacement_Wall();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue <em>Compliance Issue</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Compliance Issue</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue
     * @generated
     */
    EClass getComplianceIssue();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue#getElementId <em>Element Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Element Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue#getElementId()
     * @see #getComplianceIssue()
     * @generated
     */
    EAttribute getComplianceIssue_ElementId();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue#getMessage <em>Message</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Message</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue#getMessage()
     * @see #getComplianceIssue()
     * @generated
     */
    EAttribute getComplianceIssue_Message();

    /**
     * Returns the meta object for enum '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctKind <em>Duct Kind</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for enum '<em>Duct Kind</em>'.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctKind
     * @generated
     */
    EEnum getDuctKind();

    /**
     * Returns the factory that creates the instances of the model.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the factory that creates the instances of the model.
     * @generated
     */
    DuctsFactory getDuctsFactory();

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
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl <em>Duct Network</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctNetworkImpl
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getDuctNetwork()
         * @generated
         */
        EClass DUCT_NETWORK = eINSTANCE.getDuctNetwork();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DUCT_NETWORK__NAME = eINSTANCE.getDuctNetwork_Name();

        /**
         * The meta object literal for the '<em><b>Rooms</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT_NETWORK__ROOMS = eINSTANCE.getDuctNetwork_Rooms();

        /**
         * The meta object literal for the '<em><b>Fire Walls</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT_NETWORK__FIRE_WALLS = eINSTANCE.getDuctNetwork_FireWalls();

        /**
         * The meta object literal for the '<em><b>Segments</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT_NETWORK__SEGMENTS = eINSTANCE.getDuctNetwork_Segments();

        /**
         * The meta object literal for the '<em><b>Issues</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT_NETWORK__ISSUES = eINSTANCE.getDuctNetwork_Issues();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.RoomImpl <em>Room</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.RoomImpl
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getRoom()
         * @generated
         */
        EClass ROOM = eINSTANCE.getRoom();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute ROOM__NAME = eINSTANCE.getRoom_Name();

        /**
         * The meta object literal for the '<em><b>Start X</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute ROOM__START_X = eINSTANCE.getRoom_StartX();

        /**
         * The meta object literal for the '<em><b>End X</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute ROOM__END_X = eINSTANCE.getRoom_EndX();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.FireWallImpl <em>Fire Wall</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.FireWallImpl
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getFireWall()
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
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl <em>Duct Segment</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctSegmentImpl
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getDuctSegment()
         * @generated
         */
        EClass DUCT_SEGMENT = eINSTANCE.getDuctSegment();

        /**
         * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DUCT_SEGMENT__ID = eINSTANCE.getDuctSegment_Id();

        /**
         * The meta object literal for the '<em><b>Kind</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DUCT_SEGMENT__KIND = eINSTANCE.getDuctSegment_Kind();

        /**
         * The meta object literal for the '<em><b>Start X</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DUCT_SEGMENT__START_X = eINSTANCE.getDuctSegment_StartX();

        /**
         * The meta object literal for the '<em><b>End X</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DUCT_SEGMENT__END_X = eINSTANCE.getDuctSegment_EndX();

        /**
         * The meta object literal for the '<em><b>Connected To</b></em>' reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT_SEGMENT__CONNECTED_TO = eINSTANCE.getDuctSegment_ConnectedTo();

        /**
         * The meta object literal for the '<em><b>Dampers</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT_SEGMENT__DAMPERS = eINSTANCE.getDuctSegment_Dampers();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.DamperPlacementImpl <em>Damper Placement</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DamperPlacementImpl
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getDamperPlacement()
         * @generated
         */
        EClass DAMPER_PLACEMENT = eINSTANCE.getDamperPlacement();

        /**
         * The meta object literal for the '<em><b>Hvac Element Id</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DAMPER_PLACEMENT__HVAC_ELEMENT_ID = eINSTANCE.getDamperPlacement_HvacElementId();

        /**
         * The meta object literal for the '<em><b>X</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DAMPER_PLACEMENT__X = eINSTANCE.getDamperPlacement_X();

        /**
         * The meta object literal for the '<em><b>Wall</b></em>' reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DAMPER_PLACEMENT__WALL = eINSTANCE.getDamperPlacement_Wall();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.ducts.impl.ComplianceIssueImpl <em>Compliance Issue</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.ComplianceIssueImpl
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getComplianceIssue()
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

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctKind <em>Duct Kind</em>}' enum.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.ducts.DuctKind
         * @see tools.vitruv.methodologisttemplate.model.ducts.impl.DuctsPackageImpl#getDuctKind()
         * @generated
         */
        EEnum DUCT_KIND = eINSTANCE.getDuctKind();
    }
} // DuctsPackage
