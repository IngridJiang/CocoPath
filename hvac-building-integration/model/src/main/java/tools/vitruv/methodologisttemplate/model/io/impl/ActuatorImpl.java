/**
 */
package tools.vitruv.methodologisttemplate.model.io.impl;

import java.util.Collection;
import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import tools.vitruv.methodologisttemplate.model.io.Actuator;
import tools.vitruv.methodologisttemplate.model.io.ActuatorType;
import tools.vitruv.methodologisttemplate.model.io.Component;
import tools.vitruv.methodologisttemplate.model.io.IoPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Actuator</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.ActuatorImpl#getActuatorType <em>Actuator Type</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.io.impl.ActuatorImpl#getControls <em>Controls</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ActuatorImpl extends ComponentImpl implements Actuator {
    /**
     * The default value of the '{@link #getActuatorType() <em>Actuator Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getActuatorType()
     * @generated
     * @ordered
     */
    protected static final ActuatorType ACTUATOR_TYPE_EDEFAULT = ActuatorType.ELECTRIC;

    /**
     * The cached value of the '{@link #getActuatorType() <em>Actuator Type</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getActuatorType()
     * @generated
     * @ordered
     */
    protected ActuatorType actuatorType = ACTUATOR_TYPE_EDEFAULT;

    /**
     * The cached value of the '{@link #getControls() <em>Controls</em>}' reference list.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @see #getControls()
     * @generated
     * @ordered
     */
    protected EList<Component> controls;

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    protected ActuatorImpl() {
        super();
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    protected EClass eStaticClass() {
        return IoPackage.Literals.ACTUATOR;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public ActuatorType getActuatorType() {
        return actuatorType;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public void setActuatorType(ActuatorType newActuatorType) {
        ActuatorType oldActuatorType = actuatorType;
        actuatorType = newActuatorType == null ? ACTUATOR_TYPE_EDEFAULT : newActuatorType;
        if (eNotificationRequired())
            eNotify(new ENotificationImpl(
                    this, Notification.SET, IoPackage.ACTUATOR__ACTUATOR_TYPE, oldActuatorType, actuatorType));
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public EList<Component> getControls() {
        if (controls == null) {
            controls = new EObjectResolvingEList<Component>(Component.class, this, IoPackage.ACTUATOR__CONTROLS);
        }
        return controls;
    }

    /**
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @generated
     */
    @Override
    public Object eGet(int featureID, boolean resolve, boolean coreType) {
        switch (featureID) {
            case IoPackage.ACTUATOR__ACTUATOR_TYPE:
                return getActuatorType();
            case IoPackage.ACTUATOR__CONTROLS:
                return getControls();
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
            case IoPackage.ACTUATOR__ACTUATOR_TYPE:
                setActuatorType((ActuatorType) newValue);
                return;
            case IoPackage.ACTUATOR__CONTROLS:
                getControls().clear();
                getControls().addAll((Collection<? extends Component>) newValue);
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
            case IoPackage.ACTUATOR__ACTUATOR_TYPE:
                setActuatorType(ACTUATOR_TYPE_EDEFAULT);
                return;
            case IoPackage.ACTUATOR__CONTROLS:
                getControls().clear();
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
            case IoPackage.ACTUATOR__ACTUATOR_TYPE:
                return actuatorType != ACTUATOR_TYPE_EDEFAULT;
            case IoPackage.ACTUATOR__CONTROLS:
                return controls != null && !controls.isEmpty();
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
        result.append(" (actuatorType: ");
        result.append(actuatorType);
        result.append(')');
        return result.toString();
    }
} // ActuatorImpl
