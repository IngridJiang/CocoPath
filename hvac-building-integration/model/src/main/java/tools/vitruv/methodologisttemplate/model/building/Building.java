/**
 */
package tools.vitruv.methodologisttemplate.model.building;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Building</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.Building#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.Building#getCompartments <em>Compartments</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.Building#getWalls <em>Walls</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.building.Building#getIssues <em>Issues</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getBuilding()
 * @model
 * @generated
 */
public interface Building extends EObject {
    /**
     * Returns the value of the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Name</em>' attribute.
     * @see #setName(String)
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getBuilding_Name()
     * @model required="true"
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.building.Building#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Compartments</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.building.FireCompartment}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Compartments</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getBuilding_Compartments()
     * @model containment="true"
     * @generated
     */
    EList<FireCompartment> getCompartments();

    /**
     * Returns the value of the '<em><b>Walls</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.building.FireWall}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Walls</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getBuilding_Walls()
     * @model containment="true"
     * @generated
     */
    EList<FireWall> getWalls();

    /**
     * Returns the value of the '<em><b>Issues</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.building.ComplianceIssue}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Issues</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.building.BuildingPackage#getBuilding_Issues()
     * @model containment="true"
     * @generated
     */
    EList<ComplianceIssue> getIssues();
} // Building
