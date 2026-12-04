/**
 */
package tools.vitruv.methodologisttemplate.model.io;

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
 * @see tools.vitruv.methodologisttemplate.model.io.IoFactory
 * @model kind="package"
 * @generated
 */
public interface IoPackage extends EPackage {
    /**
     * The package name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNAME = "io";

    /**
     * The package namespace URI.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNS_URI = "http://vitruv.tools/methodologisttemplate/io";

    /**
     * The package namespace name.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    String eNS_PREFIX = "io";

    /**
     * The singleton instance of the package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    IoPackage eINSTANCE = tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl.init();

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.AutomationSystemImpl <em>Automation System</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.impl.AutomationSystemImpl
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getAutomationSystem()
     * @generated
     */
    int AUTOMATION_SYSTEM = 0;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AUTOMATION_SYSTEM__NAME = 0;

    /**
     * The feature id for the '<em><b>Components</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AUTOMATION_SYSTEM__COMPONENTS = 1;

    /**
     * The feature id for the '<em><b>Connections</b></em>' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AUTOMATION_SYSTEM__CONNECTIONS = 2;

    /**
     * The number of structural features of the '<em>Automation System</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AUTOMATION_SYSTEM_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>Automation System</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int AUTOMATION_SYSTEM_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.ComponentImpl <em>Component</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.impl.ComponentImpl
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getComponent()
     * @generated
     */
    int COMPONENT = 1;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPONENT__ID = 0;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPONENT__NAME = 1;

    /**
     * The feature id for the '<em><b>Outgoing Connections</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPONENT__OUTGOING_CONNECTIONS = 2;

    /**
     * The feature id for the '<em><b>Incoming Connections</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPONENT__INCOMING_CONNECTIONS = 3;

    /**
     * The number of structural features of the '<em>Component</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPONENT_FEATURE_COUNT = 4;

    /**
     * The number of operations of the '<em>Component</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int COMPONENT_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.ConnectionImpl <em>Connection</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.impl.ConnectionImpl
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getConnection()
     * @generated
     */
    int CONNECTION = 2;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int CONNECTION__NAME = 0;

    /**
     * The feature id for the '<em><b>Source</b></em>' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int CONNECTION__SOURCE = 1;

    /**
     * The feature id for the '<em><b>Target</b></em>' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int CONNECTION__TARGET = 2;

    /**
     * The number of structural features of the '<em>Connection</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int CONNECTION_FEATURE_COUNT = 3;

    /**
     * The number of operations of the '<em>Connection</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int CONNECTION_OPERATION_COUNT = 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.SensorImpl <em>Sensor</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.impl.SensorImpl
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getSensor()
     * @generated
     */
    int SENSOR = 3;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__ID = COMPONENT__ID;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__NAME = COMPONENT__NAME;

    /**
     * The feature id for the '<em><b>Outgoing Connections</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__OUTGOING_CONNECTIONS = COMPONENT__OUTGOING_CONNECTIONS;

    /**
     * The feature id for the '<em><b>Incoming Connections</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__INCOMING_CONNECTIONS = COMPONENT__INCOMING_CONNECTIONS;

    /**
     * The feature id for the '<em><b>Sensor Type</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__SENSOR_TYPE = COMPONENT_FEATURE_COUNT + 0;

    /**
     * The feature id for the '<em><b>Unit</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__UNIT = COMPONENT_FEATURE_COUNT + 1;

    /**
     * The feature id for the '<em><b>Monitors</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR__MONITORS = COMPONENT_FEATURE_COUNT + 2;

    /**
     * The number of structural features of the '<em>Sensor</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR_FEATURE_COUNT = COMPONENT_FEATURE_COUNT + 3;

    /**
     * The number of operations of the '<em>Sensor</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int SENSOR_OPERATION_COUNT = COMPONENT_OPERATION_COUNT + 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.ActuatorImpl <em>Actuator</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.impl.ActuatorImpl
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getActuator()
     * @generated
     */
    int ACTUATOR = 4;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__ID = COMPONENT__ID;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__NAME = COMPONENT__NAME;

    /**
     * The feature id for the '<em><b>Outgoing Connections</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__OUTGOING_CONNECTIONS = COMPONENT__OUTGOING_CONNECTIONS;

    /**
     * The feature id for the '<em><b>Incoming Connections</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__INCOMING_CONNECTIONS = COMPONENT__INCOMING_CONNECTIONS;

    /**
     * The feature id for the '<em><b>Actuator Type</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__ACTUATOR_TYPE = COMPONENT_FEATURE_COUNT + 0;

    /**
     * The feature id for the '<em><b>Controls</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR__CONTROLS = COMPONENT_FEATURE_COUNT + 1;

    /**
     * The number of structural features of the '<em>Actuator</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR_FEATURE_COUNT = COMPONENT_FEATURE_COUNT + 2;

    /**
     * The number of operations of the '<em>Actuator</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int ACTUATOR_OPERATION_COUNT = COMPONENT_OPERATION_COUNT + 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.FireDamperImpl <em>Fire Damper</em>}' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.impl.FireDamperImpl
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getFireDamper()
     * @generated
     */
    int FIRE_DAMPER = 5;

    /**
     * The feature id for the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__ID = COMPONENT__ID;

    /**
     * The feature id for the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__NAME = COMPONENT__NAME;

    /**
     * The feature id for the '<em><b>Outgoing Connections</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__OUTGOING_CONNECTIONS = COMPONENT__OUTGOING_CONNECTIONS;

    /**
     * The feature id for the '<em><b>Incoming Connections</b></em>' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__INCOMING_CONNECTIONS = COMPONENT__INCOMING_CONNECTIONS;

    /**
     * The feature id for the '<em><b>Status</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__STATUS = COMPONENT_FEATURE_COUNT + 0;

    /**
     * The feature id for the '<em><b>Damper Type</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER__DAMPER_TYPE = COMPONENT_FEATURE_COUNT + 1;

    /**
     * The number of structural features of the '<em>Fire Damper</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER_FEATURE_COUNT = COMPONENT_FEATURE_COUNT + 2;

    /**
     * The number of operations of the '<em>Fire Damper</em>' class.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     * @ordered
     */
    int FIRE_DAMPER_OPERATION_COUNT = COMPONENT_OPERATION_COUNT + 0;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.FireDamperStatus <em>Fire Damper Status</em>}' enum.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamperStatus
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getFireDamperStatus()
     * @generated
     */
    int FIRE_DAMPER_STATUS = 6;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.FireDamperType <em>Fire Damper Type</em>}' enum.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamperType
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getFireDamperType()
     * @generated
     */
    int FIRE_DAMPER_TYPE = 7;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.SensorType <em>Sensor Type</em>}' enum.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.SensorType
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getSensorType()
     * @generated
     */
    int SENSOR_TYPE = 8;

    /**
     * The meta object id for the '{@link tools.vitruv.methodologisttemplate.model.io.ActuatorType <em>Actuator Type</em>}' enum.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see tools.vitruv.methodologisttemplate.model.io.ActuatorType
     * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getActuatorType()
     * @generated
     */
    int ACTUATOR_TYPE = 9;

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.io.AutomationSystem <em>Automation System</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Automation System</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.AutomationSystem
     * @generated
     */
    EClass getAutomationSystem();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getName()
     * @see #getAutomationSystem()
     * @generated
     */
    EAttribute getAutomationSystem_Name();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getComponents <em>Components</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Components</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getComponents()
     * @see #getAutomationSystem()
     * @generated
     */
    EReference getAutomationSystem_Components();

    /**
     * Returns the meta object for the containment reference list '{@link tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getConnections <em>Connections</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the containment reference list '<em>Connections</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getConnections()
     * @see #getAutomationSystem()
     * @generated
     */
    EReference getAutomationSystem_Connections();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.io.Component <em>Component</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Component</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Component
     * @generated
     */
    EClass getComponent();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.Component#getId <em>Id</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Id</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Component#getId()
     * @see #getComponent()
     * @generated
     */
    EAttribute getComponent_Id();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.Component#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Component#getName()
     * @see #getComponent()
     * @generated
     */
    EAttribute getComponent_Name();

    /**
     * Returns the meta object for the reference list '{@link tools.vitruv.methodologisttemplate.model.io.Component#getOutgoingConnections <em>Outgoing Connections</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference list '<em>Outgoing Connections</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Component#getOutgoingConnections()
     * @see #getComponent()
     * @generated
     */
    EReference getComponent_OutgoingConnections();

    /**
     * Returns the meta object for the reference list '{@link tools.vitruv.methodologisttemplate.model.io.Component#getIncomingConnections <em>Incoming Connections</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference list '<em>Incoming Connections</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Component#getIncomingConnections()
     * @see #getComponent()
     * @generated
     */
    EReference getComponent_IncomingConnections();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.io.Connection <em>Connection</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Connection</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Connection
     * @generated
     */
    EClass getConnection();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.Connection#getName <em>Name</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Name</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Connection#getName()
     * @see #getConnection()
     * @generated
     */
    EAttribute getConnection_Name();

    /**
     * Returns the meta object for the reference '{@link tools.vitruv.methodologisttemplate.model.io.Connection#getSource <em>Source</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference '<em>Source</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Connection#getSource()
     * @see #getConnection()
     * @generated
     */
    EReference getConnection_Source();

    /**
     * Returns the meta object for the reference '{@link tools.vitruv.methodologisttemplate.model.io.Connection#getTarget <em>Target</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference '<em>Target</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Connection#getTarget()
     * @see #getConnection()
     * @generated
     */
    EReference getConnection_Target();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.io.Sensor <em>Sensor</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Sensor</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Sensor
     * @generated
     */
    EClass getSensor();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.Sensor#getSensorType <em>Sensor Type</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Sensor Type</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Sensor#getSensorType()
     * @see #getSensor()
     * @generated
     */
    EAttribute getSensor_SensorType();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.Sensor#getUnit <em>Unit</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Unit</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Sensor#getUnit()
     * @see #getSensor()
     * @generated
     */
    EAttribute getSensor_Unit();

    /**
     * Returns the meta object for the reference list '{@link tools.vitruv.methodologisttemplate.model.io.Sensor#getMonitors <em>Monitors</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference list '<em>Monitors</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Sensor#getMonitors()
     * @see #getSensor()
     * @generated
     */
    EReference getSensor_Monitors();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.io.Actuator <em>Actuator</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Actuator</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Actuator
     * @generated
     */
    EClass getActuator();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.Actuator#getActuatorType <em>Actuator Type</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Actuator Type</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Actuator#getActuatorType()
     * @see #getActuator()
     * @generated
     */
    EAttribute getActuator_ActuatorType();

    /**
     * Returns the meta object for the reference list '{@link tools.vitruv.methodologisttemplate.model.io.Actuator#getControls <em>Controls</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the reference list '<em>Controls</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.Actuator#getControls()
     * @see #getActuator()
     * @generated
     */
    EReference getActuator_Controls();

    /**
     * Returns the meta object for class '{@link tools.vitruv.methodologisttemplate.model.io.FireDamper <em>Fire Damper</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for class '<em>Fire Damper</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamper
     * @generated
     */
    EClass getFireDamper();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.FireDamper#getStatus <em>Status</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Status</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamper#getStatus()
     * @see #getFireDamper()
     * @generated
     */
    EAttribute getFireDamper_Status();

    /**
     * Returns the meta object for the attribute '{@link tools.vitruv.methodologisttemplate.model.io.FireDamper#getDamperType <em>Damper Type</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for the attribute '<em>Damper Type</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamper#getDamperType()
     * @see #getFireDamper()
     * @generated
     */
    EAttribute getFireDamper_DamperType();

    /**
     * Returns the meta object for enum '{@link tools.vitruv.methodologisttemplate.model.io.FireDamperStatus <em>Fire Damper Status</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for enum '<em>Fire Damper Status</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamperStatus
     * @generated
     */
    EEnum getFireDamperStatus();

    /**
     * Returns the meta object for enum '{@link tools.vitruv.methodologisttemplate.model.io.FireDamperType <em>Fire Damper Type</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for enum '<em>Fire Damper Type</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.FireDamperType
     * @generated
     */
    EEnum getFireDamperType();

    /**
     * Returns the meta object for enum '{@link tools.vitruv.methodologisttemplate.model.io.SensorType <em>Sensor Type</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for enum '<em>Sensor Type</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.SensorType
     * @generated
     */
    EEnum getSensorType();

    /**
     * Returns the meta object for enum '{@link tools.vitruv.methodologisttemplate.model.io.ActuatorType <em>Actuator Type</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the meta object for enum '<em>Actuator Type</em>'.
     * @see tools.vitruv.methodologisttemplate.model.io.ActuatorType
     * @generated
     */
    EEnum getActuatorType();

    /**
     * Returns the factory that creates the instances of the model.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the factory that creates the instances of the model.
     * @generated
     */
    IoFactory getIoFactory();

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
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.AutomationSystemImpl <em>Automation System</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.impl.AutomationSystemImpl
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getAutomationSystem()
         * @generated
         */
        EClass AUTOMATION_SYSTEM = eINSTANCE.getAutomationSystem();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute AUTOMATION_SYSTEM__NAME = eINSTANCE.getAutomationSystem_Name();

        /**
         * The meta object literal for the '<em><b>Components</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference AUTOMATION_SYSTEM__COMPONENTS = eINSTANCE.getAutomationSystem_Components();

        /**
         * The meta object literal for the '<em><b>Connections</b></em>' containment reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference AUTOMATION_SYSTEM__CONNECTIONS = eINSTANCE.getAutomationSystem_Connections();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.ComponentImpl <em>Component</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.impl.ComponentImpl
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getComponent()
         * @generated
         */
        EClass COMPONENT = eINSTANCE.getComponent();

        /**
         * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute COMPONENT__ID = eINSTANCE.getComponent_Id();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute COMPONENT__NAME = eINSTANCE.getComponent_Name();

        /**
         * The meta object literal for the '<em><b>Outgoing Connections</b></em>' reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference COMPONENT__OUTGOING_CONNECTIONS = eINSTANCE.getComponent_OutgoingConnections();

        /**
         * The meta object literal for the '<em><b>Incoming Connections</b></em>' reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference COMPONENT__INCOMING_CONNECTIONS = eINSTANCE.getComponent_IncomingConnections();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.ConnectionImpl <em>Connection</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.impl.ConnectionImpl
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getConnection()
         * @generated
         */
        EClass CONNECTION = eINSTANCE.getConnection();

        /**
         * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute CONNECTION__NAME = eINSTANCE.getConnection_Name();

        /**
         * The meta object literal for the '<em><b>Source</b></em>' reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference CONNECTION__SOURCE = eINSTANCE.getConnection_Source();

        /**
         * The meta object literal for the '<em><b>Target</b></em>' reference feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference CONNECTION__TARGET = eINSTANCE.getConnection_Target();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.SensorImpl <em>Sensor</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.impl.SensorImpl
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getSensor()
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
         * The meta object literal for the '<em><b>Monitors</b></em>' reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference SENSOR__MONITORS = eINSTANCE.getSensor_Monitors();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.ActuatorImpl <em>Actuator</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.impl.ActuatorImpl
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getActuator()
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

        /**
         * The meta object literal for the '<em><b>Controls</b></em>' reference list feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EReference ACTUATOR__CONTROLS = eINSTANCE.getActuator_Controls();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.impl.FireDamperImpl <em>Fire Damper</em>}' class.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.impl.FireDamperImpl
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getFireDamper()
         * @generated
         */
        EClass FIRE_DAMPER = eINSTANCE.getFireDamper();

        /**
         * The meta object literal for the '<em><b>Status</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FIRE_DAMPER__STATUS = eINSTANCE.getFireDamper_Status();

        /**
         * The meta object literal for the '<em><b>Damper Type</b></em>' attribute feature.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @generated
         */
        EAttribute FIRE_DAMPER__DAMPER_TYPE = eINSTANCE.getFireDamper_DamperType();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.FireDamperStatus <em>Fire Damper Status</em>}' enum.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.FireDamperStatus
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getFireDamperStatus()
         * @generated
         */
        EEnum FIRE_DAMPER_STATUS = eINSTANCE.getFireDamperStatus();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.FireDamperType <em>Fire Damper Type</em>}' enum.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.FireDamperType
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getFireDamperType()
         * @generated
         */
        EEnum FIRE_DAMPER_TYPE = eINSTANCE.getFireDamperType();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.SensorType <em>Sensor Type</em>}' enum.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.SensorType
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getSensorType()
         * @generated
         */
        EEnum SENSOR_TYPE = eINSTANCE.getSensorType();

        /**
         * The meta object literal for the '{@link tools.vitruv.methodologisttemplate.model.io.ActuatorType <em>Actuator Type</em>}' enum.
         * <!-- begin-user-doc -->
         * <!-- end-user-doc -->
         * @see tools.vitruv.methodologisttemplate.model.io.ActuatorType
         * @see tools.vitruv.methodologisttemplate.model.io.impl.IoPackageImpl#getActuatorType()
         * @generated
         */
        EEnum ACTUATOR_TYPE = eINSTANCE.getActuatorType();
    }
} // IoPackage
