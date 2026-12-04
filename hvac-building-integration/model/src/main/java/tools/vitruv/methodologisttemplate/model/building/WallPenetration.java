/**
 */
package tools.vitruv.methodologisttemplate.model.building;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Wall Penetration</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getHvacElementId <em>Hvac Element Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getY <em>Y</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getZ <em>Z</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getWallPenetration()
 * @model
 * @generated
 */
public interface WallPenetration extends EObject {
    /**
     * Returns the value of the '<em><b>Hvac Element Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Hvac Element Id</em>' attribute.
     * @see #setHvacElementId(String)
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getWallPenetration_HvacElementId()
     * @model
     * @generated
     */
    String getHvacElementId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getHvacElementId <em>Hvac Element Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Hvac Element Id</em>' attribute.
     * @see #getHvacElementId()
     * @generated
     */
    void setHvacElementId(String value);

    /**
     * Returns the value of the '<em><b>Y</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Y</em>' attribute.
     * @see #setY(int)
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getWallPenetration_Y()
     * @model
     * @generated
     */
    int getY();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getY <em>Y</em>}' attribute.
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
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getWallPenetration_Z()
     * @model
     * @generated
     */
    int getZ();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.building.WallPenetration#getZ <em>Z</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Z</em>' attribute.
     * @see #getZ()
     * @generated
     */
    void setZ(int value);
} // WallPenetration
