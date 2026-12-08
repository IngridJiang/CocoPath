/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Position</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getX <em>X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getY <em>Y</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getZ <em>Z</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getPosition()
 * @model
 * @generated
 */
public interface Position extends EObject {
    /**
     * Returns the value of the '<em><b>X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>X</em>' attribute.
     * @see #setX(int)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getPosition_X()
     * @model required="true"
     * @generated
     */
    int getX();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getX <em>X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>X</em>' attribute.
     * @see #getX()
     * @generated
     */
    void setX(int value);

    /**
     * Returns the value of the '<em><b>Y</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Y</em>' attribute.
     * @see #setY(int)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getPosition_Y()
     * @model required="true"
     * @generated
     */
    int getY();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getY <em>Y</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Y</em>' attribute.
     * @see #getY()
     * @generated
     */
    void setY(int value);

    /**
     * Returns the value of the '<em><b>Z</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Z</em>' attribute.
     * @see #setZ(int)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getPosition_Z()
     * @model required="true"
     * @generated
     */
    int getZ();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Position#getZ <em>Z</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Z</em>' attribute.
     * @see #getZ()
     * @generated
     */
    void setZ(int value);
} // Position
