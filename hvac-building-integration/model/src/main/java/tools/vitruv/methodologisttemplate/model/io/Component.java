/**
 */
package tools.vitruv.methodologisttemplate.model.io;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Component</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Component#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Component#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Component#getOutgoingConnections <em>Outgoing Connections</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.Component#getIncomingConnections <em>Incoming Connections</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getComponent()
 * @model abstract="true"
 * @generated
 */
public interface Component extends EObject {
    /**
     * Returns the value of the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Id</em>' attribute.
     * @see #setId(String)
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getComponent_Id()
     * @model required="true"
     * @generated
     */
    String getId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.Component#getId <em>Id</em>}' attribute.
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
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getComponent_Name()
     * @model
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.io.Component#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Outgoing Connections</b></em>' reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.io.Connection}.
     * It is bidirectional and its opposite is '{@link tools.vitruv.methodologisttemplate.model.io.Connection#getSource <em>Source</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Outgoing Connections</em>' reference list.
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getComponent_OutgoingConnections()
     * @see tools.vitruv.methodologisttemplate.model.io.Connection#getSource
     * @model opposite="source"
     * @generated
     */
    EList<Connection> getOutgoingConnections();

    /**
     * Returns the value of the '<em><b>Incoming Connections</b></em>' reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.io.Connection}.
     * It is bidirectional and its opposite is '{@link tools.vitruv.methodologisttemplate.model.io.Connection#getTarget <em>Target</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Incoming Connections</em>' reference list.
     * @see tools.vitruv.methodologisttemplate.model.io.IoPackage#getComponent_IncomingConnections()
     * @see tools.vitruv.methodologisttemplate.model.io.Connection#getTarget
     * @model opposite="target"
     * @generated
     */
    EList<Connection> getIncomingConnections();
} // Component
