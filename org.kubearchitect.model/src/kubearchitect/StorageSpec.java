/**
 */
package kubearchitect;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Storage Spec</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.StorageSpec#getSize <em>Size</em>}</li>
 *   <li>{@link kubearchitect.StorageSpec#getClassName <em>Class Name</em>}</li>
 *   <li>{@link kubearchitect.StorageSpec#getAccessMode <em>Access Mode</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getStorageSpec()
 * @model
 * @generated
 */
public interface StorageSpec extends EObject {
	/**
	 * Returns the value of the '<em><b>Size</b></em>' attribute.
	 * The default value is <code>"10Gi"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Size</em>' attribute.
	 * @see #setSize(String)
	 * @see kubearchitect.KubearchitectPackage#getStorageSpec_Size()
	 * @model default="10Gi"
	 * @generated
	 */
	String getSize();

	/**
	 * Sets the value of the '{@link kubearchitect.StorageSpec#getSize <em>Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Size</em>' attribute.
	 * @see #getSize()
	 * @generated
	 */
	void setSize(String value);

	/**
	 * Returns the value of the '<em><b>Class Name</b></em>' attribute.
	 * The default value is <code>"standard"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Class Name</em>' attribute.
	 * @see #setClassName(String)
	 * @see kubearchitect.KubearchitectPackage#getStorageSpec_ClassName()
	 * @model default="standard"
	 * @generated
	 */
	String getClassName();

	/**
	 * Sets the value of the '{@link kubearchitect.StorageSpec#getClassName <em>Class Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Class Name</em>' attribute.
	 * @see #getClassName()
	 * @generated
	 */
	void setClassName(String value);

	/**
	 * Returns the value of the '<em><b>Access Mode</b></em>' attribute.
	 * The default value is <code>"ReadWriteOnce"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Access Mode</em>' attribute.
	 * @see #setAccessMode(String)
	 * @see kubearchitect.KubearchitectPackage#getStorageSpec_AccessMode()
	 * @model default="ReadWriteOnce"
	 * @generated
	 */
	String getAccessMode();

	/**
	 * Sets the value of the '{@link kubearchitect.StorageSpec#getAccessMode <em>Access Mode</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Access Mode</em>' attribute.
	 * @see #getAccessMode()
	 * @generated
	 */
	void setAccessMode(String value);

} // StorageSpec
