/**
 */
package tools.vitruv.methodologisttemplate.model.io.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.impl.EPackageImpl;
import tools.vitruv.methodologisttemplate.model.io.Actuator;
import tools.vitruv.methodologisttemplate.model.io.ActuatorType;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;
import tools.vitruv.methodologisttemplate.model.io.Component;
import tools.vitruv.methodologisttemplate.model.io.Connection;
import tools.vitruv.methodologisttemplate.model.io.FireDamper;
import tools.vitruv.methodologisttemplate.model.io.FireDamperStatus;
import tools.vitruv.methodologisttemplate.model.io.FireDamperType;
import tools.vitruv.methodologisttemplate.model.io.IoFactory;
import tools.vitruv.methodologisttemplate.model.io.IoPackage;
import tools.vitruv.methodologisttemplate.model.io.Sensor;
import tools.vitruv.methodologisttemplate.model.io.SensorType;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class IoPackageImpl extends EPackageImpl implements IoPackage {
    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass automationSystemEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass componentEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass connectionEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass sensorEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass actuatorEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass fireDamperEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EEnum fireDamperStatusEEnum = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EEnum fireDamperTypeEEnum = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EEnum sensorTypeEEnum = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EEnum actuatorTypeEEnum = null;

    /**
     * Creates an instance of the model <b>Package</b>, registered with
     * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
     * package URI value.
     * <p>Note: the correct way to create the package is via the static
     * factory method {@link #init init()}, which also performs
     * initialization of the package, or returns the registered package,
     * if one already exists.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see org.eclipse.emf.ecore.EPackage.Registry
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#eNS_URI
     * @see #init()
     * @generated
     */
    private IoPackageImpl() {
        super(eNS_URI, IoFactory.eINSTANCE);
    }
    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private static boolean isInited = false;

    /**
     * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
     *
     * <p>This method is used to initialize {@link IoPackage#eINSTANCE} when that field is accessed.
     * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #eNS_URI
     * @see #createPackageContents()
     * @see #initializePackageContents()
     * @generated
     */
    public static IoPackage init() {
        if (isInited) return (IoPackage) EPackage.Registry.INSTANCE.getEPackage(IoPackage.eNS_URI);

        // Obtain or create and register package
        Object registeredIoPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
        IoPackageImpl theIoPackage = registeredIoPackage instanceof IoPackageImpl
                ? (IoPackageImpl) registeredIoPackage
                : new IoPackageImpl();

        isInited = true;

        // Create package meta-data objects
        theIoPackage.createPackageContents();

        // Initialize created meta-data
        theIoPackage.initializePackageContents();

        // Mark meta-data to indicate it can't be changed
        theIoPackage.freeze();

        // Update the registry and return the package
        EPackage.Registry.INSTANCE.put(IoPackage.eNS_URI, theIoPackage);
        return theIoPackage;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getAutomationSystem() {
        return automationSystemEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getAutomationSystem_Name() {
        return (EAttribute) automationSystemEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getAutomationSystem_Components() {
        return (EReference) automationSystemEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getAutomationSystem_Connections() {
        return (EReference) automationSystemEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getComponent() {
        return componentEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getComponent_Id() {
        return (EAttribute) componentEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getComponent_Name() {
        return (EAttribute) componentEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getComponent_OutgoingConnections() {
        return (EReference) componentEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getComponent_IncomingConnections() {
        return (EReference) componentEClass.getEStructuralFeatures().get(3);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getConnection() {
        return connectionEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getConnection_Name() {
        return (EAttribute) connectionEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getConnection_Source() {
        return (EReference) connectionEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getConnection_Target() {
        return (EReference) connectionEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getSensor() {
        return sensorEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getSensor_SensorType() {
        return (EAttribute) sensorEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getSensor_Unit() {
        return (EAttribute) sensorEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getSensor_Monitors() {
        return (EReference) sensorEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getActuator() {
        return actuatorEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getActuator_ActuatorType() {
        return (EAttribute) actuatorEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getActuator_Controls() {
        return (EReference) actuatorEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getFireDamper() {
        return fireDamperEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireDamper_Status() {
        return (EAttribute) fireDamperEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireDamper_DamperType() {
        return (EAttribute) fireDamperEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EEnum getFireDamperStatus() {
        return fireDamperStatusEEnum;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EEnum getFireDamperType() {
        return fireDamperTypeEEnum;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EEnum getSensorType() {
        return sensorTypeEEnum;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EEnum getActuatorType() {
        return actuatorTypeEEnum;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public IoFactory getIoFactory() {
        return (IoFactory) getEFactoryInstance();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private boolean isCreated = false;

    /**
     * Creates the meta-model objects for the package.  This method is
     * guarded to have no affect on any invocation but its first.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public void createPackageContents() {
        if (isCreated) return;
        isCreated = true;

        // Create classes and their features
        automationSystemEClass = createEClass(AUTOMATION_SYSTEM);
        createEAttribute(automationSystemEClass, AUTOMATION_SYSTEM__NAME);
        createEReference(automationSystemEClass, AUTOMATION_SYSTEM__COMPONENTS);
        createEReference(automationSystemEClass, AUTOMATION_SYSTEM__CONNECTIONS);

        componentEClass = createEClass(COMPONENT);
        createEAttribute(componentEClass, COMPONENT__ID);
        createEAttribute(componentEClass, COMPONENT__NAME);
        createEReference(componentEClass, COMPONENT__OUTGOING_CONNECTIONS);
        createEReference(componentEClass, COMPONENT__INCOMING_CONNECTIONS);

        connectionEClass = createEClass(CONNECTION);
        createEAttribute(connectionEClass, CONNECTION__NAME);
        createEReference(connectionEClass, CONNECTION__SOURCE);
        createEReference(connectionEClass, CONNECTION__TARGET);

        sensorEClass = createEClass(SENSOR);
        createEAttribute(sensorEClass, SENSOR__SENSOR_TYPE);
        createEAttribute(sensorEClass, SENSOR__UNIT);
        createEReference(sensorEClass, SENSOR__MONITORS);

        actuatorEClass = createEClass(ACTUATOR);
        createEAttribute(actuatorEClass, ACTUATOR__ACTUATOR_TYPE);
        createEReference(actuatorEClass, ACTUATOR__CONTROLS);

        fireDamperEClass = createEClass(FIRE_DAMPER);
        createEAttribute(fireDamperEClass, FIRE_DAMPER__STATUS);
        createEAttribute(fireDamperEClass, FIRE_DAMPER__DAMPER_TYPE);

        // Create enums
        fireDamperStatusEEnum = createEEnum(FIRE_DAMPER_STATUS);
        fireDamperTypeEEnum = createEEnum(FIRE_DAMPER_TYPE);
        sensorTypeEEnum = createEEnum(SENSOR_TYPE);
        actuatorTypeEEnum = createEEnum(ACTUATOR_TYPE);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private boolean isInitialized = false;

    /**
     * Complete the initialization of the package and its meta-model.  This
     * method is guarded to have no affect on any invocation but its first.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public void initializePackageContents() {
        if (isInitialized) return;
        isInitialized = true;

        // Initialize package
        setName(eNAME);
        setNsPrefix(eNS_PREFIX);
        setNsURI(eNS_URI);

        // Create type parameters

        // Set bounds for type parameters

        // Add supertypes to classes
        sensorEClass.getESuperTypes().add(this.getComponent());
        actuatorEClass.getESuperTypes().add(this.getComponent());
        fireDamperEClass.getESuperTypes().add(this.getComponent());

        // Initialize classes, features, and operations; add parameters
        initEClass(
                automationSystemEClass,
                AutomationSystem.class,
                "AutomationSystem",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getAutomationSystem_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                1,
                1,
                AutomationSystem.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getAutomationSystem_Components(),
                this.getComponent(),
                null,
                "components",
                null,
                0,
                -1,
                AutomationSystem.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                IS_COMPOSITE,
                !IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getAutomationSystem_Connections(),
                this.getConnection(),
                null,
                "connections",
                null,
                0,
                -1,
                AutomationSystem.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                IS_COMPOSITE,
                !IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                componentEClass, Component.class, "Component", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getComponent_Id(),
                ecorePackage.getEString(),
                "id",
                null,
                1,
                1,
                Component.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getComponent_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                0,
                1,
                Component.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getComponent_OutgoingConnections(),
                this.getConnection(),
                this.getConnection_Source(),
                "outgoingConnections",
                null,
                0,
                -1,
                Component.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getComponent_IncomingConnections(),
                this.getConnection(),
                this.getConnection_Target(),
                "incomingConnections",
                null,
                0,
                -1,
                Component.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                connectionEClass,
                Connection.class,
                "Connection",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getConnection_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                0,
                1,
                Connection.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getConnection_Source(),
                this.getComponent(),
                this.getComponent_OutgoingConnections(),
                "source",
                null,
                1,
                1,
                Connection.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getConnection_Target(),
                this.getComponent(),
                this.getComponent_IncomingConnections(),
                "target",
                null,
                1,
                1,
                Connection.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(sensorEClass, Sensor.class, "Sensor", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getSensor_SensorType(),
                this.getSensorType(),
                "sensorType",
                null,
                1,
                1,
                Sensor.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getSensor_Unit(),
                ecorePackage.getEString(),
                "unit",
                null,
                0,
                1,
                Sensor.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getSensor_Monitors(),
                this.getComponent(),
                null,
                "monitors",
                null,
                0,
                -1,
                Sensor.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                actuatorEClass, Actuator.class, "Actuator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getActuator_ActuatorType(),
                this.getActuatorType(),
                "actuatorType",
                null,
                1,
                1,
                Actuator.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getActuator_Controls(),
                this.getComponent(),
                null,
                "controls",
                null,
                0,
                -1,
                Actuator.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                fireDamperEClass,
                FireDamper.class,
                "FireDamper",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getFireDamper_Status(),
                this.getFireDamperStatus(),
                "status",
                null,
                0,
                1,
                FireDamper.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getFireDamper_DamperType(),
                this.getFireDamperType(),
                "damperType",
                null,
                1,
                1,
                FireDamper.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        // Initialize enums and add enum literals
        initEEnum(fireDamperStatusEEnum, FireDamperStatus.class, "FireDamperStatus");
        addEEnumLiteral(fireDamperStatusEEnum, FireDamperStatus.OPEN);
        addEEnumLiteral(fireDamperStatusEEnum, FireDamperStatus.CLOSED);
        addEEnumLiteral(fireDamperStatusEEnum, FireDamperStatus.FAULT);

        initEEnum(fireDamperTypeEEnum, FireDamperType.class, "FireDamperType");
        addEEnumLiteral(fireDamperTypeEEnum, FireDamperType.MOTOR);
        addEEnumLiteral(fireDamperTypeEEnum, FireDamperType.FUSIBLE);

        initEEnum(sensorTypeEEnum, SensorType.class, "SensorType");
        addEEnumLiteral(sensorTypeEEnum, SensorType.TEMPERATURE);
        addEEnumLiteral(sensorTypeEEnum, SensorType.SMOKE);
        addEEnumLiteral(sensorTypeEEnum, SensorType.PRESSURE);
        addEEnumLiteral(sensorTypeEEnum, SensorType.HUMIDITY);

        initEEnum(actuatorTypeEEnum, ActuatorType.class, "ActuatorType");
        addEEnumLiteral(actuatorTypeEEnum, ActuatorType.ELECTRIC);
        addEEnumLiteral(actuatorTypeEEnum, ActuatorType.PNEUMATIC);
        addEEnumLiteral(actuatorTypeEEnum, ActuatorType.HYDRAULIC);

        // Create resource
        createResource(eNS_URI);
    }
} // IoPackageImpl
