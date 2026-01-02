/**
 */
package kubearchitect;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Env Var</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.EnvVar#getKey <em>Key</em>}</li>
 *   <li>{@link kubearchitect.EnvVar#getValue <em>Value</em>}</li>
 *   <li>{@link kubearchitect.EnvVar#getValueFrom <em>Value From</em>}</li>
 * </ul>
 *
 * @see kubearchitect.KubearchitectPackage#getEnvVar()
 * @model
 * @generated
 */
public interface EnvVar extends EObject {
	/**
	 * Returns the value of the '<em><b>Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Key</em>' attribute.
	 * @see #setKey(String)
	 * @see kubearchitect.KubearchitectPackage#getEnvVar_Key()
	 * @model
	 * @generated
	 */
	String getKey();

	/**
	 * Sets the value of the '{@link kubearchitect.EnvVar#getKey <em>Key</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Key</em>' attribute.
	 * @see #getKey()
	 * @generated
	 */
	void setKey(String value);

	/**
	 * Returns the value of the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value</em>' attribute.
	 * @see #setValue(String)
	 * @see kubearchitect.KubearchitectPackage#getEnvVar_Value()
	 * @model
	 * @generated
	 */
	String getValue();

	/**
	 * Sets the value of the '{@link kubearchitect.EnvVar#getValue <em>Value</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value</em>' attribute.
	 * @see #getValue()
	 * @generated
	 */
	void setValue(String value);

	/**
	 * Returns the value of the '<em><b>Value From</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Value From</em>' attribute.
	 * @see #setValueFrom(String)
	 * @see kubearchitect.KubearchitectPackage#getEnvVar_ValueFrom()
	 * @model
	 * @generated
	 */
	String getValueFrom();

	/**
	 * Sets the value of the '{@link kubearchitect.EnvVar#getValueFrom <em>Value From</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Value From</em>' attribute.
	 * @see #getValueFrom()
	 * @generated
	 */
	void setValueFrom(String value);

} // EnvVar
