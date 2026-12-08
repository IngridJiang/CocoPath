/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Damper Placement</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getHvacElementId <em>Hvac Element Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getX <em>X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getWall <em>Wall</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDamperPlacement()
 * @model
 * @generated
 */
public interface DamperPlacement extends EObject {
    /**
     * Returns the value of the '<em><b>Hvac Element Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Hvac Element Id</em>' attribute.
     * @see #setHvacElementId(String)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDamperPlacement_HvacElementId()
     * @model
     * @generated
     */
    String getHvacElementId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getHvacElementId <em>Hvac Element Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Hvac Element Id</em>' attribute.
     * @see #getHvacElementId()
     * @generated
     */
    void setHvacElementId(String value);

    /**
     * Returns the value of the '<em><b>X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>X</em>' attribute.
     * @see #setX(int)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDamperPlacement_X()
     * @model
     * @generated
     */
    int getX();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getX <em>X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>X</em>' attribute.
     * @see #getX()
     * @generated
     */
    void setX(int value);

    /**
     * Returns the value of the '<em><b>Wall</b></em>' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Wall</em>' reference.
     * @see #setWall(FireWall)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDamperPlacement_Wall()
     * @model required="true"
     * @generated
     */
    FireWall getWall();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement#getWall <em>Wall</em>}' reference.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Wall</em>' reference.
     * @see #getWall()
     * @generated
     */
    void setWall(FireWall value);
} // DamperPlacement
