/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Fire Damper</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.FireDamper#getInstalledIn <em>Installed In</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getFireDamper()
 * @model
 * @generated
 */
public interface FireDamper extends HVACComponent {
    /**
     * Returns the value of the '<em><b>Installed In</b></em>' reference.
     * It is bidirectional and its opposite is '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getFireDampers <em>Fire Dampers</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Installed In</em>' reference.
     * @see #setInstalledIn(Duct)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getFireDamper_InstalledIn()
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct#getFireDampers
     * @model opposite="fireDampers" required="true"
     * @generated
     */
    Duct getInstalledIn();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.FireDamper#getInstalledIn <em>Installed In</em>}' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Installed In</em>' reference.
     * @see #getInstalledIn()
     * @generated
     */
    void setInstalledIn(Duct value);
} // FireDamper
