/**
 */
package kubearchitect;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Resource Spec</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.ResourceSpec#getCpuRequest <em>Cpu Request</em>}</li>
 *   <li>{@link kubearchitect.ResourceSpec#getMemoryRequest <em>Memory Request</em>}</li>
 *   <li>{@link kubearchitect.ResourceSpec#getCpuLimit <em>Cpu Limit</em>}</li>
 *   <li>{@link kubearchitect.ResourceSpec#getMemoryLimit <em>Memory Limit</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getResourceSpec()
 * @model
 * @generated
 */
public interface ResourceSpec extends EObject {
	/**
	 * Returns the value of the '<em><b>Cpu Request</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cpu Request</em>' attribute.
	 * @see #setCpuRequest(String)
	 * @see kubearchitect.KubearchitectPackage#getResourceSpec_CpuRequest()
	 * @model
	 * @generated
	 */
	String getCpuRequest();

	/**
	 * Sets the value of the '{@link kubearchitect.ResourceSpec#getCpuRequest <em>Cpu Request</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cpu Request</em>' attribute.
	 * @see #getCpuRequest()
	 * @generated
	 */
	void setCpuRequest(String value);

	/**
	 * Returns the value of the '<em><b>Memory Request</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Memory Request</em>' attribute.
	 * @see #setMemoryRequest(String)
	 * @see kubearchitect.KubearchitectPackage#getResourceSpec_MemoryRequest()
	 * @model
	 * @generated
	 */
	String getMemoryRequest();

	/**
	 * Sets the value of the '{@link kubearchitect.ResourceSpec#getMemoryRequest <em>Memory Request</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Memory Request</em>' attribute.
	 * @see #getMemoryRequest()
	 * @generated
	 */
	void setMemoryRequest(String value);

	/**
	 * Returns the value of the '<em><b>Cpu Limit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cpu Limit</em>' attribute.
	 * @see #setCpuLimit(String)
	 * @see kubearchitect.KubearchitectPackage#getResourceSpec_CpuLimit()
	 * @model
	 * @generated
	 */
	String getCpuLimit();

	/**
	 * Sets the value of the '{@link kubearchitect.ResourceSpec#getCpuLimit <em>Cpu Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cpu Limit</em>' attribute.
	 * @see #getCpuLimit()
	 * @generated
	 */
	void setCpuLimit(String value);

	/**
	 * Returns the value of the '<em><b>Memory Limit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Memory Limit</em>' attribute.
	 * @see #setMemoryLimit(String)
	 * @see kubearchitect.KubearchitectPackage#getResourceSpec_MemoryLimit()
	 * @model
	 * @generated
	 */
	String getMemoryLimit();

	/**
	 * Sets the value of the '{@link kubearchitect.ResourceSpec#getMemoryLimit <em>Memory Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Memory Limit</em>' attribute.
	 * @see #getMemoryLimit()
	 * @generated
	 */
	void setMemoryLimit(String value);

} // ResourceSpec
