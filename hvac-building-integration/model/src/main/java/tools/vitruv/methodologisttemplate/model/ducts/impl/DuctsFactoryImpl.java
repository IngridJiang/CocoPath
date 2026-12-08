/**
 */
package tools.vitruv.methodologisttemplate.model.ducts.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.impl.EFactoryImpl;
import org.eclipse.emf.ecore.plugin.EcorePlugin;
import tools.vitruv.methodologisttemplate.model.ducts.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class DuctsFactoryImpl extends EFactoryImpl implements DuctsFactory {
    /**
     * Creates the default factory implementation.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public static DuctsFactory init() {
        try {
            DuctsFactory theDuctsFactory = (DuctsFactory) EPackage.Registry.INSTANCE.getEFactory(DuctsPackage.eNS_URI);
            if (theDuctsFactory != null) {
                return theDuctsFactory;
            }
        } catch (Exception exception) {
            EcorePlugin.INSTANCE.log(exception);
        }
        return new DuctsFactoryImpl();
    }

    /**
     * Creates an instance of the factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public DuctsFactoryImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EObject create(EClass eClass) {
        switch (eClass.getClassifierID()) {
            case DuctsPackage.DUCT_NETWORK:
                return createDuctNetwork();
            case DuctsPackage.ROOM:
                return createRoom();
            case DuctsPackage.FIRE_WALL:
                return createFireWall();
            case DuctsPackage.DUCT_SEGMENT:
                return createDuctSegment();
            case DuctsPackage.DAMPER_PLACEMENT:
                return createDamperPlacement();
            case DuctsPackage.COMPLIANCE_ISSUE:
                return createComplianceIssue();
            default:
                throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
        }
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object createFromString(EDataType eDataType, String initialValue) {
        switch (eDataType.getClassifierID()) {
            case DuctsPackage.DUCT_KIND:
                return createDuctKindFromString(eDataType, initialValue);
            default:
                throw new IllegalArgumentException(
                        "The datatype '" + eDataType.getName() + "' is not a valid classifier");
        }
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String convertToString(EDataType eDataType, Object instanceValue) {
        switch (eDataType.getClassifierID()) {
            case DuctsPackage.DUCT_KIND:
                return convertDuctKindToString(eDataType, instanceValue);
            default:
                throw new IllegalArgumentException(
                        "The datatype '" + eDataType.getName() + "' is not a valid classifier");
        }
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public DuctNetwork createDuctNetwork() {
        DuctNetworkImpl ductNetwork = new DuctNetworkImpl();
        return ductNetwork;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Room createRoom() {
        RoomImpl room = new RoomImpl();
        return room;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public FireWall createFireWall() {
        FireWallImpl fireWall = new FireWallImpl();
        return fireWall;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public DuctSegment createDuctSegment() {
        DuctSegmentImpl ductSegment = new DuctSegmentImpl();
        return ductSegment;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public DamperPlacement createDamperPlacement() {
        DamperPlacementImpl damperPlacement = new DamperPlacementImpl();
        return damperPlacement;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public ComplianceIssue createComplianceIssue() {
        ComplianceIssueImpl complianceIssue = new ComplianceIssueImpl();
        return complianceIssue;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public DuctKind createDuctKindFromString(EDataType eDataType, String initialValue) {
        DuctKind result = DuctKind.get(initialValue);
        if (result == null)
            throw new IllegalArgumentException(
                    "The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
        return result;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public String convertDuctKindToString(EDataType eDataType, Object instanceValue) {
        return instanceValue == null ? null : instanceValue.toString();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public DuctsPackage getDuctsPackage() {
        return (DuctsPackage) getEPackage();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @deprecated
     * @generated
     */
    @Deprecated
    public static DuctsPackage getPackage() {
        return DuctsPackage.eINSTANCE;
    }
} // DuctsFactoryImpl
