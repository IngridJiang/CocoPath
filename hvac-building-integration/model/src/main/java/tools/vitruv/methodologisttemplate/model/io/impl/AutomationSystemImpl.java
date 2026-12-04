/**
 */
package tools.vitruv.methodologisttemplate.model.io.impl;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;
import tools.vitruv.methodologisttemplate.model.io.AutomationSystem;
import tools.vitruv.methodologisttemplate.model.io.Component;
import tools.vitruv.methodologisttemplate.model.io.Connection;
import tools.vitruv.methodologisttemplate.model.io.IoPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Automation System</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.AutomationSystemImpl#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.AutomationSystemImpl#getComponents <em>Components</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.AutomationSystemImpl#getConnections <em>Connections</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AutomationSystemImpl extends MinimalEObjectImpl.Container implements AutomationSystem {
    /**
     * The default value of the '{@link #getName() <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getName()
     * @generated
     * @ordered
     */
    protected static final String NAME_EDEFAULT = null;

    /**
     * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getName()
     * @generated
     * @ordered
     */
    protected String name = NAME_EDEFAULT;

    /**
     * The cached value of the '{@link #getComponents() <em>Components</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getComponents()
     * @generated
     * @ordered
     */
    protected EList<Component> components;

    /**
     * The cached value of the '{@link #getConnections() <em>Connections</em>}' containment reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getConnections()
     * @generated
     * @ordered
     */
    protected EList<Connection> connections;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected AutomationSystemImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return IoPackage.Literals.AUTOMATION_SYSTEM;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setName(String newName) {
        String oldName = name;
        name = newName;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(this, Notification.SET, IoPackage.AUTOMATION_SYSTEM__NAME, oldName, name));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<Component> getComponents() {
        if (components == null) {
            components = new EObjectContainmentEList<Component>(
                    Component.class, this, IoPackage.AUTOMATION_SYSTEM__COMPONENTS);
        }
        return components;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<Connection> getConnections() {
        if (connections == null) {
            connections = new EObjectContainmentEList<Connection>(
                    Connection.class, this, IoPackage.AUTOMATION_SYSTEM__CONNECTIONS);
        }
        return connections;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
        switch (featureID) {
            case IoPackage.AUTOMATION_SYSTEM__COMPONENTS:
                return ((InternalEList<?>) getComponents()).basicRemove(otherEnd, msgs);
            case IoPackage.AUTOMATION_SYSTEM__CONNECTIONS:
                return ((InternalEList<?>) getConnections()).basicRemove(otherEnd, msgs);
        }
        return super.eInverseRemove(otherEnd, featureID, msgs);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case IoPackage.AUTOMATION_SYSTEM__NAME:
                return getName();
            case IoPackage.AUTOMATION_SYSTEM__COMPONENTS:
                return getComponents();
            case IoPackage.AUTOMATION_SYSTEM__CONNECTIONS:
                return getConnections();
        }
        return super.eGet(featureID, resolve, coreType);
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @SuppressWarnings("unchecked")
    @Override
    public void eSet(int featureID, Object newValue) {
        switch (featureID) {
            case IoPackage.AUTOMATION_SYSTEM__NAME:
                setName((String) newValue);
                return;
            case IoPackage.AUTOMATION_SYSTEM__COMPONENTS:
                getComponents().clear();
                getComponents().addAll((Collection<? extends Component>) newValue);
                return;
            case IoPackage.AUTOMATION_SYSTEM__CONNECTIONS:
                getConnections().clear();
                getConnections().addAll((Collection<? extends Connection>) newValue);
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
            case IoPackage.AUTOMATION_SYSTEM__NAME:
                setName(NAME_EDEFAULT);
                return;
            case IoPackage.AUTOMATION_SYSTEM__COMPONENTS:
                getComponents().clear();
                return;
            case IoPackage.AUTOMATION_SYSTEM__CONNECTIONS:
                getConnections().clear();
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
            case IoPackage.AUTOMATION_SYSTEM__NAME:
                return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
            case IoPackage.AUTOMATION_SYSTEM__COMPONENTS:
                return components != null && !components.isEmpty();
            case IoPackage.AUTOMATION_SYSTEM__CONNECTIONS:
                return connections != null && !connections.isEmpty();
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
        result.append(" (name: ");
        result.append(name);
        result.append(')');
        return result.toString();
    }
} // AutomationSystemImpl
