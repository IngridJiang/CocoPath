/**
 */
package tools.vitruv.methodologisttemplate.model.io;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Automation System</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getComponents <em>Components</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getConnections <em>Connections</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getAutomationSystem()
 * @model
 * @generated
 */
public interface AutomationSystem extends EObject {
    /**
     * Returns the value of the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Name</em>' attribute.
     * @see #setName(String)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getAutomationSystem_Name()
     * @model required="true"
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.AutomationSystem#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Components</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.io.Component}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Components</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getAutomationSystem_Components()
     * @model containment="true"
     * @generated
     */
    EList<Component> getComponents();

    /**
     * Returns the value of the '<em><b>Connections</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.io.Connection}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Connections</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getAutomationSystem_Connections()
     * @model containment="true"
     * @generated
     */
    EList<Connection> getConnections();
} // AutomationSystem
