/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Air System</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getRooms <em>Rooms</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getDucts <em>Ducts</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getComponents <em>Components</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getAirSystem()
 * @model
 * @generated
 */
public interface AirSystem extends EObject {
    /**
     * Returns the value of the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Name</em>' attribute.
     * @see #setName(String)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getAirSystem_Name()
     * @model required="true"
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.AirSystem#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Rooms</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.hvac.Room}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Rooms</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getAirSystem_Rooms()
     * @model containment="true"
     * @generated
     */
    EList<Room> getRooms();

    /**
     * Returns the value of the '<em><b>Ducts</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.hvac.Duct}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Ducts</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getAirSystem_Ducts()
     * @model containment="true"
     * @generated
     */
    EList<Duct> getDucts();

    /**
     * Returns the value of the '<em><b>Components</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Components</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getAirSystem_Components()
     * @model containment="true"
     * @generated
     */
    EList<HVACComponent> getComponents();
} // AirSystem
