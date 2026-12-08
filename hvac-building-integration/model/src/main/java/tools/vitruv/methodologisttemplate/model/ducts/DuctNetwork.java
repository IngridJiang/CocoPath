/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Duct Network</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getName <em>Name</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getRooms <em>Rooms</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getFireWalls <em>Fire Walls</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getSegments <em>Segments</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getIssues <em>Issues</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctNetwork()
 * @model
 * @generated
 */
public interface DuctNetwork extends EObject {
    /**
     * Returns the value of the '<em><b>Name</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Name</em>' attribute.
     * @see #setName(String)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctNetwork_Name()
     * @model required="true"
     * @generated
     */
    String getName();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctNetwork#getName <em>Name</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Name</em>' attribute.
     * @see #getName()
     * @generated
     */
    void setName(String value);

    /**
     * Returns the value of the '<em><b>Rooms</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.ducts.Room}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Rooms</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctNetwork_Rooms()
     * @model containment="true"
     * @generated
     */
    EList<Room> getRooms();

    /**
     * Returns the value of the '<em><b>Fire Walls</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.ducts.FireWall}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Fire Walls</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctNetwork_FireWalls()
     * @model containment="true"
     * @generated
     */
    EList<FireWall> getFireWalls();

    /**
     * Returns the value of the '<em><b>Segments</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Segments</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctNetwork_Segments()
     * @model containment="true"
     * @generated
     */
    EList<DuctSegment> getSegments();

    /**
     * Returns the value of the '<em><b>Issues</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.ducts.ComplianceIssue}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Issues</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctNetwork_Issues()
     * @model containment="true"
     * @generated
     */
    EList<ComplianceIssue> getIssues();
} // DuctNetwork
