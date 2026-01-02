/**
 */
package kubearchitect;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Component</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.Component#getName <em>Name</em>}</li>
 *   <li>{@link kubearchitect.Component#getReplicas <em>Replicas</em>}</li>
 *   <li>{@link kubearchitect.Component#getPorts <em>Ports</em>}</li>
 *   <li>{@link kubearchitect.Component#getEnv <em>Env</em>}</li>
 *   <li>{@link kubearchitect.Component#getServices <em>Services</em>}</li>
 *   <li>{@link kubearchitect.Component#getAutoscaler <em>Autoscaler</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getComponent()
 * @model abstract="true"
 * @generated
 */
public interface Component extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see kubearchitect.KubearchitectPackage#getComponent_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link kubearchitect.Component#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Replicas</b></em>' attribute.
	 * The default value is <code>"1"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Replicas</em>' attribute.
	 * @see #setReplicas(int)
	 * @see kubearchitect.KubearchitectPackage#getComponent_Replicas()
	 * @model default="1"
	 * @generated
	 */
	int getReplicas();

	/**
	 * Sets the value of the '{@link kubearchitect.Component#getReplicas <em>Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Replicas</em>' attribute.
	 * @see #getReplicas()
	 * @generated
	 */
	void setReplicas(int value);

	/**
	 * Returns the value of the '<em><b>Ports</b></em>' containment reference list.
	 * The list contents are of type {@link kubearchitect.Port}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ports</em>' containment reference list.
	 * @see kubearchitect.KubearchitectPackage#getComponent_Ports()
	 * @model containment="true"
	 * @generated
	 */
	EList<Port> getPorts();

	/**
	 * Returns the value of the '<em><b>Env</b></em>' containment reference list.
	 * The list contents are of type {@link kubearchitect.EnvVar}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Env</em>' containment reference list.
	 * @see kubearchitect.KubearchitectPackage#getComponent_Env()
	 * @model containment="true"
	 * @generated
	 */
	EList<EnvVar> getEnv();

	/**
	 * Returns the value of the '<em><b>Services</b></em>' containment reference list.
	 * The list contents are of type {@link kubearchitect.Service}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Services</em>' containment reference list.
	 * @see kubearchitect.KubearchitectPackage#getComponent_Services()
	 * @model containment="true"
	 * @generated
	 */
	EList<Service> getServices();

	/**
	 * Returns the value of the '<em><b>Autoscaler</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Autoscaler</em>' containment reference.
	 * @see #setAutoscaler(Autoscaler)
	 * @see kubearchitect.KubearchitectPackage#getComponent_Autoscaler()
	 * @model containment="true"
	 * @generated
	 */
	Autoscaler getAutoscaler();

	/**
	 * Sets the value of the '{@link kubearchitect.Component#getAutoscaler <em>Autoscaler</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Autoscaler</em>' containment reference.
	 * @see #getAutoscaler()
	 * @generated
	 */
	void setAutoscaler(Autoscaler value);

} // Component
