/**
 */
package tools.vitruv.methodologisttemplate.model.hvac.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.util.Switch;
import tools.vitruv.methodologisttemplate.model.hvac.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage
 * @generated
 */
public class HvacSwitch<T> extends Switch<T> {
    /**
     * The cached model package
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected static HvacPackage modelPackage;

    /**
     * Creates an instance of the switch.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    public HvacSwitch() {
        if (modelPackage == null) {
            modelPackage = HvacPackage.eINSTANCE;
        }
    }

    /**
     * Checks whether this is a switch for the given package.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param ePackage the package in question.
     * @return whether this is a switch for the given package.
     * @generated
     */
    @Override
    protected boolean isSwitchFor(EPackage ePackage) {
        return ePackage == modelPackage;
    }

    /**
     * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the first non-null result returned by a <code>caseXXX</code> call.
     * @generated
     */
    @Override
    protected T doSwitch(int classifierID, EObject theEObject) {
        switch (classifierID) {
            case HvacPackage.POSITION: {
                Position position = (Position) theEObject;
                T result = casePosition(position);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.SIZE: {
                Size size = (Size) theEObject;
                T result = caseSize(size);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.AIR_SYSTEM: {
                AirSystem airSystem = (AirSystem) theEObject;
                T result = caseAirSystem(airSystem);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.ROOM: {
                Room room = (Room) theEObject;
                T result = caseRoom(room);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.DUCT: {
                Duct duct = (Duct) theEObject;
                T result = caseDuct(duct);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.HVAC_COMPONENT: {
                HVACComponent hvacComponent = (HVACComponent) theEObject;
                T result = caseHVACComponent(hvacComponent);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.FIRE_DAMPER: {
                FireDamper fireDamper = (FireDamper) theEObject;
                T result = caseFireDamper(fireDamper);
                if (result == null) result = caseHVACComponent(fireDamper);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.FAN: {
                Fan fan = (Fan) theEObject;
                T result = caseFan(fan);
                if (result == null) result = caseHVACComponent(fan);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.SENSOR: {
                Sensor sensor = (Sensor) theEObject;
                T result = caseSensor(sensor);
                if (result == null) result = caseHVACComponent(sensor);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            case HvacPackage.ACTUATOR: {
                Actuator actuator = (Actuator) theEObject;
                T result = caseActuator(actuator);
                if (result == null) result = caseHVACComponent(actuator);
                if (result == null) result = defaultCase(theEObject);
                return result;
            }
            default:
                return defaultCase(theEObject);
        }
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Position</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Position</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T casePosition(Position object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Size</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Size</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseSize(Size object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Air System</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Air System</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseAirSystem(AirSystem object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Room</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Room</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseRoom(Room object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Duct</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Duct</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseDuct(Duct object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>HVAC Component</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>HVAC Component</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseHVACComponent(HVACComponent object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Fire Damper</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Fire Damper</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseFireDamper(FireDamper object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Fan</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Fan</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseFan(Fan object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Sensor</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Sensor</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseSensor(Sensor object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>Actuator</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>Actuator</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
     * @generated
     */
    public T caseActuator(Actuator object) {
        return null;
    }

    /**
     * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
     * <!-- begin-user-doc -->
     * This implementation returns null;
     * returning a non-null result will terminate the switch, but this is the last case anyway.
     * <!-- end-user-doc -->
     * @param object the target of the switch.
     * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
     * @see #doSwitch(org.eclipse.emf.ecore.EObject)
     * @generated
     */
    @Override
    public T defaultCase(EObject object) {
        return null;
    }
} // HvacSwitch
