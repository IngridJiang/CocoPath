/**
 */
package tools.vitruv.methodologisttemplate.model.io;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Connection</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Connection#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Connection#getSource <em>Source</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Connection#getTarget <em>Target</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getConnection()
 * @model
 * @generated
 */
public interface Connection extends EObject {
    /**
     * Returns the value of the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Name</em>' attribute.
     * @see #setName(String)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getConnection_Name()
     * @model
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.Connection#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Source</b></em>' reference.
     * It is bidirectional and its opposite is '{@link tools.vitruv.methodologisttemplate.model.io.Component#getOutgoingConnections <em>Outgoing Connections</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Source</em>' reference.
     * @see #setSource(Component)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getConnection_Source()
     * @see tools.vitruv.methodologisttemplate.model.io.Component#getOutgoingConnections
     * @model opposite="outgoingConnections" required="true"
     * @generated
     */
    Component getSource();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.Connection#getSource <em>Source</em>}' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Source</em>' reference.
     * @see #getSource()
     * @generated
     */
    void setSource(Component value);

    /**
     * Returns the value of the '<em><b>Target</b></em>' reference.
     * It is bidirectional and its opposite is '{@link tools.vitruv.methodologisttemplate.model.io.Component#getIncomingConnections <em>Incoming Connections</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Target</em>' reference.
     * @see #setTarget(Component)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getConnection_Target()
     * @see tools.vitruv.methodologisttemplate.model.io.Component#getIncomingConnections
     * @model opposite="incomingConnections" required="true"
     * @generated
     */
    Component getTarget();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.Connection#getTarget <em>Target</em>}' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Target</em>' reference.
     * @see #getTarget()
     * @generated
     */
    void setTarget(Component value);
} // Connection
