/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Fire Wall</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getPositionX <em>Position X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getThickness <em>Thickness</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getFireWall()
 * @model
 * @generated
 */
public interface FireWall extends EObject {
    /**
     * Returns the value of the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Id</em>' attribute.
     * @see #setId(String)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getFireWall_Id()
     * @model required="true"
     * @generated
     */
    String getId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getId <em>Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Id</em>' attribute.
     * @see #getId()
     * @generated
     */
    void setId(String value);

    /**
     * Returns the value of the '<em><b>Position X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Position X</em>' attribute.
     * @see #setPositionX(int)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getFireWall_PositionX()
     * @model required="true"
     * @generated
     */
    int getPositionX();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getPositionX <em>Position X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Position X</em>' attribute.
     * @see #getPositionX()
     * @generated
     */
    void setPositionX(int value);

    /**
     * Returns the value of the '<em><b>Thickness</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Thickness</em>' attribute.
     * @see #setThickness(int)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getFireWall_Thickness()
     * @model required="true"
     * @generated
     */
    int getThickness();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.FireWall#getThickness <em>Thickness</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Thickness</em>' attribute.
     * @see #getThickness()
     * @generated
     */
    void setThickness(int value);
} // FireWall
