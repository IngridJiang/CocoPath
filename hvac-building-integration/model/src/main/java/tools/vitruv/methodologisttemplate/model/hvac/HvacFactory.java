/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage
 * @generated
 */
public interface HvacFactory extends EFactory {
    /**
     * The singleton instance of the factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    HvacFactory eINSTANCE = tools.vitruv.methodologisttemplate.model.hvac.impl.HvacFactoryImpl.init();

    /**
     * Returns a new object of class '<em>Position</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Position</em>'.
     * @generated
     */
    Position createPosition();

    /**
     * Returns a new object of class '<em>Size</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Size</em>'.
     * @generated
     */
    Size createSize();

    /**
     * Returns a new object of class '<em>Air System</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Air System</em>'.
     * @generated
     */
    AirSystem createAirSystem();

    /**
     * Returns a new object of class '<em>Room</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Room</em>'.
     * @generated
     */
    Room createRoom();

    /**
     * Returns a new object of class '<em>Duct</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Duct</em>'.
     * @generated
     */
    Duct createDuct();

    /**
     * Returns a new object of class '<em>Fire Damper</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Fire Damper</em>'.
     * @generated
     */
    FireDamper createFireDamper();

    /**
     * Returns a new object of class '<em>Fan</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Fan</em>'.
     * @generated
     */
    Fan createFan();

    /**
     * Returns a new object of class '<em>Sensor</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Sensor</em>'.
     * @generated
     */
    Sensor createSensor();

    /**
     * Returns a new object of class '<em>Actuator</em>'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return a new object of class '<em>Actuator</em>'.
     * @generated
     */
    Actuator createActuator();

    /**
     * Returns the package supported by this factory.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the package supported by this factory.
     * @generated
     */
    HvacPackage getHvacPackage();
} // HvacFactory
