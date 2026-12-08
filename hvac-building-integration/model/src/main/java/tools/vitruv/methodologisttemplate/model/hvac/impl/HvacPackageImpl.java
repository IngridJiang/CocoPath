/**
 */
package tools.vitruv.methodologisttemplate.model.hvac.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.impl.EPackageImpl;
import tools.vitruv.methodologisttemplate.model.hvac.Actuator;
import tools.vitruv.methodologisttemplate.model.hvac.AirSystem;
import tools.vitruv.methodologisttemplate.model.hvac.Duct;
import tools.vitruv.methodologisttemplate.model.hvac.Fan;
import tools.vitruv.methodologisttemplate.model.hvac.FireDamper;
import tools.vitruv.methodologisttemplate.model.hvac.HVACComponent;
import tools.vitruv.methodologisttemplate.model.hvac.HvacFactory;
import tools.vitruv.methodologisttemplate.model.hvac.HvacPackage;
import tools.vitruv.methodologisttemplate.model.hvac.Position;
import tools.vitruv.methodologisttemplate.model.hvac.Room;
import tools.vitruv.methodologisttemplate.model.hvac.Sensor;
import tools.vitruv.methodologisttemplate.model.hvac.Size;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class HvacPackageImpl extends EPackageImpl implements HvacPackage {
    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass positionEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass sizeEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass airSystemEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass roomEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass ductEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass hvacComponentEClass = null;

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
    private EClass fanEClass = null;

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
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#eNS_URI
     * @see #init()
     * @generated
     */
    private HvacPackageImpl() {
        super(eNS_URI, HvacFactory.eINSTANCE);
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
     * <p>This method is used to initialize {@link HvacPackage#eINSTANCE} when that field is accessed.
     * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #eNS_URI
     * @see #createPackageContents()
     * @see #initializePackageContents()
     * @generated
     */
    public static HvacPackage init() {
        if (isInited) return (HvacPackage) EPackage.Registry.INSTANCE.getEPackage(HvacPackage.eNS_URI);

        // Obtain or create and register package
        Object registeredHvacPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
        HvacPackageImpl theHvacPackage = registeredHvacPackage instanceof HvacPackageImpl
                ? (HvacPackageImpl) registeredHvacPackage
                : new HvacPackageImpl();

        isInited = true;

        // Create package meta-data objects
        theHvacPackage.createPackageContents();

        // Initialize created meta-data
        theHvacPackage.initializePackageContents();

        // Mark meta-data to indicate it can't be changed
        theHvacPackage.freeze();

        // Update the registry and return the package
        EPackage.Registry.INSTANCE.put(HvacPackage.eNS_URI, theHvacPackage);
        return theHvacPackage;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getPosition() {
        return positionEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getPosition_X() {
        return (EAttribute) positionEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getPosition_Y() {
        return (EAttribute) positionEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getPosition_Z() {
        return (EAttribute) positionEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getSize() {
        return sizeEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getSize_Width() {
        return (EAttribute) sizeEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getSize_Height() {
        return (EAttribute) sizeEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getSize_Length() {
        return (EAttribute) sizeEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getAirSystem() {
        return airSystemEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getAirSystem_Name() {
        return (EAttribute) airSystemEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getAirSystem_Rooms() {
        return (EReference) airSystemEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getAirSystem_Ducts() {
        return (EReference) airSystemEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getAirSystem_Components() {
        return (EReference) airSystemEClass.getEStructuralFeatures().get(3);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getRoom() {
        return roomEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getRoom_Name() {
        return (EAttribute) roomEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getRoom_Size() {
        return (EReference) roomEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getRoom_Ducts() {
        return (EReference) roomEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getDuct() {
        return ductEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDuct_Id() {
        return (EAttribute) ductEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDuct_Name() {
        return (EAttribute) ductEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuct_Position() {
        return (EReference) ductEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuct_Size() {
        return (EReference) ductEClass.getEStructuralFeatures().get(3);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuct_LocatedIn() {
        return (EReference) ductEClass.getEStructuralFeatures().get(4);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuct_FireDampers() {
        return (EReference) ductEClass.getEStructuralFeatures().get(5);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getHVACComponent() {
        return hvacComponentEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getHVACComponent_Id() {
        return (EAttribute) hvacComponentEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getHVACComponent_Name() {
        return (EAttribute) hvacComponentEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getHVACComponent_Position() {
        return (EReference) hvacComponentEClass.getEStructuralFeatures().get(2);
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
    public EReference getFireDamper_InstalledIn() {
        return (EReference) fireDamperEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getFan() {
        return fanEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFan_FlowRate() {
        return (EAttribute) fanEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFan_Power() {
        return (EAttribute) fanEClass.getEStructuralFeatures().get(1);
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
    public HvacFactory getHvacFactory() {
        return (HvacFactory) getEFactoryInstance();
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
        positionEClass = createEClass(POSITION);
        createEAttribute(positionEClass, POSITION__X);
        createEAttribute(positionEClass, POSITION__Y);
        createEAttribute(positionEClass, POSITION__Z);

        sizeEClass = createEClass(SIZE);
        createEAttribute(sizeEClass, SIZE__WIDTH);
        createEAttribute(sizeEClass, SIZE__HEIGHT);
        createEAttribute(sizeEClass, SIZE__LENGTH);

        airSystemEClass = createEClass(AIR_SYSTEM);
        createEAttribute(airSystemEClass, AIR_SYSTEM__NAME);
        createEReference(airSystemEClass, AIR_SYSTEM__ROOMS);
        createEReference(airSystemEClass, AIR_SYSTEM__DUCTS);
        createEReference(airSystemEClass, AIR_SYSTEM__COMPONENTS);

        roomEClass = createEClass(ROOM);
        createEAttribute(roomEClass, ROOM__NAME);
        createEReference(roomEClass, ROOM__SIZE);
        createEReference(roomEClass, ROOM__DUCTS);

        ductEClass = createEClass(DUCT);
        createEAttribute(ductEClass, DUCT__ID);
        createEAttribute(ductEClass, DUCT__NAME);
        createEReference(ductEClass, DUCT__POSITION);
        createEReference(ductEClass, DUCT__SIZE);
        createEReference(ductEClass, DUCT__LOCATED_IN);
        createEReference(ductEClass, DUCT__FIRE_DAMPERS);

        hvacComponentEClass = createEClass(HVAC_COMPONENT);
        createEAttribute(hvacComponentEClass, HVAC_COMPONENT__ID);
        createEAttribute(hvacComponentEClass, HVAC_COMPONENT__NAME);
        createEReference(hvacComponentEClass, HVAC_COMPONENT__POSITION);

        fireDamperEClass = createEClass(FIRE_DAMPER);
        createEReference(fireDamperEClass, FIRE_DAMPER__INSTALLED_IN);

        fanEClass = createEClass(FAN);
        createEAttribute(fanEClass, FAN__FLOW_RATE);
        createEAttribute(fanEClass, FAN__POWER);

        sensorEClass = createEClass(SENSOR);
        createEAttribute(sensorEClass, SENSOR__SENSOR_TYPE);
        createEAttribute(sensorEClass, SENSOR__UNIT);

        actuatorEClass = createEClass(ACTUATOR);
        createEAttribute(actuatorEClass, ACTUATOR__ACTUATOR_TYPE);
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
        fireDamperEClass.getESuperTypes().add(this.getHVACComponent());
        fanEClass.getESuperTypes().add(this.getHVACComponent());
        sensorEClass.getESuperTypes().add(this.getHVACComponent());
        actuatorEClass.getESuperTypes().add(this.getHVACComponent());

        // Initialize classes, features, and operations; add parameters
        initEClass(
                positionEClass, Position.class, "Position", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getPosition_X(),
                ecorePackage.getEInt(),
                "x",
                null,
                1,
                1,
                Position.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getPosition_Y(),
                ecorePackage.getEInt(),
                "y",
                null,
                1,
                1,
                Position.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getPosition_Z(),
                ecorePackage.getEInt(),
                "z",
                null,
                1,
                1,
                Position.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(sizeEClass, Size.class, "Size", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getSize_Width(),
                ecorePackage.getEInt(),
                "width",
                null,
                1,
                1,
                Size.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getSize_Height(),
                ecorePackage.getEInt(),
                "height",
                null,
                1,
                1,
                Size.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getSize_Length(),
                ecorePackage.getEInt(),
                "length",
                null,
                0,
                1,
                Size.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                airSystemEClass,
                AirSystem.class,
                "AirSystem",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getAirSystem_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                1,
                1,
                AirSystem.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getAirSystem_Rooms(),
                this.getRoom(),
                null,
                "rooms",
                null,
                0,
                -1,
                AirSystem.class,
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
                getAirSystem_Ducts(),
                this.getDuct(),
                null,
                "ducts",
                null,
                0,
                -1,
                AirSystem.class,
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
                getAirSystem_Components(),
                this.getHVACComponent(),
                null,
                "components",
                null,
                0,
                -1,
                AirSystem.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                IS_COMPOSITE,
                !IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(roomEClass, Room.class, "Room", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getRoom_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                1,
                1,
                Room.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getRoom_Size(),
                this.getSize(),
                null,
                "size",
                null,
                1,
                1,
                Room.class,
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
                getRoom_Ducts(),
                this.getDuct(),
                this.getDuct_LocatedIn(),
                "ducts",
                null,
                0,
                -1,
                Room.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(ductEClass, Duct.class, "Duct", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getDuct_Id(),
                ecorePackage.getEString(),
                "id",
                null,
                1,
                1,
                Duct.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getDuct_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                0,
                1,
                Duct.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getDuct_Position(),
                this.getPosition(),
                null,
                "position",
                null,
                1,
                1,
                Duct.class,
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
                getDuct_Size(),
                this.getSize(),
                null,
                "size",
                null,
                1,
                1,
                Duct.class,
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
                getDuct_LocatedIn(),
                this.getRoom(),
                this.getRoom_Ducts(),
                "locatedIn",
                null,
                1,
                1,
                Duct.class,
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
                getDuct_FireDampers(),
                this.getFireDamper(),
                this.getFireDamper_InstalledIn(),
                "fireDampers",
                null,
                0,
                -1,
                Duct.class,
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
                hvacComponentEClass,
                HVACComponent.class,
                "HVACComponent",
                IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getHVACComponent_Id(),
                ecorePackage.getEString(),
                "id",
                null,
                1,
                1,
                HVACComponent.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getHVACComponent_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                0,
                1,
                HVACComponent.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getHVACComponent_Position(),
                this.getPosition(),
                null,
                "position",
                null,
                1,
                1,
                HVACComponent.class,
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
                fireDamperEClass,
                FireDamper.class,
                "FireDamper",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEReference(
                getFireDamper_InstalledIn(),
                this.getDuct(),
                this.getDuct_FireDampers(),
                "installedIn",
                null,
                1,
                1,
                FireDamper.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_COMPOSITE,
                IS_RESOLVE_PROXIES,
                !IS_UNSETTABLE,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(fanEClass, Fan.class, "Fan", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getFan_FlowRate(),
                ecorePackage.getEInt(),
                "flowRate",
                null,
                0,
                1,
                Fan.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getFan_Power(),
                ecorePackage.getEInt(),
                "power",
                null,
                0,
                1,
                Fan.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(sensorEClass, Sensor.class, "Sensor", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getSensor_SensorType(),
                ecorePackage.getEString(),
                "sensorType",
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

        initEClass(
                actuatorEClass, Actuator.class, "Actuator", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getActuator_ActuatorType(),
                ecorePackage.getEString(),
                "actuatorType",
                null,
                0,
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

        // Create resource
        createResource(eNS_URI);
    }
} // HvacPackageImpl
