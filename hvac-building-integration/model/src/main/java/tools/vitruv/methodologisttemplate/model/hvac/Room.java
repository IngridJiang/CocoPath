/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Room</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getSize <em>Size</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getDucts <em>Ducts</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getRoom()
 * @model
 * @generated
 */
public interface Room extends EObject {
    /**
     * Returns the value of the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Name</em>' attribute.
     * @see #setName(String)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getRoom_Name()
     * @model required="true"
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Size</b></em>' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Size</em>' containment reference.
     * @see #setSize(Size)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getRoom_Size()
     * @model containment="true" required="true"
     * @generated
     */
    Size getSize();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Room#getSize <em>Size</em>}' containment reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Size</em>' containment reference.
     * @see #getSize()
     * @generated
     */
    void setSize(Size value);

    /**
     * Returns the value of the '<em><b>Ducts</b></em>' reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.hvac.Duct}.
     * It is bidirectional and its opposite is '{@link tools.vitruv.methodologisttemplate.model.hvac.Duct#getLocatedIn <em>Located In</em>}'.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Ducts</em>' reference list.
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getRoom_Ducts()
     * @see tools.vitruv.methodologisttemplate.model.hvac.Duct#getLocatedIn
     * @model opposite="locatedIn"
     * @generated
     */
    EList<Duct> getDucts();
} // Room
