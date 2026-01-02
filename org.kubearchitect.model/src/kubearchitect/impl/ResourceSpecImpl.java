/**
 */
package kubearchitect.impl;

import kubearchitect.KubearchitectPackage;
import kubearchitect.ResourceSpec;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Resource Spec</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.impl.ResourceSpecImpl#getCpuRequest <em>Cpu Request</em>}</li>
 *   <li>{@link kubearchitect.impl.ResourceSpecImpl#getMemoryRequest <em>Memory Request</em>}</li>
 *   <li>{@link kubearchitect.impl.ResourceSpecImpl#getCpuLimit <em>Cpu Limit</em>}</li>
 *   <li>{@link kubearchitect.impl.ResourceSpecImpl#getMemoryLimit <em>Memory Limit</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResourceSpecImpl extends MinimalEObjectImpl.Container implements ResourceSpec {
	/**
	 * The default value of the '{@link #getCpuRequest() <em>Cpu Request</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCpuRequest()
	 * @generated
	 * @ordered
	 */
	protected static final String CPU_REQUEST_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCpuRequest() <em>Cpu Request</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCpuRequest()
	 * @generated
	 * @ordered
	 */
	protected String cpuRequest = CPU_REQUEST_EDEFAULT;

	/**
	 * The default value of the '{@link #getMemoryRequest() <em>Memory Request</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMemoryRequest()
	 * @generated
	 * @ordered
	 */
	protected static final String MEMORY_REQUEST_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMemoryRequest() <em>Memory Request</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMemoryRequest()
	 * @generated
	 * @ordered
	 */
	protected String memoryRequest = MEMORY_REQUEST_EDEFAULT;

	/**
	 * The default value of the '{@link #getCpuLimit() <em>Cpu Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCpuLimit()
	 * @generated
	 * @ordered
	 */
	protected static final String CPU_LIMIT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCpuLimit() <em>Cpu Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCpuLimit()
	 * @generated
	 * @ordered
	 */
	protected String cpuLimit = CPU_LIMIT_EDEFAULT;

	/**
	 * The default value of the '{@link #getMemoryLimit() <em>Memory Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMemoryLimit()
	 * @generated
	 * @ordered
	 */
	protected static final String MEMORY_LIMIT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMemoryLimit() <em>Memory Limit</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMemoryLimit()
	 * @generated
	 * @ordered
	 */
	protected String memoryLimit = MEMORY_LIMIT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResourceSpecImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return KubearchitectPackage.Literals.RESOURCE_SPEC;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCpuRequest() {
		return cpuRequest;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCpuRequest(String newCpuRequest) {
		String oldCpuRequest = cpuRequest;
		cpuRequest = newCpuRequest;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.RESOURCE_SPEC__CPU_REQUEST, oldCpuRequest, cpuRequest));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMemoryRequest() {
		return memoryRequest;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMemoryRequest(String newMemoryRequest) {
		String oldMemoryRequest = memoryRequest;
		memoryRequest = newMemoryRequest;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.RESOURCE_SPEC__MEMORY_REQUEST, oldMemoryRequest, memoryRequest));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCpuLimit() {
		return cpuLimit;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCpuLimit(String newCpuLimit) {
		String oldCpuLimit = cpuLimit;
		cpuLimit = newCpuLimit;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.RESOURCE_SPEC__CPU_LIMIT, oldCpuLimit, cpuLimit));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMemoryLimit() {
		return memoryLimit;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMemoryLimit(String newMemoryLimit) {
		String oldMemoryLimit = memoryLimit;
		memoryLimit = newMemoryLimit;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.RESOURCE_SPEC__MEMORY_LIMIT, oldMemoryLimit, memoryLimit));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case KubearchitectPackage.RESOURCE_SPEC__CPU_REQUEST:
				return getCpuRequest();
			case KubearchitectPackage.RESOURCE_SPEC__MEMORY_REQUEST:
				return getMemoryRequest();
			case KubearchitectPackage.RESOURCE_SPEC__CPU_LIMIT:
				return getCpuLimit();
			case KubearchitectPackage.RESOURCE_SPEC__MEMORY_LIMIT:
				return getMemoryLimit();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case KubearchitectPackage.RESOURCE_SPEC__CPU_REQUEST:
				setCpuRequest((String)newValue);
				return;
			case KubearchitectPackage.RESOURCE_SPEC__MEMORY_REQUEST:
				setMemoryRequest((String)newValue);
				return;
			case KubearchitectPackage.RESOURCE_SPEC__CPU_LIMIT:
				setCpuLimit((String)newValue);
				return;
			case KubearchitectPackage.RESOURCE_SPEC__MEMORY_LIMIT:
				setMemoryLimit((String)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case KubearchitectPackage.RESOURCE_SPEC__CPU_REQUEST:
				setCpuRequest(CPU_REQUEST_EDEFAULT);
				return;
			case KubearchitectPackage.RESOURCE_SPEC__MEMORY_REQUEST:
				setMemoryRequest(MEMORY_REQUEST_EDEFAULT);
				return;
			case KubearchitectPackage.RESOURCE_SPEC__CPU_LIMIT:
				setCpuLimit(CPU_LIMIT_EDEFAULT);
				return;
			case KubearchitectPackage.RESOURCE_SPEC__MEMORY_LIMIT:
				setMemoryLimit(MEMORY_LIMIT_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case KubearchitectPackage.RESOURCE_SPEC__CPU_REQUEST:
				return CPU_REQUEST_EDEFAULT == null ? cpuRequest != null : !CPU_REQUEST_EDEFAULT.equals(cpuRequest);
			case KubearchitectPackage.RESOURCE_SPEC__MEMORY_REQUEST:
				return MEMORY_REQUEST_EDEFAULT == null ? memoryRequest != null : !MEMORY_REQUEST_EDEFAULT.equals(memoryRequest);
			case KubearchitectPackage.RESOURCE_SPEC__CPU_LIMIT:
				return CPU_LIMIT_EDEFAULT == null ? cpuLimit != null : !CPU_LIMIT_EDEFAULT.equals(cpuLimit);
			case KubearchitectPackage.RESOURCE_SPEC__MEMORY_LIMIT:
				return MEMORY_LIMIT_EDEFAULT == null ? memoryLimit != null : !MEMORY_LIMIT_EDEFAULT.equals(memoryLimit);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (cpuRequest: ");
		result.append(cpuRequest);
		result.append(", memoryRequest: ");
		result.append(memoryRequest);
		result.append(", cpuLimit: ");
		result.append(cpuLimit);
		result.append(", memoryLimit: ");
		result.append(memoryLimit);
		result.append(')');
		return result.toString();
	}

} //ResourceSpecImpl
