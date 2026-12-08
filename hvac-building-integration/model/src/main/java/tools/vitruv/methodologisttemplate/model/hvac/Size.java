/**
 */
package tools.vitruv.methodologisttemplate.model.hvac;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Size</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getWidth <em>Width</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getHeight <em>Height</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getLength <em>Length</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getSize()
 * @model
 * @generated
 */
public interface Size extends EObject {
    /**
     * Returns the value of the '<em><b>Width</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Width</em>' attribute.
     * @see #setWidth(int)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getSize_Width()
     * @model required="true"
     * @generated
     */
    int getWidth();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getWidth <em>Width</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Width</em>' attribute.
     * @see #getWidth()
     * @generated
     */
    void setWidth(int value);

    /**
     * Returns the value of the '<em><b>Height</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Height</em>' attribute.
     * @see #setHeight(int)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getSize_Height()
     * @model required="true"
     * @generated
     */
    int getHeight();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getHeight <em>Height</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Height</em>' attribute.
     * @see #getHeight()
     * @generated
     */
    void setHeight(int value);

    /**
     * Returns the value of the '<em><b>Length</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Length</em>' attribute.
     * @see #setLength(int)
     * @see tools.vitruv.methodologisttemplate.model.hvac.HvacPackage#getSize_Length()
     * @model
     * @generated
     */
    int getLength();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.hvac.Size#getLength <em>Length</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Length</em>' attribute.
     * @see #getLength()
     * @generated
     */
    void setLength(int value);
} // Size
