/**
 */
package kubearchitect;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Probe Spec</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.ProbeSpec#getHttpPath <em>Http Path</em>}</li>
 *   <li>{@link kubearchitect.ProbeSpec#getHttpPort <em>Http Port</em>}</li>
 *   <li>{@link kubearchitect.ProbeSpec#getInitialDelaySeconds <em>Initial Delay Seconds</em>}</li>
 *   <li>{@link kubearchitect.ProbeSpec#getPeriodSeconds <em>Period Seconds</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getProbeSpec()
 * @model
 * @generated
 */
public interface ProbeSpec extends EObject {
	/**
	 * Returns the value of the '<em><b>Http Path</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Http Path</em>' attribute.
	 * @see #setHttpPath(String)
	 * @see kubearchitect.KubearchitectPackage#getProbeSpec_HttpPath()
	 * @model
	 * @generated
	 */
	String getHttpPath();

	/**
	 * Sets the value of the '{@link kubearchitect.ProbeSpec#getHttpPath <em>Http Path</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Http Path</em>' attribute.
	 * @see #getHttpPath()
	 * @generated
	 */
	void setHttpPath(String value);

	/**
	 * Returns the value of the '<em><b>Http Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Http Port</em>' attribute.
	 * @see #setHttpPort(int)
	 * @see kubearchitect.KubearchitectPackage#getProbeSpec_HttpPort()
	 * @model
	 * @generated
	 */
	int getHttpPort();

	/**
	 * Sets the value of the '{@link kubearchitect.ProbeSpec#getHttpPort <em>Http Port</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Http Port</em>' attribute.
	 * @see #getHttpPort()
	 * @generated
	 */
	void setHttpPort(int value);

	/**
	 * Returns the value of the '<em><b>Initial Delay Seconds</b></em>' attribute.
	 * The default value is <code>"10"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Initial Delay Seconds</em>' attribute.
	 * @see #setInitialDelaySeconds(int)
	 * @see kubearchitect.KubearchitectPackage#getProbeSpec_InitialDelaySeconds()
	 * @model default="10"
	 * @generated
	 */
	int getInitialDelaySeconds();

	/**
	 * Sets the value of the '{@link kubearchitect.ProbeSpec#getInitialDelaySeconds <em>Initial Delay Seconds</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Initial Delay Seconds</em>' attribute.
	 * @see #getInitialDelaySeconds()
	 * @generated
	 */
	void setInitialDelaySeconds(int value);

	/**
	 * Returns the value of the '<em><b>Period Seconds</b></em>' attribute.
	 * The default value is <code>"10"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Period Seconds</em>' attribute.
	 * @see #setPeriodSeconds(int)
	 * @see kubearchitect.KubearchitectPackage#getProbeSpec_PeriodSeconds()
	 * @model default="10"
	 * @generated
	 */
	int getPeriodSeconds();

	/**
	 * Sets the value of the '{@link kubearchitect.ProbeSpec#getPeriodSeconds <em>Period Seconds</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Period Seconds</em>' attribute.
	 * @see #getPeriodSeconds()
	 * @generated
	 */
	void setPeriodSeconds(int value);

} // ProbeSpec
