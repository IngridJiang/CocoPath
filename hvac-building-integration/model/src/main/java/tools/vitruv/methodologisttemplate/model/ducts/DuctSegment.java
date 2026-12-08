/**
 */
package tools.vitruv.methodologisttemplate.model.ducts;

import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Duct Segment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getId <em>Id</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getKind <em>Kind</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getStartX <em>Start X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getEndX <em>End X</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getConnectedTo <em>Connected To</em>}</li>
 *   <li>{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getDampers <em>Dampers</em>}</li>
 * </ul>
 *
 * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctSegment()
 * @model
 * @generated
 */
public interface DuctSegment extends EObject {
    /**
     * Returns the value of the '<em><b>Id</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Id</em>' attribute.
     * @see #setId(String)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctSegment_Id()
     * @model required="true"
     * @generated
     */
    String getId();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getId <em>Id</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Id</em>' attribute.
     * @see #getId()
     * @generated
     */
    void setId(String value);

    /**
     * Returns the value of the '<em><b>Kind</b></em>' attribute.
     * The literals are from the enumeration {@link tools.vitruv.methodologisttemplate.model.ducts.DuctKind}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Kind</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctKind
     * @see #setKind(DuctKind)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctSegment_Kind()
     * @model required="true"
     * @generated
     */
    DuctKind getKind();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getKind <em>Kind</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>Kind</em>' attribute.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctKind
     * @see #getKind()
     * @generated
     */
    void setKind(DuctKind value);

    /**
     * Returns the value of the '<em><b>Start X</b></em>' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Start X</em>' attribute.
     * @see #setStartX(int)
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctSegment_StartX()
     * @model required="true"
     * @generated
     */
    int getStartX();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getStartX <em>Start X</em>}' attribute.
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
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctSegment_EndX()
     * @model required="true"
     * @generated
     */
    int getEndX();

    /**
     * Sets the value of the '{@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment#getEndX <em>End X</em>}' attribute.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @param value the new value of the '<em>End X</em>' attribute.
     * @see #getEndX()
     * @generated
     */
    void setEndX(int value);

    /**
     * Returns the value of the '<em><b>Connected To</b></em>' reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.ducts.DuctSegment}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Connected To</em>' reference list.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctSegment_ConnectedTo()
     * @model
     * @generated
     */
    EList<DuctSegment> getConnectedTo();

    /**
     * Returns the value of the '<em><b>Dampers</b></em>' containment reference list.
     * The list contents are of type {@link tools.vitruv.methodologisttemplate.model.ducts.DamperPlacement}.
     * <!-- begin-user-doc -->
     * <!-- end-user-doc -->
     * @return the value of the '<em>Dampers</em>' containment reference list.
     * @see tools.vitruv.methodologisttemplate.model.ducts.DuctsPackage#getDuctSegment_Dampers()
     * @model containment="true"
     * @generated
     */
    EList<DamperPlacement> getDampers();
} // DuctSegment
