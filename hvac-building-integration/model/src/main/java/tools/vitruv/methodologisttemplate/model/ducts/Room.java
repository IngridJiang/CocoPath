/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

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
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getStartX <em>Start X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getEndX <em>End X</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getRoom()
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
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getRoom_Name()
     * @model required="true"
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Start X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Start X</em>' attribute.
     * @see #setStartX(int)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getRoom_StartX()
     * @model required="true"
     * @generated
     */
    int getStartX();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getStartX <em>Start X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Start X</em>' attribute.
     * @see #getStartX()
     * @generated
     */
    void setStartX(int value);

    /**
     * Returns the value of the '<em><b>End X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>End X</em>' attribute.
     * @see #setEndX(int)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getRoom_EndX()
     * @model required="true"
     * @generated
     */
    int getEndX();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.Room#getEndX <em>End X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>End X</em>' attribute.
     * @see #getEndX()
     * @generated
     */
    void setEndX(int value);
} // Room
