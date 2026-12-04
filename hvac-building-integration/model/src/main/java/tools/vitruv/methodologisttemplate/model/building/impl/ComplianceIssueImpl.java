/**
 */
package tools.vitruv.methodologisttemplate.model.building.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import tools.vitruv.methodologisttemplate.model.building.BuildingPackage;
import tools.vitruv.methodologisttemplate.model.building.ComplianceIssue;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Compliance Issue</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.ComplianceIssueImpl#getElementId <em>Element Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.impl.ComplianceIssueImpl#getMessage <em>Message</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ComplianceIssueImpl extends MinimalEObjectImpl.Container implements ComplianceIssue {
    /**
     * The default value of the '{@link #getElementId() <em>Element Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getElementId()
     * @generated
     * @ordered
     */
    protected static final String ELEMENT_ID_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getElementId() <em>Element Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getElementId()
     * @generated
     * @ordered
     */
    protected String elementId = ELEMENT_ID_EDEFAULT;

    /**
     * The default value of the '{@link #getMessage() <em>Message</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getMessage()
     * @generated
     * @ordered
     */
    protected static final String MESSAGE_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getMessage() <em>Message</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getMessage()
     * @generated
     * @ordered
     */
    protected String message = MESSAGE_EDEFAULT;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected ComplianceIssueImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return BuildingPackage.Literals.COMPLIANCE_ISSUE;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getElementId() {
        return elementId;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setElementId(String newElementId) {
        String oldElementId = elementId;
        elementId = newElementId;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, BuildingPackage.COMPLIANCE_ISSUE__ELEMENT_ID, oldElementId, elementId));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getMessage() {
        return message;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setMessage(String newMessage) {
        String oldMessage = message;
        message = newMessage;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, BuildingPackage.COMPLIANCE_ISSUE__MESSAGE, oldMessage, message));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case BuildingPackage.COMPLIANCE_ISSUE__ELEMENT_ID:
                return getElementId();
            case BuildingPackage.COMPLIANCE_ISSUE__MESSAGE:
                return getMessage();
        }
        return super.eGet(featureID, resolve, coreType);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void eSet(int featureID, Object newValue) {
        switch (featureID) {
            case BuildingPackage.COMPLIANCE_ISSUE__ELEMENT_ID:
                setElementId((String) newValue);
                return;
            case BuildingPackage.COMPLIANCE_ISSUE__MESSAGE:
                setMessage((String) newValue);
                return;
        }
        super.eSet(featureID, newValue);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void eUnset(int featureID) {
        switch (featureID) {
            case BuildingPackage.COMPLIANCE_ISSUE__ELEMENT_ID:
                setElementId(ELEMENT_ID_EDEFAULT);
                return;
            case BuildingPackage.COMPLIANCE_ISSUE__MESSAGE:
                setMessage(MESSAGE_EDEFAULT);
                return;
        }
        super.eUnset(featureID);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public boolean eIsSet(int featureID) {
        switch (featureID) {
            case BuildingPackage.COMPLIANCE_ISSUE__ELEMENT_ID:
                return ELEMENT_ID_EDEFAULT == null ? elementId != null : !ELEMENT_ID_EDEFAULT.equals(elementId);
            case BuildingPackage.COMPLIANCE_ISSUE__MESSAGE:
                return MESSAGE_EDEFAULT == null ? message != null : !MESSAGE_EDEFAULT.equals(message);
        }
        return super.eIsSet(featureID);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String toString() {
        if (eIsProxy()) return super.toString();

        StringBuilder result = new StringBuilder(super.toString());
        result.append(" (elementId: ");
        result.append(elementId);
        result.append(", message: ");
        result.append(message);
        result.append(')');
        return result.toString();
    }
} // ComplianceIssueImpl
