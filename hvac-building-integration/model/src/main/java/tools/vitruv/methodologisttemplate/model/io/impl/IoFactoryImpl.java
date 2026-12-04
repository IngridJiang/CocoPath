/**
 */
package tools.vitruv.methodologisttemplate.model.io.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.impl.EFactoryImpl;
import org.eclipse.emf.ecore.plugin.EcorePlugin;
import tools.vitruv.methodologisttemplate.model.io.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class IoFactoryImpl extends EFactoryImpl implements IoFactory {
    /**
     * Creates the default factory implementation.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public static IoFactory init() {
        try {
            IoFactory theIoFactory = (IoFactory) EPackage.Registry.INSTANCE.getEFactory(IoPackage.eNS_URI);
            if (theIoFactory != null) {
                return theIoFactory;
            }
        } catch (Exception exception) {
            EcorePlugin.INSTANCE.log(exception);
        }
        return new IoFactoryImpl();
    }

    /**
     * Creates an instance of the factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public IoFactoryImpl() {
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
            case IoPackage.AUTOMATION_SYSTEM:
                return createAutomationSystem();
            case IoPackage.CONNECTION:
                return createConnection();
            case IoPackage.SENSOR:
                return createSensor();
            case IoPackage.ACTUATOR:
                return createActuator();
            case IoPackage.FIRE_DAMPER:
                return createFireDamper();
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
            case IoPackage.FIRE_DAMPER_STATUS:
                return createFireDamperStatusFromString(eDataType, initialValue);
            case IoPackage.FIRE_DAMPER_TYPE:
                return createFireDamperTypeFromString(eDataType, initialValue);
            case IoPackage.SENSOR_TYPE:
                return createSensorTypeFromString(eDataType, initialValue);
            case IoPackage.ACTUATOR_TYPE:
                return createActuatorTypeFromString(eDataType, initialValue);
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
            case IoPackage.FIRE_DAMPER_STATUS:
                return convertFireDamperStatusToString(eDataType, instanceValue);
            case IoPackage.FIRE_DAMPER_TYPE:
                return convertFireDamperTypeToString(eDataType, instanceValue);
            case IoPackage.SENSOR_TYPE:
                return convertSensorTypeToString(eDataType, instanceValue);
            case IoPackage.ACTUATOR_TYPE:
                return convertActuatorTypeToString(eDataType, instanceValue);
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
    public AutomationSystem createAutomationSystem() {
        AutomationSystemImpl automationSystem = new AutomationSystemImpl();
        return automationSystem;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Connection createConnection() {
        ConnectionImpl connection = new ConnectionImpl();
        return connection;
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
    public FireDamper createFireDamper() {
        FireDamperImpl fireDamper = new FireDamperImpl();
        return fireDamper;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public FireDamperStatus createFireDamperStatusFromString(EDataType eDataType, String initialValue) {
        FireDamperStatus result = FireDamperStatus.get(initialValue);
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
    public String convertFireDamperStatusToString(EDataType eDataType, Object instanceValue) {
        return instanceValue == null ? null : instanceValue.toString();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public FireDamperType createFireDamperTypeFromString(EDataType eDataType, String initialValue) {
        FireDamperType result = FireDamperType.get(initialValue);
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
    public String convertFireDamperTypeToString(EDataType eDataType, Object instanceValue) {
        return instanceValue == null ? null : instanceValue.toString();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public SensorType createSensorTypeFromString(EDataType eDataType, String initialValue) {
        SensorType result = SensorType.get(initialValue);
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
    public String convertSensorTypeToString(EDataType eDataType, Object instanceValue) {
        return instanceValue == null ? null : instanceValue.toString();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public ActuatorType createActuatorTypeFromString(EDataType eDataType, String initialValue) {
        ActuatorType result = ActuatorType.get(initialValue);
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
    public String convertActuatorTypeToString(EDataType eDataType, Object instanceValue) {
        return instanceValue == null ? null : instanceValue.toString();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public IoPackage getIoPackage() {
        return (IoPackage) getEPackage();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @deprecated
     * @generated
     */
    @Deprecated
    public static IoPackage getPackage() {
        return IoPackage.eINSTANCE;
    }
} // IoFactoryImpl
