/**
 */
package kubearchitect.impl;

import kubearchitect.KubearchitectPackage;
import kubearchitect.ProbeSpec;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Probe Spec</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.impl.ProbeSpecImpl#getHttpPath <em>Http Path</em>}</li>
 *   <li>{@link kubearchitect.impl.ProbeSpecImpl#getHttpPort <em>Http Port</em>}</li>
 *   <li>{@link kubearchitect.impl.ProbeSpecImpl#getInitialDelaySeconds <em>Initial Delay Seconds</em>}</li>
 *   <li>{@link kubearchitect.impl.ProbeSpecImpl#getPeriodSeconds <em>Period Seconds</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ProbeSpecImpl extends MinimalEObjectImpl.Container implements ProbeSpec {
	/**
	 * The default value of the '{@link #getHttpPath() <em>Http Path</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHttpPath()
	 * @generated
	 * @ordered
	 */
	protected static final String HTTP_PATH_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getHttpPath() <em>Http Path</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHttpPath()
	 * @generated
	 * @ordered
	 */
	protected String httpPath = HTTP_PATH_EDEFAULT;

	/**
	 * The default value of the '{@link #getHttpPort() <em>Http Port</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHttpPort()
	 * @generated
	 * @ordered
	 */
	protected static final int HTTP_PORT_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getHttpPort() <em>Http Port</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHttpPort()
	 * @generated
	 * @ordered
	 */
	protected int httpPort = HTTP_PORT_EDEFAULT;

	/**
	 * The default value of the '{@link #getInitialDelaySeconds() <em>Initial Delay Seconds</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInitialDelaySeconds()
	 * @generated
	 * @ordered
	 */
	protected static final int INITIAL_DELAY_SECONDS_EDEFAULT = 10;

	/**
	 * The cached value of the '{@link #getInitialDelaySeconds() <em>Initial Delay Seconds</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getInitialDelaySeconds()
	 * @generated
	 * @ordered
	 */
	protected int initialDelaySeconds = INITIAL_DELAY_SECONDS_EDEFAULT;

	/**
	 * The default value of the '{@link #getPeriodSeconds() <em>Period Seconds</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPeriodSeconds()
	 * @generated
	 * @ordered
	 */
	protected static final int PERIOD_SECONDS_EDEFAULT = 10;

	/**
	 * The cached value of the '{@link #getPeriodSeconds() <em>Period Seconds</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPeriodSeconds()
	 * @generated
	 * @ordered
	 */
	protected int periodSeconds = PERIOD_SECONDS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ProbeSpecImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return KubearchitectPackage.Literals.PROBE_SPEC;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getHttpPath() {
		return httpPath;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHttpPath(String newHttpPath) {
		String oldHttpPath = httpPath;
		httpPath = newHttpPath;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.PROBE_SPEC__HTTP_PATH, oldHttpPath, httpPath));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getHttpPort() {
		return httpPort;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHttpPort(int newHttpPort) {
		int oldHttpPort = httpPort;
		httpPort = newHttpPort;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.PROBE_SPEC__HTTP_PORT, oldHttpPort, httpPort));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getInitialDelaySeconds() {
		return initialDelaySeconds;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setInitialDelaySeconds(int newInitialDelaySeconds) {
		int oldInitialDelaySeconds = initialDelaySeconds;
		initialDelaySeconds = newInitialDelaySeconds;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.PROBE_SPEC__INITIAL_DELAY_SECONDS, oldInitialDelaySeconds, initialDelaySeconds));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getPeriodSeconds() {
		return periodSeconds;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPeriodSeconds(int newPeriodSeconds) {
		int oldPeriodSeconds = periodSeconds;
		periodSeconds = newPeriodSeconds;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.PROBE_SPEC__PERIOD_SECONDS, oldPeriodSeconds, periodSeconds));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case KubearchitectPackage.PROBE_SPEC__HTTP_PATH:
				return getHttpPath();
			case KubearchitectPackage.PROBE_SPEC__HTTP_PORT:
				return getHttpPort();
			case KubearchitectPackage.PROBE_SPEC__INITIAL_DELAY_SECONDS:
				return getInitialDelaySeconds();
			case KubearchitectPackage.PROBE_SPEC__PERIOD_SECONDS:
				return getPeriodSeconds();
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
			case KubearchitectPackage.PROBE_SPEC__HTTP_PATH:
				setHttpPath((String)newValue);
				return;
			case KubearchitectPackage.PROBE_SPEC__HTTP_PORT:
				setHttpPort((Integer)newValue);
				return;
			case KubearchitectPackage.PROBE_SPEC__INITIAL_DELAY_SECONDS:
				setInitialDelaySeconds((Integer)newValue);
				return;
			case KubearchitectPackage.PROBE_SPEC__PERIOD_SECONDS:
				setPeriodSeconds((Integer)newValue);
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
			case KubearchitectPackage.PROBE_SPEC__HTTP_PATH:
				setHttpPath(HTTP_PATH_EDEFAULT);
				return;
			case KubearchitectPackage.PROBE_SPEC__HTTP_PORT:
				setHttpPort(HTTP_PORT_EDEFAULT);
				return;
			case KubearchitectPackage.PROBE_SPEC__INITIAL_DELAY_SECONDS:
				setInitialDelaySeconds(INITIAL_DELAY_SECONDS_EDEFAULT);
				return;
			case KubearchitectPackage.PROBE_SPEC__PERIOD_SECONDS:
				setPeriodSeconds(PERIOD_SECONDS_EDEFAULT);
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
			case KubearchitectPackage.PROBE_SPEC__HTTP_PATH:
				return HTTP_PATH_EDEFAULT == null ? httpPath != null : !HTTP_PATH_EDEFAULT.equals(httpPath);
			case KubearchitectPackage.PROBE_SPEC__HTTP_PORT:
				return httpPort != HTTP_PORT_EDEFAULT;
			case KubearchitectPackage.PROBE_SPEC__INITIAL_DELAY_SECONDS:
				return initialDelaySeconds != INITIAL_DELAY_SECONDS_EDEFAULT;
			case KubearchitectPackage.PROBE_SPEC__PERIOD_SECONDS:
				return periodSeconds != PERIOD_SECONDS_EDEFAULT;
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
		result.append(" (httpPath: ");
		result.append(httpPath);
		result.append(", httpPort: ");
		result.append(httpPort);
		result.append(", initialDelaySeconds: ");
		result.append(initialDelaySeconds);
		result.append(", periodSeconds: ");
		result.append(periodSeconds);
		result.append(')');
		return result.toString();
	}

} //ProbeSpecImpl
