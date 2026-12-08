/**
 */
package tools.vitruv.methodologisttemplate.model.ducts.util;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;
import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;
import org.eclipse.emf.ecore.EObject;
import tools.vitruv.methodologisttemplate.model.ducts.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage
 * @generated
 */
public class DuctsAdapterFactory extends AdapterFactoryImpl {
    /**
     * The cached model package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected static DuctsPackage modelPackage;

    /**
     * Creates an instance of the adapter factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public DuctsAdapterFactory() {
        if (modelPackage == null) {
            modelPackage = DuctsPackage.eINSTANCE;
        }
    }

    /**
     * Returns whether this factory is applicable for the type of the object.
     * <!-- begin-user-doc -->
     * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
     * <!-- end-user-doc -->
     * @return whether this factory is applicable for the type of the object.
     * @generated
     */
    @Override
    public boolean isFactoryForType(Object object) {
        if (object == modelPackage) {
            return true;
        }
        if (object instanceof EObject) {
            return ((EObject) object).eClass().getEPackage() == modelPackage;
        }
        return false;
    }

    /**
     * The switch that delegates to the <code>createXXX</code> methods.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected DuctsSwitch<Adapter> modelSwitch = new DuctsSwitch<Adapter>() {
        @Override
        public Adapter caseDuctNetwork(DuctNetwork object) {
            return createDuctNetworkAdapter();
        }

        @Override
        public Adapter caseRoom(Room object) {
            return createRoomAdapter();
        }

        @Override
        public Adapter caseFireWall(FireWall object) {
            return createFireWallAdapter();
        }

        @Override
        public Adapter caseDuctSegment(DuctSegment object) {
            return createDuctSegmentAdapter();
        }

        @Override
        public Adapter caseDamperPlacement(DamperPlacement object) {
            return createDamperPlacementAdapter();
        }

        @Override
        public Adapter caseComplianceIssue(ComplianceIssue object) {
            return createComplianceIssueAdapter();
        }

        @Override
        public Adapter defaultCase(EObject object) {
            return createEObjectAdapter();
        }
    };

    /**
     * Creates an adapter for the <code>target</code>.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param target the object to adapt.
     * @return the adapter for the <code>target</code>.
     * @generated
     */
    @Override
    public Adapter createAdapter(Notifier target) {
        return modelSwitch.doSwitch((EObject) target);
    }

    /**
     * Creates a new adapter for an object of class '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork <em>Duct Network</em>}'.
     * <!-- begin-user-doc -->
     * This default implementation returns null so that we can easily ignore cases;
     * it's useful to ignore a case when inheritance will catch all the cases anyway.
     * <!-- end-user-doc -->
     * @return the new adapter.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork
     * @generated
     */
    public Adapter createDuctNetworkAdapter() {
        return null;
    }

    /**
     * Creates a new adapter for an object of class '{@link tools.vitruv.methodologisttemplate.model.ducts.Room <em>Room</em>}'.
     * <!-- begin-user-doc -->
     * This default implementation returns null so that we can easily ignore cases;
     * it's useful to ignore a case when inheritance will catch all the cases anyway.
     * <!-- end-user-doc -->
     * @return the new adapter.
     * @see tools.vitruv.methodologisttemplate.model.ducts.Room
     * @generated
     */
    public Adapter createRoomAdapter() {
        return null;
    }

    /**
     * Creates a new adapter for an object of class '{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall <em>Fire Wall</em>}'.
     * <!-- begin-user-doc -->
     * This default implementation returns null so that we can easily ignore cases;
     * it's useful to ignore a case when inheritance will catch all the cases anyway.
     * <!-- end-user-doc -->
     * @return the new adapter.
     * @see tools.vitruv.methodologisttemplate.model.ducts.FireWall
     * @generated
     */
    public Adapter createFireWallAdapter() {
        return null;
    }

    /**
     * Creates a new adapter for an object of class '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment <em>Duct Segment</em>}'.
     * <!-- begin-user-doc -->
     * This default implementation returns null so that we can easily ignore cases;
     * it's useful to ignore a case when inheritance will catch all the cases anyway.
     * <!-- end-user-doc -->
     * @return the new adapter.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctSegment
     * @generated
     */
    public Adapter createDuctSegmentAdapter() {
        return null;
    }

    /**
     * Creates a new adapter for an object of class '{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement <em>Damper Placement</em>}'.
     * <!-- begin-user-doc -->
     * This default implementation returns null so that we can easily ignore cases;
     * it's useful to ignore a case when inheritance will catch all the cases anyway.
     * <!-- end-user-doc -->
     * @return the new adapter.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement
     * @generated
     */
    public Adapter createDamperPlacementAdapter() {
        return null;
    }

    /**
     * Creates a new adapter for an object of class '{@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue <em>Compliance Issue</em>}'.
     * <!-- begin-user-doc -->
     * This default implementation returns null so that we can easily ignore cases;
     * it's useful to ignore a case when inheritance will catch all the cases anyway.
     * <!-- end-user-doc -->
     * @return the new adapter.
     * @see tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue
     * @generated
     */
    public Adapter createComplianceIssueAdapter() {
        return null;
    }

    /**
     * Creates a new adapter for the default case.
     * <!-- begin-user-doc -->
     * This default implementation returns null.
     * <!-- end-user-doc -->
     * @return the new adapter.
     * @generated
     */
    public Adapter createEObjectAdapter() {
        return null;
    }
} // DuctsAdapterFactory
