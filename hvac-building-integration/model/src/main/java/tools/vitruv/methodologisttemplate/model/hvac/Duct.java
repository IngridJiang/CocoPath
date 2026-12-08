/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Duct</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getPosition <em>Position</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getSize <em>Size</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getLocatedIn <em>Located In</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getFireDampers <em>Fire Dampers</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getDuct()
 * @model
 * @generated
 */
public interface Duct extends EObject {
    /**
     * Returns the value of the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Id</em>' attribute.
     * @see #setId(String)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getDuct_Id()
     * @model required="true"
     * @generated
     */
    String getId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getId <em>Id</em>}' attribute.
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
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getDuct_Name()
     * @model
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getName <em>Name</em>}' attribute.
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
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getDuct_Position()
     * @model containment="true" required="true"
     * @generated
     */
    Position getPosition();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getPosition <em>Position</em>}' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Position</em>' containment reference.
     * @see #getPosition()
     * @generated
     */
    void setPosition(Position value);

    /**
     * Returns the value of the '<em><b>Size</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Size</em>' containment reference.
     * @see #setSize(Size)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getDuct_Size()
     * @model containment="true" required="true"
     * @generated
     */
    Size getSize();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getSize <em>Size</em>}' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Size</em>' containment reference.
     * @see #getSize()
     * @generated
     */
    void setSize(Size value);

    /**
     * Returns the value of the '<em><b>Located In</b></em>' reference.
     * It is bidirectional and its opposite is '{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getDucts <em>Ducts</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Located In</em>' reference.
     * @see #setLocatedIn(Room)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getDuct_LocatedIn()
     * @see tools.vitruv.methodologisttemplate.model.hvac.Room#getDucts
     * @model opposite="ducts" required="true"
     * @generated
     */
    Room getLocatedIn();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getLocatedIn <em>Located In</em>}' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Located In</em>' reference.
     * @see #getLocatedIn()
     * @generated
     */
    void setLocatedIn(Room value);

    /**
     * Returns the value of the '<em><b>Fire Dampers</b></em>' reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.hvac.FireDamper}.
     * It is bidirectional and its opposite is '{@link tools.vitruv.methodologisttemplate.model.hvac.FireDamper#getInstalledIn <em>Installed In</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Fire Dampers</em>' reference list.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getDuct_FireDampers()
     * @see tools.vitruv.methodologisttemplate.model.hvac.FireDamper#getInstalledIn
     * @model opposite="installedIn"
     * @generated
     */
    EList<FireDamper> getFireDampers();
} // Duct
