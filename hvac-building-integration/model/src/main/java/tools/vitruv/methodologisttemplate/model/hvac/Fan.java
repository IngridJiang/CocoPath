/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Fan</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Fan#getFlowRate <em>Flow Rate</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Fan#getPower <em>Power</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getFan()
 * @model
 * @generated
 */
public interface Fan extends HVACComponent {
    /**
     * Returns the value of the '<em><b>Flow Rate</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Flow Rate</em>' attribute.
     * @see #setFlowRate(int)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getFan_FlowRate()
     * @model
     * @generated
     */
    int getFlowRate();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Fan#getFlowRate <em>Flow Rate</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Flow Rate</em>' attribute.
     * @see #getFlowRate()
     * @generated
     */
    void setFlowRate(int value);

    /**
     * Returns the value of the '<em><b>Power</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Power</em>' attribute.
     * @see #setPower(int)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getFan_Power()
     * @model
     * @generated
     */
    int getPower();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Fan#getPower <em>Power</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Power</em>' attribute.
     * @see #getPower()
     * @generated
     */
    void setPower(int value);
} // Fan
