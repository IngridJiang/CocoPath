/**
 */
package tools.vitruv.methodologisttemplate.model.hvac.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.impl.EFactoryImpl;
import org.eclipse.emf.ecore.plugin.EcorePlugin;
import tools.vitruv.methodologisttemplate.model.hvac.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class HvacFactoryImpl extends EFactoryImpl implements HvacFactory {
    /**
     * Creates the default factory implementation.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public static HvacFactory init() {
        try {
            HvacFactory theHvacFactory = (HvacFactory) EPackage.Registry.INSTANCE.getEFactory(HvacPackage.eNS_URI);
            if (theHvacFactory != null) {
                return theHvacFactory;
            }
        } catch (Exception exception) {
            EcorePlugin.INSTANCE.log(exception);
        }
        return new HvacFactoryImpl();
    }

    /**
     * Creates an instance of the factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public HvacFactoryImpl() {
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
            case HvacPackage.POSITION:
                return createPosition();
            case HvacPackage.SIZE:
                return createSize();
            case HvacPackage.AIR_SYSTEM:
                return createAirSystem();
            case HvacPackage.ROOM:
                return createRoom();
            case HvacPackage.DUCT:
                return createDuct();
            case HvacPackage.FIRE_DAMPER:
                return createFireDamper();
            case HvacPackage.FAN:
                return createFan();
            case HvacPackage.SENSOR:
                return createSensor();
            case HvacPackage.ACTUATOR:
                return createActuator();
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
    public Position createPosition() {
        PositionImpl position = new PositionImpl();
        return position;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Size createSize() {
        SizeImpl size = new SizeImpl();
        return size;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public AirSystem createAirSystem() {
        AirSystemImpl airSystem = new AirSystemImpl();
        return airSystem;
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
    public Duct createDuct() {
        DuctImpl duct = new DuctImpl();
        return duct;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public FireDamper createFireDamper() {
        FireDamperImpl fireDamper = new FireDamperImpl();
        return fireDamper;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Fan createFan() {
        FanImpl fan = new FanImpl();
        return fan;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Sensor createSensor() {
        SensorImpl sensor = new SensorImpl();
        return sensor;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Actuator createActuator() {
        ActuatorImpl actuator = new ActuatorImpl();
        return actuator;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public HvacPackage getHvacPackage() {
        return (HvacPackage) getEPackage();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @deprecated
     * @generated
     */
    @Deprecated
    public static HvacPackage getPackage() {
        return HvacPackage.eINSTANCE;
    }
} // HvacFactoryImpl
