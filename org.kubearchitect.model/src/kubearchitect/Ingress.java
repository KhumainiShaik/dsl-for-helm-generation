/**
 */
package kubearchitect;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Ingress</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.Ingress#getName <em>Name</em>}</li>
 *   <li>{@link kubearchitect.Ingress#getHost <em>Host</em>}</li>
 *   <li>{@link kubearchitect.Ingress#isTls <em>Tls</em>}</li>
 *   <li>{@link kubearchitect.Ingress#getRules <em>Rules</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getIngress()
 * @model
 * @generated
 */
public interface Ingress extends EObject {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see kubearchitect.KubearchitectPackage#getIngress_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link kubearchitect.Ingress#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Host</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Host</em>' attribute.
	 * @see #setHost(String)
	 * @see kubearchitect.KubearchitectPackage#getIngress_Host()
	 * @model
	 * @generated
	 */
	String getHost();

	/**
	 * Sets the value of the '{@link kubearchitect.Ingress#getHost <em>Host</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Host</em>' attribute.
	 * @see #getHost()
	 * @generated
	 */
	void setHost(String value);

	/**
	 * Returns the value of the '<em><b>Tls</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Tls</em>' attribute.
	 * @see #setTls(boolean)
	 * @see kubearchitect.KubearchitectPackage#getIngress_Tls()
	 * @model default="false"
	 * @generated
	 */
	boolean isTls();

	/**
	 * Sets the value of the '{@link kubearchitect.Ingress#isTls <em>Tls</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Tls</em>' attribute.
	 * @see #isTls()
	 * @generated
	 */
	void setTls(boolean value);

	/**
	 * Returns the value of the '<em><b>Rules</b></em>' containment reference list.
	 * The list contents are of type {@link kubearchitect.IngressRule}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rules</em>' containment reference list.
	 * @see kubearchitect.KubearchitectPackage#getIngress_Rules()
	 * @model containment="true"
	 * @generated
	 */
	EList<IngressRule> getRules();

} // Ingress
