/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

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
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacFactory
 * @model kind="package"
 * @generated
 */
public interface HvacPackage extends EPackage {
    /**
     * The package name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNAME = "hvac";

    /**
     * The package namespace URI.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNS_URI = "http://vitruv.tools/methodologisttemplate/hvac";

    /**
     * The package namespace name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNS_PREFIX = "hvac";

    /**
     * The singleton instance of the package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    HvacPackage eINSTANCE = tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl.init();

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.PositionImpl <em>Position</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.PositionImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getPosition()
     * @generated
     */
    int POSITION = 0;

    /**
     * The feature id for the '<em><b>X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int POSITION__X = 0;

    /**
     * The feature id for the '<em><b>Y</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int POSITION__Y = 1;

    /**
     * The feature id for the '<em><b>Z</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int POSITION__Z = 2;

    /**
     * The number of structural features of the '<em>Position</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int POSITION_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>Position</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int POSITION_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.SizeImpl <em>Size</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.SizeImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getSize()
     * @generated
     */
    int SIZE = 1;

    /**
     * The feature id for the '<em><b>Width</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SIZE__WIDTH = 0;

    /**
     * The feature id for the '<em><b>Height</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SIZE__HEIGHT = 1;

    /**
     * The feature id for the '<em><b>Length</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SIZE__LENGTH = 2;

    /**
     * The number of structural features of the '<em>Size</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SIZE_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>Size</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SIZE_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.AirSystemImpl <em>Air System</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.AirSystemImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getAirSystem()
     * @generated
     */
    int AIR_SYSTEM = 2;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AIR_SYSTEM__NAME = 0;

    /**
     * The feature id for the '<em><b>Rooms</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AIR_SYSTEM__ROOMS = 1;

    /**
     * The feature id for the '<em><b>Ducts</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AIR_SYSTEM__DUCTS = 2;

    /**
     * The feature id for the '<em><b>Components</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AIR_SYSTEM__COMPONENTS = 3;

    /**
     * The number of structural features of the '<em>Air System</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AIR_SYSTEM_FEATURE_COUNT = 4;

    /**
     * The number of operations of the '<em>Air System</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AIR_SYSTEM_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.RoomImpl <em>Room</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.RoomImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getRoom()
     * @generated
     */
    int ROOM = 3;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ROOM__NAME = 0;

    /**
     * The feature id for the '<em><b>Size</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ROOM__SIZE = 1;

    /**
     * The feature id for the '<em><b>Ducts</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ROOM__DUCTS = 2;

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
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl <em>Duct</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getDuct()
     * @generated
     */
    int DUCT = 4;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT__ID = 0;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT__NAME = 1;

    /**
     * The feature id for the '<em><b>Position</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT__POSITION = 2;

    /**
     * The feature id for the '<em><b>Size</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT__SIZE = 3;

    /**
     * The feature id for the '<em><b>Located In</b></em>' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT__LOCATED_IN = 4;

    /**
     * The feature id for the '<em><b>Fire Dampers</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT__FIRE_DAMPERS = 5;

    /**
     * The number of structural features of the '<em>Duct</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_FEATURE_COUNT = 6;

    /**
     * The number of operations of the '<em>Duct</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int DUCT_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.HVACComponentImpl <em>HVAC Component</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HVACComponentImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getHVACComponent()
     * @generated
     */
    int HVAC_COMPONENT = 5;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int HVAC_COMPONENT__ID = 0;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int HVAC_COMPONENT__NAME = 1;

    /**
     * The feature id for the '<em><b>Position</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int HVAC_COMPONENT__POSITION = 2;

    /**
     * The number of structural features of the '<em>HVAC Component</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int HVAC_COMPONENT_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>HVAC Component</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int HVAC_COMPONENT_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.FireDamperImpl <em>Fire Damper</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.FireDamperImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getFireDamper()
     * @generated
     */
    int FIRE_DAMPER = 6;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__ID = HVAC_COMPONENT__ID;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__NAME = HVAC_COMPONENT__NAME;

    /**
     * The feature id for the '<em><b>Position</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__POSITION = HVAC_COMPONENT__POSITION;

    /**
     * The feature id for the '<em><b>Installed In</b></em>' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__INSTALLED_IN = HVAC_COMPONENT_FEATURE_COUNT + 0;

    /**
     * The number of structural features of the '<em>Fire Damper</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER_FEATURE_COUNT = HVAC_COMPONENT_FEATURE_COUNT + 1;

    /**
     * The number of operations of the '<em>Fire Damper</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER_OPERATION_COUNT = HVAC_COMPONENT_OPERATION_COUNT + 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.FanImpl <em>Fan</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.FanImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getFan()
     * @generated
     */
    int FAN = 7;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FAN__ID = HVAC_COMPONENT__ID;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FAN__NAME = HVAC_COMPONENT__NAME;

    /**
     * The feature id for the '<em><b>Position</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FAN__POSITION = HVAC_COMPONENT__POSITION;

    /**
     * The feature id for the '<em><b>Flow Rate</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FAN__FLOW_RATE = HVAC_COMPONENT_FEATURE_COUNT + 0;

    /**
     * The feature id for the '<em><b>Power</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FAN__POWER = HVAC_COMPONENT_FEATURE_COUNT + 1;

    /**
     * The number of structural features of the '<em>Fan</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FAN_FEATURE_COUNT = HVAC_COMPONENT_FEATURE_COUNT + 2;

    /**
     * The number of operations of the '<em>Fan</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FAN_OPERATION_COUNT = HVAC_COMPONENT_OPERATION_COUNT + 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.SensorImpl <em>Sensor</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.SensorImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getSensor()
     * @generated
     */
    int SENSOR = 8;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__ID = HVAC_COMPONENT__ID;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__NAME = HVAC_COMPONENT__NAME;

    /**
     * The feature id for the '<em><b>Position</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__POSITION = HVAC_COMPONENT__POSITION;

    /**
     * The feature id for the '<em><b>Sensor Type</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__SENSOR_TYPE = HVAC_COMPONENT_FEATURE_COUNT + 0;

    /**
     * The feature id for the '<em><b>Unit</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__UNIT = HVAC_COMPONENT_FEATURE_COUNT + 1;

    /**
     * The number of structural features of the '<em>Sensor</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR_FEATURE_COUNT = HVAC_COMPONENT_FEATURE_COUNT + 2;

    /**
     * The number of operations of the '<em>Sensor</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR_OPERATION_COUNT = HVAC_COMPONENT_OPERATION_COUNT + 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.ActuatorImpl <em>Actuator</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.ActuatorImpl
     * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getActuator()
     * @generated
     */
    int ACTUATOR = 9;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__ID = HVAC_COMPONENT__ID;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__NAME = HVAC_COMPONENT__NAME;

    /**
     * The feature id for the '<em><b>Position</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__POSITION = HVAC_COMPONENT__POSITION;

    /**
     * The feature id for the '<em><b>Actuator Type</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__ACTUATOR_TYPE = HVAC_COMPONENT_FEATURE_COUNT + 0;

    /**
     * The number of structural features of the '<em>Actuator</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR_FEATURE_COUNT = HVAC_COMPONENT_FEATURE_COUNT + 1;

    /**
     * The number of operations of the '<em>Actuator</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR_OPERATION_COUNT = HVAC_COMPONENT_OPERATION_COUNT + 0;

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.Position <em>Position</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Position</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Position
     * @generated
     */
    EClass getPosition();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getX <em>X</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>X</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Position#getX()
     * @see #getPosition()
     * @generated
     */
    EAttribute getPosition_X();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getY <em>Y</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Y</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Position#getY()
     * @see #getPosition()
     * @generated
     */
    EAttribute getPosition_Y();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getZ <em>Z</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Z</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Position#getZ()
     * @see #getPosition()
     * @generated
     */
    EAttribute getPosition_Z();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.Size <em>Size</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Size</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Size
     * @generated
     */
    EClass getSize();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getWidth <em>Width</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Width</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Size#getWidth()
     * @see #getSize()
     * @generated
     */
    EAttribute getSize_Width();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getHeight <em>Height</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Height</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Size#getHeight()
     * @see #getSize()
     * @generated
     */
    EAttribute getSize_Height();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getLength <em>Length</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Length</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Size#getLength()
     * @see #getSize()
     * @generated
     */
    EAttribute getSize_Length();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem <em>Air System</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Air System</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.AirSystem
     * @generated
     */
    EClass getAirSystem();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getName()
     * @see #getAirSystem()
     * @generated
     */
    EAttribute getAirSystem_Name();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getRooms <em>Rooms</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Rooms</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getRooms()
     * @see #getAirSystem()
     * @generated
     */
    EReference getAirSystem_Rooms();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getDucts <em>Ducts</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Ducts</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getDucts()
     * @see #getAirSystem()
     * @generated
     */
    EReference getAirSystem_Ducts();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getComponents <em>Components</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Components</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getComponents()
     * @see #getAirSystem()
     * @generated
     */
    EReference getAirSystem_Components();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.Room <em>Room</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Room</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Room
     * @generated
     */
    EClass getRoom();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Room#getName()
     * @see #getRoom()
     * @generated
     */
    EAttribute getRoom_Name();

    /**
     * Returns the meta object for the containment reference '{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getSize <em>Size</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference '<em>Size</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Room#getSize()
     * @see #getRoom()
     * @generated
     */
    EReference getRoom_Size();

    /**
     * Returns the meta object for the reference list '{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getDucts <em>Ducts</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference list '<em>Ducts</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Room#getDucts()
     * @see #getRoom()
     * @generated
     */
    EReference getRoom_Ducts();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct <em>Duct</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Duct</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct
     * @generated
     */
    EClass getDuct();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getId <em>Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct#getId()
     * @see #getDuct()
     * @generated
     */
    EAttribute getDuct_Id();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct#getName()
     * @see #getDuct()
     * @generated
     */
    EAttribute getDuct_Name();

    /**
     * Returns the meta object for the containment reference '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getPosition <em>Position</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference '<em>Position</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct#getPosition()
     * @see #getDuct()
     * @generated
     */
    EReference getDuct_Position();

    /**
     * Returns the meta object for the containment reference '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getSize <em>Size</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference '<em>Size</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct#getSize()
     * @see #getDuct()
     * @generated
     */
    EReference getDuct_Size();

    /**
     * Returns the meta object for the reference '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getLocatedIn <em>Located In</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference '<em>Located In</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct#getLocatedIn()
     * @see #getDuct()
     * @generated
     */
    EReference getDuct_LocatedIn();

    /**
     * Returns the meta object for the reference list '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getFireDampers <em>Fire Dampers</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference list '<em>Fire Dampers</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct#getFireDampers()
     * @see #getDuct()
     * @generated
     */
    EReference getDuct_FireDampers();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent <em>HVAC Component</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>HVAC Component</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HVACComponent
     * @generated
     */
    EClass getHVACComponent();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getId <em>Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getId()
     * @see #getHVACComponent()
     * @generated
     */
    EAttribute getHVACComponent_Id();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getName()
     * @see #getHVACComponent()
     * @generated
     */
    EAttribute getHVACComponent_Name();

    /**
     * Returns the meta object for the containment reference '{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getPosition <em>Position</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference '<em>Position</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getPosition()
     * @see #getHVACComponent()
     * @generated
     */
    EReference getHVACComponent_Position();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.FireDamper <em>Fire Damper</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Fire Damper</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.FireDamper
     * @generated
     */
    EClass getFireDamper();

    /**
     * Returns the meta object for the reference '{@link tools.vitruv.methodologisttemplate.model.hvac.FireDamper#getInstalledIn <em>Installed In</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference '<em>Installed In</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.FireDamper#getInstalledIn()
     * @see #getFireDamper()
     * @generated
     */
    EReference getFireDamper_InstalledIn();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.Fan <em>Fan</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Fan</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Fan
     * @generated
     */
    EClass getFan();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Fan#getFlowRate <em>Flow Rate</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Flow Rate</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Fan#getFlowRate()
     * @see #getFan()
     * @generated
     */
    EAttribute getFan_FlowRate();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Fan#getPower <em>Power</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Power</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Fan#getPower()
     * @see #getFan()
     * @generated
     */
    EAttribute getFan_Power();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.Sensor <em>Sensor</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Sensor</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Sensor
     * @generated
     */
    EClass getSensor();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Sensor#getSensorType <em>Sensor Type</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Sensor Type</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Sensor#getSensorType()
     * @see #getSensor()
     * @generated
     */
    EAttribute getSensor_SensorType();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Sensor#getUnit <em>Unit</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Unit</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Sensor#getUnit()
     * @see #getSensor()
     * @generated
     */
    EAttribute getSensor_Unit();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.hvac.Actuator <em>Actuator</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Actuator</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Actuator
     * @generated
     */
    EClass getActuator();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.hvac.Actuator#getActuatorType <em>Actuator Type</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Actuator Type</em>'.
     * @see tools.vitruv.methodologisttemplate.model.hvac.Actuator#getActuatorType()
     * @see #getActuator()
     * @generated
     */
    EAttribute getActuator_ActuatorType();

    /**
     * Returns the factory that creates the instances of the model.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the factory that creates the instances of the model.
     * @generated
     */
    HvacFactory getHvacFactory();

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
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.PositionImpl <em>Position</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.PositionImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getPosition()
         * @generated
         */
        EClass POSITION = eINSTANCE.getPosition();

        /**
         * The meta object literal for the '<em><b>X</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute POSITION__X = eINSTANCE.getPosition_X();

        /**
         * The meta object literal for the '<em><b>Y</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute POSITION__Y = eINSTANCE.getPosition_Y();

        /**
         * The meta object literal for the '<em><b>Z</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute POSITION__Z = eINSTANCE.getPosition_Z();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.SizeImpl <em>Size</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.SizeImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getSize()
         * @generated
         */
        EClass SIZE = eINSTANCE.getSize();

        /**
         * The meta object literal for the '<em><b>Width</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute SIZE__WIDTH = eINSTANCE.getSize_Width();

        /**
         * The meta object literal for the '<em><b>Height</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute SIZE__HEIGHT = eINSTANCE.getSize_Height();

        /**
         * The meta object literal for the '<em><b>Length</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute SIZE__LENGTH = eINSTANCE.getSize_Length();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.AirSystemImpl <em>Air System</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.AirSystemImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getAirSystem()
         * @generated
         */
        EClass AIR_SYSTEM = eINSTANCE.getAirSystem();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute AIR_SYSTEM__NAME = eINSTANCE.getAirSystem_Name();

        /**
         * The meta object literal for the '<em><b>Rooms</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference AIR_SYSTEM__ROOMS = eINSTANCE.getAirSystem_Rooms();

        /**
         * The meta object literal for the '<em><b>Ducts</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference AIR_SYSTEM__DUCTS = eINSTANCE.getAirSystem_Ducts();

        /**
         * The meta object literal for the '<em><b>Components</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference AIR_SYSTEM__COMPONENTS = eINSTANCE.getAirSystem_Components();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.RoomImpl <em>Room</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.RoomImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getRoom()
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
         * The meta object literal for the '<em><b>Size</b></em>' containment reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference ROOM__SIZE = eINSTANCE.getRoom_Size();

        /**
         * The meta object literal for the '<em><b>Ducts</b></em>' reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference ROOM__DUCTS = eINSTANCE.getRoom_Ducts();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl <em>Duct</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.DuctImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getDuct()
         * @generated
         */
        EClass DUCT = eINSTANCE.getDuct();

        /**
         * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DUCT__ID = eINSTANCE.getDuct_Id();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute DUCT__NAME = eINSTANCE.getDuct_Name();

        /**
         * The meta object literal for the '<em><b>Position</b></em>' containment reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT__POSITION = eINSTANCE.getDuct_Position();

        /**
         * The meta object literal for the '<em><b>Size</b></em>' containment reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT__SIZE = eINSTANCE.getDuct_Size();

        /**
         * The meta object literal for the '<em><b>Located In</b></em>' reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT__LOCATED_IN = eINSTANCE.getDuct_LocatedIn();

        /**
         * The meta object literal for the '<em><b>Fire Dampers</b></em>' reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference DUCT__FIRE_DAMPERS = eINSTANCE.getDuct_FireDampers();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.HVACComponentImpl <em>HVAC Component</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HVACComponentImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getHVACComponent()
         * @generated
         */
        EClass HVAC_COMPONENT = eINSTANCE.getHVACComponent();

        /**
         * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute HVAC_COMPONENT__ID = eINSTANCE.getHVACComponent_Id();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute HVAC_COMPONENT__NAME = eINSTANCE.getHVACComponent_Name();

        /**
         * The meta object literal for the '<em><b>Position</b></em>' containment reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference HVAC_COMPONENT__POSITION = eINSTANCE.getHVACComponent_Position();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.FireDamperImpl <em>Fire Damper</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.FireDamperImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getFireDamper()
         * @generated
         */
        EClass FIRE_DAMPER = eINSTANCE.getFireDamper();

        /**
         * The meta object literal for the '<em><b>Installed In</b></em>' reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference FIRE_DAMPER__INSTALLED_IN = eINSTANCE.getFireDamper_InstalledIn();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.FanImpl <em>Fan</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.FanImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getFan()
         * @generated
         */
        EClass FAN = eINSTANCE.getFan();

        /**
         * The meta object literal for the '<em><b>Flow Rate</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FAN__FLOW_RATE = eINSTANCE.getFan_FlowRate();

        /**
         * The meta object literal for the '<em><b>Power</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FAN__POWER = eINSTANCE.getFan_Power();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.SensorImpl <em>Sensor</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.SensorImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getSensor()
         * @generated
         */
        EClass SENSOR = eINSTANCE.getSensor();

        /**
         * The meta object literal for the '<em><b>Sensor Type</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute SENSOR__SENSOR_TYPE = eINSTANCE.getSensor_SensorType();

        /**
         * The meta object literal for the '<em><b>Unit</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute SENSOR__UNIT = eINSTANCE.getSensor_Unit();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.hvac.impl.ActuatorImpl <em>Actuator</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.ActuatorImpl
         * @see tools.vitruv.methodologisttemplate.model.hvac.impl.HvacPackageImpl#getActuator()
         * @generated
         */
        EClass ACTUATOR = eINSTANCE.getActuator();

        /**
         * The meta object literal for the '<em><b>Actuator Type</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute ACTUATOR__ACTUATOR_TYPE = eINSTANCE.getActuator_ActuatorType();
    }
} // HvacPackage
