/**
 */
package kubearchitect;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Deployment Component</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.DeploymentComponent#getStrategy <em>Strategy</em>}</li>
 *   <li>{@link kubearchitect.DeploymentComponent#getContainers <em>Containers</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getDeploymentComponent()
 * @model
 * @generated
 */
public interface DeploymentComponent extends Component {
	/**
	 * Returns the value of the '<em><b>Strategy</b></em>' attribute.
	 * The default value is <code>"RollingUpdate"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Strategy</em>' attribute.
	 * @see #setStrategy(String)
	 * @see kubearchitect.KubearchitectPackage#getDeploymentComponent_Strategy()
	 * @model default="RollingUpdate"
	 * @generated
	 */
	String getStrategy();

	/**
	 * Sets the value of the '{@link kubearchitect.DeploymentComponent#getStrategy <em>Strategy</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Strategy</em>' attribute.
	 * @see #getStrategy()
	 * @generated
	 */
	void setStrategy(String value);

	/**
	 * Returns the value of the '<em><b>Containers</b></em>' containment reference list.
	 * The list contents are of type {@link kubearchitect.Container}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Containers</em>' containment reference list.
	 * @see kubearchitect.KubearchitectPackage#getDeploymentComponent_Containers()
	 * @model containment="true"
	 * @generated
	 */
	EList<Container> getContainers();

} // DeploymentComponent
