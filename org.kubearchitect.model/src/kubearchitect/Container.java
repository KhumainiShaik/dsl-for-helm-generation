/**
 */
package kubearchitect;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Container</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.Container#getName <em>Name</em>}</li>
 *   <li>{@link kubearchitect.Container#getImage <em>Image</em>}</li>
 *   <li>{@link kubearchitect.Container#getCommand <em>Command</em>}</li>
 *   <li>{@link kubearchitect.Container#getArgs <em>Args</em>}</li>
 *   <li>{@link kubearchitect.Container#getPorts <em>Ports</em>}</li>
 *   <li>{@link kubearchitect.Container#getEnv <em>Env</em>}</li>
 *   <li>{@link kubearchitect.Container#getResources <em>Resources</em>}</li>
 *   <li>{@link kubearchitect.Container#getProbes <em>Probes</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getContainer()
 * @model
 * @generated
 */
public interface Container extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see kubearchitect.KubearchitectPackage#getContainer_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link kubearchitect.Container#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Image</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Image</em>' attribute.
	 * @see #setImage(String)
	 * @see kubearchitect.KubearchitectPackage#getContainer_Image()
	 * @model
	 * @generated
	 */
	String getImage();

	/**
	 * Sets the value of the '{@link kubearchitect.Container#getImage <em>Image</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Image</em>' attribute.
	 * @see #getImage()
	 * @generated
	 */
	void setImage(String value);

	/**
	 * Returns the value of the '<em><b>Command</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Command</em>' attribute list.
	 * @see kubearchitect.KubearchitectPackage#getContainer_Command()
	 * @model
	 * @generated
	 */
	EList<String> getCommand();

	/**
	 * Returns the value of the '<em><b>Args</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.String}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Args</em>' attribute list.
	 * @see kubearchitect.KubearchitectPackage#getContainer_Args()
	 * @model
	 * @generated
	 */
	EList<String> getArgs();

	/**
	 * Returns the value of the '<em><b>Ports</b></em>' containment reference list.
	 * The list contents are of type {@link kubearchitect.Port}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ports</em>' containment reference list.
	 * @see kubearchitect.KubearchitectPackage#getContainer_Ports()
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
	 * @see kubearchitect.KubearchitectPackage#getContainer_Env()
	 * @model containment="true"
	 * @generated
	 */
	EList<EnvVar> getEnv();

	/**
	 * Returns the value of the '<em><b>Resources</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resources</em>' containment reference.
	 * @see #setResources(ResourceSpec)
	 * @see kubearchitect.KubearchitectPackage#getContainer_Resources()
	 * @model containment="true"
	 * @generated
	 */
	ResourceSpec getResources();

	/**
	 * Sets the value of the '{@link kubearchitect.Container#getResources <em>Resources</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Resources</em>' containment reference.
	 * @see #getResources()
	 * @generated
	 */
	void setResources(ResourceSpec value);

	/**
	 * Returns the value of the '<em><b>Probes</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Probes</em>' containment reference.
	 * @see #setProbes(ProbeSpec)
	 * @see kubearchitect.KubearchitectPackage#getContainer_Probes()
	 * @model containment="true"
	 * @generated
	 */
	ProbeSpec getProbes();

	/**
	 * Sets the value of the '{@link kubearchitect.Container#getProbes <em>Probes</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Probes</em>' containment reference.
	 * @see #getProbes()
	 * @generated
	 */
	void setProbes(ProbeSpec value);

} // Container
