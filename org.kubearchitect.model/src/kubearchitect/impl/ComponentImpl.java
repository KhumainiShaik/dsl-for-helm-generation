/**
 */
package kubearchitect.impl;

import java.util.Collection;

import kubearchitect.Autoscaler;
import kubearchitect.Component;
import kubearchitect.EnvVar;
import kubearchitect.KubearchitectPackage;
import kubearchitect.Port;
import kubearchitect.Service;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Component</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.impl.ComponentImpl#getName <em>Name</em>}</li>
 *   <li>{@link kubearchitect.impl.ComponentImpl#getReplicas <em>Replicas</em>}</li>
 *   <li>{@link kubearchitect.impl.ComponentImpl#getPorts <em>Ports</em>}</li>
 *   <li>{@link kubearchitect.impl.ComponentImpl#getEnv <em>Env</em>}</li>
 *   <li>{@link kubearchitect.impl.ComponentImpl#getServices <em>Services</em>}</li>
 *   <li>{@link kubearchitect.impl.ComponentImpl#getAutoscaler <em>Autoscaler</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ComponentImpl extends MinimalEObjectImpl.Container implements Component {
	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getReplicas() <em>Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReplicas()
	 * @generated
	 * @ordered
	 */
	protected static final int REPLICAS_EDEFAULT = 1;

	/**
	 * The cached value of the '{@link #getReplicas() <em>Replicas</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReplicas()
	 * @generated
	 * @ordered
	 */
	protected int replicas = REPLICAS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getPorts() <em>Ports</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPorts()
	 * @generated
	 * @ordered
	 */
	protected EList<Port> ports;

	/**
	 * The cached value of the '{@link #getEnv() <em>Env</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnv()
	 * @generated
	 * @ordered
	 */
	protected EList<EnvVar> env;

	/**
	 * The cached value of the '{@link #getServices() <em>Services</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getServices()
	 * @generated
	 * @ordered
	 */
	protected EList<Service> services;

	/**
	 * The cached value of the '{@link #getAutoscaler() <em>Autoscaler</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAutoscaler()
	 * @generated
	 * @ordered
	 */
	protected Autoscaler autoscaler;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ComponentImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return KubearchitectPackage.Literals.COMPONENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.COMPONENT__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getReplicas() {
		return replicas;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setReplicas(int newReplicas) {
		int oldReplicas = replicas;
		replicas = newReplicas;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.COMPONENT__REPLICAS, oldReplicas, replicas));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Port> getPorts() {
		if (ports == null) {
			ports = new EObjectContainmentEList<Port>(Port.class, this, KubearchitectPackage.COMPONENT__PORTS);
		}
		return ports;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<EnvVar> getEnv() {
		if (env == null) {
			env = new EObjectContainmentEList<EnvVar>(EnvVar.class, this, KubearchitectPackage.COMPONENT__ENV);
		}
		return env;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Service> getServices() {
		if (services == null) {
			services = new EObjectContainmentEList<Service>(Service.class, this, KubearchitectPackage.COMPONENT__SERVICES);
		}
		return services;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Autoscaler getAutoscaler() {
		return autoscaler;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetAutoscaler(Autoscaler newAutoscaler, NotificationChain msgs) {
		Autoscaler oldAutoscaler = autoscaler;
		autoscaler = newAutoscaler;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, KubearchitectPackage.COMPONENT__AUTOSCALER, oldAutoscaler, newAutoscaler);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAutoscaler(Autoscaler newAutoscaler) {
		if (newAutoscaler != autoscaler) {
			NotificationChain msgs = null;
			if (autoscaler != null)
				msgs = ((InternalEObject)autoscaler).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - KubearchitectPackage.COMPONENT__AUTOSCALER, null, msgs);
			if (newAutoscaler != null)
				msgs = ((InternalEObject)newAutoscaler).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - KubearchitectPackage.COMPONENT__AUTOSCALER, null, msgs);
			msgs = basicSetAutoscaler(newAutoscaler, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.COMPONENT__AUTOSCALER, newAutoscaler, newAutoscaler));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case KubearchitectPackage.COMPONENT__PORTS:
				return ((InternalEList<?>)getPorts()).basicRemove(otherEnd, msgs);
			case KubearchitectPackage.COMPONENT__ENV:
				return ((InternalEList<?>)getEnv()).basicRemove(otherEnd, msgs);
			case KubearchitectPackage.COMPONENT__SERVICES:
				return ((InternalEList<?>)getServices()).basicRemove(otherEnd, msgs);
			case KubearchitectPackage.COMPONENT__AUTOSCALER:
				return basicSetAutoscaler(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case KubearchitectPackage.COMPONENT__NAME:
				return getName();
			case KubearchitectPackage.COMPONENT__REPLICAS:
				return getReplicas();
			case KubearchitectPackage.COMPONENT__PORTS:
				return getPorts();
			case KubearchitectPackage.COMPONENT__ENV:
				return getEnv();
			case KubearchitectPackage.COMPONENT__SERVICES:
				return getServices();
			case KubearchitectPackage.COMPONENT__AUTOSCALER:
				return getAutoscaler();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case KubearchitectPackage.COMPONENT__NAME:
				setName((String)newValue);
				return;
			case KubearchitectPackage.COMPONENT__REPLICAS:
				setReplicas((Integer)newValue);
				return;
			case KubearchitectPackage.COMPONENT__PORTS:
				getPorts().clear();
				getPorts().addAll((Collection<? extends Port>)newValue);
				return;
			case KubearchitectPackage.COMPONENT__ENV:
				getEnv().clear();
				getEnv().addAll((Collection<? extends EnvVar>)newValue);
				return;
			case KubearchitectPackage.COMPONENT__SERVICES:
				getServices().clear();
				getServices().addAll((Collection<? extends Service>)newValue);
				return;
			case KubearchitectPackage.COMPONENT__AUTOSCALER:
				setAutoscaler((Autoscaler)newValue);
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
			case KubearchitectPackage.COMPONENT__NAME:
				setName(NAME_EDEFAULT);
				return;
			case KubearchitectPackage.COMPONENT__REPLICAS:
				setReplicas(REPLICAS_EDEFAULT);
				return;
			case KubearchitectPackage.COMPONENT__PORTS:
				getPorts().clear();
				return;
			case KubearchitectPackage.COMPONENT__ENV:
				getEnv().clear();
				return;
			case KubearchitectPackage.COMPONENT__SERVICES:
				getServices().clear();
				return;
			case KubearchitectPackage.COMPONENT__AUTOSCALER:
				setAutoscaler((Autoscaler)null);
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
			case KubearchitectPackage.COMPONENT__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case KubearchitectPackage.COMPONENT__REPLICAS:
				return replicas != REPLICAS_EDEFAULT;
			case KubearchitectPackage.COMPONENT__PORTS:
				return ports != null && !ports.isEmpty();
			case KubearchitectPackage.COMPONENT__ENV:
				return env != null && !env.isEmpty();
			case KubearchitectPackage.COMPONENT__SERVICES:
				return services != null && !services.isEmpty();
			case KubearchitectPackage.COMPONENT__AUTOSCALER:
				return autoscaler != null;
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
		result.append(" (name: ");
		result.append(name);
		result.append(", replicas: ");
		result.append(replicas);
		result.append(')');
		return result.toString();
	}

} //ComponentImpl
