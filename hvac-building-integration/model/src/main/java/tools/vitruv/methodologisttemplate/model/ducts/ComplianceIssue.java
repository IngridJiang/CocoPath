/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Compliance Issue</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue#getElementId <em>Element Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue#getMessage <em>Message</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getComplianceIssue()
 * @model
 * @generated
 */
public interface ComplianceIssue extends EObject {
    /**
     * Returns the value of the '<em><b>Element Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Element Id</em>' attribute.
     * @see #setElementId(String)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getComplianceIssue_ElementId()
     * @model
     * @generated
     */
    String getElementId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue#getElementId <em>Element Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Element Id</em>' attribute.
     * @see #getElementId()
     * @generated
     */
    void setElementId(String value);

    /**
     * Returns the value of the '<em><b>Message</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Message</em>' attribute.
     * @see #setMessage(String)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getComplianceIssue_Message()
     * @model
     * @generated
     */
    String getMessage();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue#getMessage <em>Message</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Message</em>' attribute.
     * @see #getMessage()
     * @generated
     */
    void setMessage(String value);
} // ComplianceIssue
