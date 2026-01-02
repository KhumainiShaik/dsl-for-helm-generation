/**
 */
package kubearchitect.impl;

import kubearchitect.Autoscaler;
import kubearchitect.KubearchitectPackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Autoscaler</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.impl.AutoscalerImpl#getMinReplicas <em>Min Replicas</em>}</li>
 *   <li>{@link kubearchitect.impl.AutoscalerImpl#getMaxReplicas <em>Max Replicas</em>}</li>
 *   <li>{@link kubearchitect.impl.AutoscalerImpl#getMetricTarget <em>Metric Target</em>}</li>
 *   <li>{@link kubearchitect.impl.AutoscalerImpl#getMetricName <em>Metric Name</em>}</li>
 * </ul>
 *
 * @generated
 */
public class AutoscalerImpl extends MinimalEObjectImpl.Container implements Autoscaler {
	/**
	 * The default value of the '{@link #getMinReplicas() <em>Min Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinReplicas()
	 * @generated
	 * @ordered
	 */
	protected static final int MIN_REPLICAS_EDEFAULT = 1;

	/**
	 * The cached value of the '{@link #getMinReplicas() <em>Min Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinReplicas()
	 * @generated
	 * @ordered
	 */
	protected int minReplicas = MIN_REPLICAS_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaxReplicas() <em>Max Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxReplicas()
	 * @generated
	 * @ordered
	 */
	protected static final int MAX_REPLICAS_EDEFAULT = 10;

	/**
	 * The cached value of the '{@link #getMaxReplicas() <em>Max Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaxReplicas()
	 * @generated
	 * @ordered
	 */
	protected int maxReplicas = MAX_REPLICAS_EDEFAULT;

	/**
	 * The default value of the '{@link #getMetricTarget() <em>Metric Target</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetricTarget()
	 * @generated
	 * @ordered
	 */
	protected static final int METRIC_TARGET_EDEFAULT = 80;

	/**
	 * The cached value of the '{@link #getMetricTarget() <em>Metric Target</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetricTarget()
	 * @generated
	 * @ordered
	 */
	protected int metricTarget = METRIC_TARGET_EDEFAULT;

	/**
	 * The default value of the '{@link #getMetricName() <em>Metric Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetricName()
	 * @generated
	 * @ordered
	 */
	protected static final String METRIC_NAME_EDEFAULT = "cpu";

	/**
	 * The cached value of the '{@link #getMetricName() <em>Metric Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetricName()
	 * @generated
	 * @ordered
	 */
	protected String metricName = METRIC_NAME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected AutoscalerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return KubearchitectPackage.Literals.AUTOSCALER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMinReplicas() {
		return minReplicas;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMinReplicas(int newMinReplicas) {
		int oldMinReplicas = minReplicas;
		minReplicas = newMinReplicas;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.AUTOSCALER__MIN_REPLICAS, oldMinReplicas, minReplicas));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMaxReplicas() {
		return maxReplicas;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaxReplicas(int newMaxReplicas) {
		int oldMaxReplicas = maxReplicas;
		maxReplicas = newMaxReplicas;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.AUTOSCALER__MAX_REPLICAS, oldMaxReplicas, maxReplicas));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMetricTarget() {
		return metricTarget;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMetricTarget(int newMetricTarget) {
		int oldMetricTarget = metricTarget;
		metricTarget = newMetricTarget;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.AUTOSCALER__METRIC_TARGET, oldMetricTarget, metricTarget));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMetricName() {
		return metricName;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMetricName(String newMetricName) {
		String oldMetricName = metricName;
		metricName = newMetricName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.AUTOSCALER__METRIC_NAME, oldMetricName, metricName));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case KubearchitectPackage.AUTOSCALER__MIN_REPLICAS:
				return getMinReplicas();
			case KubearchitectPackage.AUTOSCALER__MAX_REPLICAS:
				return getMaxReplicas();
			case KubearchitectPackage.AUTOSCALER__METRIC_TARGET:
				return getMetricTarget();
			case KubearchitectPackage.AUTOSCALER__METRIC_NAME:
				return getMetricName();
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
			case KubearchitectPackage.AUTOSCALER__MIN_REPLICAS:
				setMinReplicas((Integer)newValue);
				return;
			case KubearchitectPackage.AUTOSCALER__MAX_REPLICAS:
				setMaxReplicas((Integer)newValue);
				return;
			case KubearchitectPackage.AUTOSCALER__METRIC_TARGET:
				setMetricTarget((Integer)newValue);
				return;
			case KubearchitectPackage.AUTOSCALER__METRIC_NAME:
				setMetricName((String)newValue);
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
			case KubearchitectPackage.AUTOSCALER__MIN_REPLICAS:
				setMinReplicas(MIN_REPLICAS_EDEFAULT);
				return;
			case KubearchitectPackage.AUTOSCALER__MAX_REPLICAS:
				setMaxReplicas(MAX_REPLICAS_EDEFAULT);
				return;
			case KubearchitectPackage.AUTOSCALER__METRIC_TARGET:
				setMetricTarget(METRIC_TARGET_EDEFAULT);
				return;
			case KubearchitectPackage.AUTOSCALER__METRIC_NAME:
				setMetricName(METRIC_NAME_EDEFAULT);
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
			case KubearchitectPackage.AUTOSCALER__MIN_REPLICAS:
				return minReplicas != MIN_REPLICAS_EDEFAULT;
			case KubearchitectPackage.AUTOSCALER__MAX_REPLICAS:
				return maxReplicas != MAX_REPLICAS_EDEFAULT;
			case KubearchitectPackage.AUTOSCALER__METRIC_TARGET:
				return metricTarget != METRIC_TARGET_EDEFAULT;
			case KubearchitectPackage.AUTOSCALER__METRIC_NAME:
				return METRIC_NAME_EDEFAULT == null ? metricName != null : !METRIC_NAME_EDEFAULT.equals(metricName);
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
		result.append(" (minReplicas: ");
		result.append(minReplicas);
		result.append(", maxReplicas: ");
		result.append(maxReplicas);
		result.append(", metricTarget: ");
		result.append(metricTarget);
		result.append(", metricName: ");
		result.append(metricName);
		result.append(')');
		return result.toString();
	}

} //AutoscalerImpl
