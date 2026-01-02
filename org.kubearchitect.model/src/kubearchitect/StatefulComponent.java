/**
 */
package kubearchitect;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Stateful Component</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.StatefulComponent#getServiceName <em>Service Name</em>}</li>
 *   <li>{@link kubearchitect.StatefulComponent#getStorage <em>Storage</em>}</li>
 *   <li>{@link kubearchitect.StatefulComponent#getContainers <em>Containers</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getStatefulComponent()
 * @model
 * @generated
 */
public interface StatefulComponent extends Component {
	/**
	 * Returns the value of the '<em><b>Service Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Service Name</em>' attribute.
	 * @see #setServiceName(String)
	 * @see kubearchitect.KubearchitectPackage#getStatefulComponent_ServiceName()
	 * @model
	 * @generated
	 */
	String getServiceName();

	/**
	 * Sets the value of the '{@link kubearchitect.StatefulComponent#getServiceName <em>Service Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Service Name</em>' attribute.
	 * @see #getServiceName()
	 * @generated
	 */
	void setServiceName(String value);

	/**
	 * Returns the value of the '<em><b>Storage</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Storage</em>' containment reference.
	 * @see #setStorage(StorageSpec)
	 * @see kubearchitect.KubearchitectPackage#getStatefulComponent_Storage()
	 * @model containment="true"
	 * @generated
	 */
	StorageSpec getStorage();

	/**
	 * Sets the value of the '{@link kubearchitect.StatefulComponent#getStorage <em>Storage</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Storage</em>' containment reference.
	 * @see #getStorage()
	 * @generated
	 */
	void setStorage(StorageSpec value);

	/**
	 * Returns the value of the '<em><b>Containers</b></em>' containment reference list.
	 * The list contents are of type {@link kubearchitect.Container}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Containers</em>' containment reference list.
	 * @see kubearchitect.KubearchitectPackage#getStatefulComponent_Containers()
	 * @model containment="true"
	 * @generated
	 */
	EList<Container> getContainers();

} // StatefulComponent
