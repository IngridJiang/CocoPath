/**
 */
package tools.vitruv.methodologisttemplate.model.ducts.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.impl.EPackageImpl;
import tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue;
import tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement;
import tools.vitruv.methodologisttemplate.model.ducts.DuctKind;
import tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork;
import tools.vitruv.methodologisttemplate.model.ducts.DuctSegment;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsFactory;
import tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage;
import tools.vitruv.methodologisttemplate.model.ducts.FireWall;
import tools.vitruv.methodologisttemplate.model.ducts.Room;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class DuctsPackageImpl extends EPackageImpl implements DuctsPackage {
    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass ductNetworkEClass = null;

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
    private EClass fireWallEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass ductSegmentEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass damperPlacementEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EClass complianceIssueEClass = null;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    private EEnum ductKindEEnum = null;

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
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#eNS_URI
     * @see #init()
     * @generated
     */
    private DuctsPackageImpl() {
        super(eNS_URI, DuctsFactory.eINSTANCE);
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
     * <p>This method is used to initialize {@link DuctsPackage#eINSTANCE} when that field is accessed.
     * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #eNS_URI
     * @see #createPackageContents()
     * @see #initializePackageContents()
     * @generated
     */
    public static DuctsPackage init() {
        if (isInited) return (DuctsPackage) EPackage.Registry.INSTANCE.getEPackage(DuctsPackage.eNS_URI);

        // Obtain or create and register package
        Object registeredDuctsPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
        DuctsPackageImpl theDuctsPackage = registeredDuctsPackage instanceof DuctsPackageImpl
                ? (DuctsPackageImpl) registeredDuctsPackage
                : new DuctsPackageImpl();

        isInited = true;

        // Create package meta-data objects
        theDuctsPackage.createPackageContents();

        // Initialize created meta-data
        theDuctsPackage.initializePackageContents();

        // Mark meta-data to indicate it can't be changed
        theDuctsPackage.freeze();

        // Update the registry and return the package
        EPackage.Registry.INSTANCE.put(DuctsPackage.eNS_URI, theDuctsPackage);
        return theDuctsPackage;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getDuctNetwork() {
        return ductNetworkEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDuctNetwork_Name() {
        return (EAttribute) ductNetworkEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuctNetwork_Rooms() {
        return (EReference) ductNetworkEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuctNetwork_FireWalls() {
        return (EReference) ductNetworkEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuctNetwork_Segments() {
        return (EReference) ductNetworkEClass.getEStructuralFeatures().get(3);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuctNetwork_Issues() {
        return (EReference) ductNetworkEClass.getEStructuralFeatures().get(4);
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
    public EAttribute getRoom_StartX() {
        return (EAttribute) roomEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getRoom_EndX() {
        return (EAttribute) roomEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getFireWall() {
        return fireWallEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireWall_Id() {
        return (EAttribute) fireWallEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireWall_PositionX() {
        return (EAttribute) fireWallEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getFireWall_Thickness() {
        return (EAttribute) fireWallEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getDuctSegment() {
        return ductSegmentEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDuctSegment_Id() {
        return (EAttribute) ductSegmentEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDuctSegment_Kind() {
        return (EAttribute) ductSegmentEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDuctSegment_StartX() {
        return (EAttribute) ductSegmentEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDuctSegment_EndX() {
        return (EAttribute) ductSegmentEClass.getEStructuralFeatures().get(3);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuctSegment_ConnectedTo() {
        return (EReference) ductSegmentEClass.getEStructuralFeatures().get(4);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDuctSegment_Dampers() {
        return (EReference) ductSegmentEClass.getEStructuralFeatures().get(5);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getDamperPlacement() {
        return damperPlacementEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDamperPlacement_HvacElementId() {
        return (EAttribute) damperPlacementEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getDamperPlacement_X() {
        return (EAttribute) damperPlacementEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EReference getDamperPlacement_Wall() {
        return (EReference) damperPlacementEClass.getEStructuralFeatures().get(2);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EClass getComplianceIssue() {
        return complianceIssueEClass;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getComplianceIssue_ElementId() {
        return (EAttribute) complianceIssueEClass.getEStructuralFeatures().get(0);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EAttribute getComplianceIssue_Message() {
        return (EAttribute) complianceIssueEClass.getEStructuralFeatures().get(1);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EEnum getDuctKind() {
        return ductKindEEnum;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public DuctsFactory getDuctsFactory() {
        return (DuctsFactory) getEFactoryInstance();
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
        ductNetworkEClass = createEClass(DUCT_NETWORK);
        createEAttribute(ductNetworkEClass, DUCT_NETWORK__NAME);
        createEReference(ductNetworkEClass, DUCT_NETWORK__ROOMS);
        createEReference(ductNetworkEClass, DUCT_NETWORK__FIRE_WALLS);
        createEReference(ductNetworkEClass, DUCT_NETWORK__SEGMENTS);
        createEReference(ductNetworkEClass, DUCT_NETWORK__ISSUES);

        roomEClass = createEClass(ROOM);
        createEAttribute(roomEClass, ROOM__NAME);
        createEAttribute(roomEClass, ROOM__START_X);
        createEAttribute(roomEClass, ROOM__END_X);

        fireWallEClass = createEClass(FIRE_WALL);
        createEAttribute(fireWallEClass, FIRE_WALL__ID);
        createEAttribute(fireWallEClass, FIRE_WALL__POSITION_X);
        createEAttribute(fireWallEClass, FIRE_WALL__THICKNESS);

        ductSegmentEClass = createEClass(DUCT_SEGMENT);
        createEAttribute(ductSegmentEClass, DUCT_SEGMENT__ID);
        createEAttribute(ductSegmentEClass, DUCT_SEGMENT__KIND);
        createEAttribute(ductSegmentEClass, DUCT_SEGMENT__START_X);
        createEAttribute(ductSegmentEClass, DUCT_SEGMENT__END_X);
        createEReference(ductSegmentEClass, DUCT_SEGMENT__CONNECTED_TO);
        createEReference(ductSegmentEClass, DUCT_SEGMENT__DAMPERS);

        damperPlacementEClass = createEClass(DAMPER_PLACEMENT);
        createEAttribute(damperPlacementEClass, DAMPER_PLACEMENT__HVAC_ELEMENT_ID);
        createEAttribute(damperPlacementEClass, DAMPER_PLACEMENT__X);
        createEReference(damperPlacementEClass, DAMPER_PLACEMENT__WALL);

        complianceIssueEClass = createEClass(COMPLIANCE_ISSUE);
        createEAttribute(complianceIssueEClass, COMPLIANCE_ISSUE__ELEMENT_ID);
        createEAttribute(complianceIssueEClass, COMPLIANCE_ISSUE__MESSAGE);

        // Create enums
        ductKindEEnum = createEEnum(DUCT_KIND);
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

        // Initialize classes, features, and operations; add parameters
        initEClass(
                ductNetworkEClass,
                DuctNetwork.class,
                "DuctNetwork",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getDuctNetwork_Name(),
                ecorePackage.getEString(),
                "name",
                null,
                1,
                1,
                DuctNetwork.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getDuctNetwork_Rooms(),
                this.getRoom(),
                null,
                "rooms",
                null,
                0,
                -1,
                DuctNetwork.class,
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
                getDuctNetwork_FireWalls(),
                this.getFireWall(),
                null,
                "fireWalls",
                null,
                0,
                -1,
                DuctNetwork.class,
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
                getDuctNetwork_Segments(),
                this.getDuctSegment(),
                null,
                "segments",
                null,
                0,
                -1,
                DuctNetwork.class,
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
                getDuctNetwork_Issues(),
                this.getComplianceIssue(),
                null,
                "issues",
                null,
                0,
                -1,
                DuctNetwork.class,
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
        initEAttribute(
                getRoom_StartX(),
                ecorePackage.getEInt(),
                "startX",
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
        initEAttribute(
                getRoom_EndX(),
                ecorePackage.getEInt(),
                "endX",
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

        initEClass(
                fireWallEClass, FireWall.class, "FireWall", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getFireWall_Id(),
                ecorePackage.getEString(),
                "id",
                null,
                1,
                1,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getFireWall_PositionX(),
                ecorePackage.getEInt(),
                "positionX",
                null,
                1,
                1,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getFireWall_Thickness(),
                ecorePackage.getEInt(),
                "thickness",
                null,
                1,
                1,
                FireWall.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        initEClass(
                ductSegmentEClass,
                DuctSegment.class,
                "DuctSegment",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getDuctSegment_Id(),
                ecorePackage.getEString(),
                "id",
                null,
                1,
                1,
                DuctSegment.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getDuctSegment_Kind(),
                this.getDuctKind(),
                "kind",
                null,
                1,
                1,
                DuctSegment.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getDuctSegment_StartX(),
                ecorePackage.getEInt(),
                "startX",
                null,
                1,
                1,
                DuctSegment.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getDuctSegment_EndX(),
                ecorePackage.getEInt(),
                "endX",
                null,
                1,
                1,
                DuctSegment.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getDuctSegment_ConnectedTo(),
                this.getDuctSegment(),
                null,
                "connectedTo",
                null,
                0,
                -1,
                DuctSegment.class,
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
                getDuctSegment_Dampers(),
                this.getDamperPlacement(),
                null,
                "dampers",
                null,
                0,
                -1,
                DuctSegment.class,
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
                damperPlacementEClass,
                DamperPlacement.class,
                "DamperPlacement",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getDamperPlacement_HvacElementId(),
                ecorePackage.getEString(),
                "hvacElementId",
                null,
                0,
                1,
                DamperPlacement.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getDamperPlacement_X(),
                ecorePackage.getEInt(),
                "x",
                null,
                0,
                1,
                DamperPlacement.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEReference(
                getDamperPlacement_Wall(),
                this.getFireWall(),
                null,
                "wall",
                null,
                1,
                1,
                DamperPlacement.class,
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
                complianceIssueEClass,
                ComplianceIssue.class,
                "ComplianceIssue",
                !IS_ABSTRACT,
                !IS_INTERFACE,
                IS_GENERATED_INSTANCE_CLASS);
        initEAttribute(
                getComplianceIssue_ElementId(),
                ecorePackage.getEString(),
                "elementId",
                null,
                0,
                1,
                ComplianceIssue.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);
        initEAttribute(
                getComplianceIssue_Message(),
                ecorePackage.getEString(),
                "message",
                null,
                0,
                1,
                ComplianceIssue.class,
                !IS_TRANSIENT,
                !IS_VOLATILE,
                IS_CHANGEABLE,
                !IS_UNSETTABLE,
                !IS_ID,
                IS_UNIQUE,
                !IS_DERIVED,
                IS_ORDERED);

        // Initialize enums and add enum literals
        initEEnum(ductKindEEnum, DuctKind.class, "DuctKind");
        addEEnumLiteral(ductKindEEnum, DuctKind.SUPPLY_AIR);
        addEEnumLiteral(ductKindEEnum, DuctKind.EXHAUST_AIR);
        addEEnumLiteral(ductKindEEnum, DuctKind.SMOKE_EXTRACTION);

        // Create resource
        createResource(eNS_URI);
    }
} // DuctsPackageImpl
