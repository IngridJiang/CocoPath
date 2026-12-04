/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>HVAC Component</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getPosition <em>Position</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getHVACComponent()
 * @model abstract="true"
 * @generated
 */
public interface HVACComponent extends EObject {
    /**
     * Returns the value of the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Id</em>' attribute.
     * @see #setId(String)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getHVACComponent_Id()
     * @model required="true"
     * @generated
     */
    String getId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getId <em>Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Id</em>' attribute.
     * @see #getId()
     * @generated
     */
    void setId(String value);

    /**
     * Returns the value of the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Name</em>' attribute.
     * @see #setName(String)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getHVACComponent_Name()
     * @model
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Position</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Position</em>' containment reference.
     * @see #setPosition(Position)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getHVACComponent_Position()
     * @model containment="true" required="true"
     * @generated
     */
    Position getPosition();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.HVACComponent#getPosition <em>Position</em>}' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Position</em>' containment reference.
     * @see #getPosition()
     * @generated
     */
    void setPosition(Position value);
} // HVACComponent
