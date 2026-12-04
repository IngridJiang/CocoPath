/**
 */
package tools.vitruv.methodologisttemplate.model.building.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.impl.EFactoryImpl;
import org.eclipse.emf.ecore.plugin.EcorePlugin;
import tools.vitruv.methodologisttemplate.model.building.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class BuildingFactoryImpl extends EFactoryImpl implements BuildingFactory {
    /**
     * Creates the default factory implementation.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public static BuildingFactory init() {
        try {
            BuildingFactory theBuildingFactory =
                    (BuildingFactory) EPackage.Registry.INSTANCE.getEFactory(BuildingPackage.eNS_URI);
            if (theBuildingFactory != null) {
                return theBuildingFactory;
            }
        } catch (Exception exception) {
            EcorePlugin.INSTANCE.log(exception);
        }
        return new BuildingFactoryImpl();
    }

    /**
     * Creates an instance of the factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public BuildingFactoryImpl() {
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
            case BuildingPackage.BUILDING:
                return createBuilding();
            case BuildingPackage.FIRE_COMPARTMENT:
                return createFireCompartment();
            case BuildingPackage.FIRE_WALL:
                return createFireWall();
            case BuildingPackage.WALL_PENETRATION:
                return createWallPenetration();
            case BuildingPackage.COMPLIANCE_ISSUE:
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
    public Building createBuilding() {
        BuildingImpl building = new BuildingImpl();
        return building;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public FireCompartment createFireCompartment() {
        FireCompartmentImpl fireCompartment = new FireCompartmentImpl();
        return fireCompartment;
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
    public WallPenetration createWallPenetration() {
        WallPenetrationImpl wallPenetration = new WallPenetrationImpl();
        return wallPenetration;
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
    @Override
    public BuildingPackage getBuildingPackage() {
        return (BuildingPackage) getEPackage();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @deprecated
     * @generated
     */
    @Deprecated
    public static BuildingPackage getPackage() {
        return BuildingPackage.eINSTANCE;
    }
} // BuildingFactoryImpl
