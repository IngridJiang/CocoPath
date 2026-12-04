/**
 */
package tools.vitruv.methodologisttemplate.model.building;

import org.eclipse.emf.common.util.EList;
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
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getPositionX <em>Position X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getThickness <em>Thickness</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getFireResistanceMinutes <em>Fire Resistance Minutes</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getSeparates <em>Separates</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getPenetrations <em>Penetrations</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getFireWall()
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
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getFireWall_Id()
     * @model required="true"
     * @generated
     */
    String getId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getId <em>Id</em>}' attribute.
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
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getFireWall_PositionX()
     * @model required="true"
     * @generated
     */
    int getPositionX();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getPositionX <em>Position X</em>}' attribute.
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
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getFireWall_Thickness()
     * @model required="true"
     * @generated
     */
    int getThickness();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getThickness <em>Thickness</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Thickness</em>' attribute.
     * @see #getThickness()
     * @generated
     */
    void setThickness(int value);

    /**
     * Returns the value of the '<em><b>Fire Resistance Minutes</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Fire Resistance Minutes</em>' attribute.
     * @see #setFireResistanceMinutes(int)
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getFireWall_FireResistanceMinutes()
     * @model
     * @generated
     */
    int getFireResistanceMinutes();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.building.FireWall#getFireResistanceMinutes <em>Fire Resistance Minutes</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Fire Resistance Minutes</em>' attribute.
     * @see #getFireResistanceMinutes()
     * @generated
     */
    void setFireResistanceMinutes(int value);

    /**
     * Returns the value of the '<em><b>Separates</b></em>' reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.building.FireCompartment}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Separates</em>' reference list.
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getFireWall_Separates()
     * @model upper="2"
     * @generated
     */
    EList<FireCompartment> getSeparates();

    /**
     * Returns the value of the '<em><b>Penetrations</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.building.WallPenetration}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Penetrations</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getFireWall_Penetrations()
     * @model containment="true"
     * @generated
     */
    EList<WallPenetration> getPenetrations();
} // FireWall
