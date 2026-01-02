/**
 */
package kubearchitect;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Autoscaler</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.Autoscaler#getMinReplicas <em>Min Replicas</em>}</li>
 *   <li>{@link kubearchitect.Autoscaler#getMaxReplicas <em>Max Replicas</em>}</li>
 *   <li>{@link kubearchitect.Autoscaler#getMetricTarget <em>Metric Target</em>}</li>
 *   <li>{@link kubearchitect.Autoscaler#getMetricName <em>Metric Name</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getAutoscaler()
 * @model
 * @generated
 */
public interface Autoscaler extends EObject {
	/**
	 * Returns the value of the '<em><b>Min Replicas</b></em>' attribute.
	 * The default value is <code>"1"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Min Replicas</em>' attribute.
	 * @see #setMinReplicas(int)
	 * @see kubearchitect.KubearchitectPackage#getAutoscaler_MinReplicas()
	 * @model default="1"
	 * @generated
	 */
	int getMinReplicas();

	/**
	 * Sets the value of the '{@link kubearchitect.Autoscaler#getMinReplicas <em>Min Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min Replicas</em>' attribute.
	 * @see #getMinReplicas()
	 * @generated
	 */
	void setMinReplicas(int value);

	/**
	 * Returns the value of the '<em><b>Max Replicas</b></em>' attribute.
	 * The default value is <code>"10"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max Replicas</em>' attribute.
	 * @see #setMaxReplicas(int)
	 * @see kubearchitect.KubearchitectPackage#getAutoscaler_MaxReplicas()
	 * @model default="10"
	 * @generated
	 */
	int getMaxReplicas();

	/**
	 * Sets the value of the '{@link kubearchitect.Autoscaler#getMaxReplicas <em>Max Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max Replicas</em>' attribute.
	 * @see #getMaxReplicas()
	 * @generated
	 */
	void setMaxReplicas(int value);

	/**
	 * Returns the value of the '<em><b>Metric Target</b></em>' attribute.
	 * The default value is <code>"80"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Metric Target</em>' attribute.
	 * @see #setMetricTarget(int)
	 * @see kubearchitect.KubearchitectPackage#getAutoscaler_MetricTarget()
	 * @model default="80"
	 * @generated
	 */
	int getMetricTarget();

	/**
	 * Sets the value of the '{@link kubearchitect.Autoscaler#getMetricTarget <em>Metric Target</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metric Target</em>' attribute.
	 * @see #getMetricTarget()
	 * @generated
	 */
	void setMetricTarget(int value);

	/**
	 * Returns the value of the '<em><b>Metric Name</b></em>' attribute.
	 * The default value is <code>"cpu"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Metric Name</em>' attribute.
	 * @see #setMetricName(String)
	 * @see kubearchitect.KubearchitectPackage#getAutoscaler_MetricName()
	 * @model default="cpu"
	 * @generated
	 */
	String getMetricName();

	/**
	 * Sets the value of the '{@link kubearchitect.Autoscaler#getMetricName <em>Metric Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Metric Name</em>' attribute.
	 * @see #getMetricName()
	 * @generated
	 */
	void setMetricName(String value);

} // Autoscaler
