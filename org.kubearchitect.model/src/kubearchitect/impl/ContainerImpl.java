/**
 */
package kubearchitect.impl;

import java.util.Collection;

import kubearchitect.EnvVar;
import kubearchitect.KubearchitectPackage;
import kubearchitect.Port;
import kubearchitect.ProbeSpec;
import kubearchitect.ResourceSpec;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EDataTypeUniqueEList;
import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Container</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link kubearchitect.impl.ContainerImpl#getName <em>Name</em>}</li>
 *   <li>{@link kubearchitect.impl.ContainerImpl#getImage <em>Image</em>}</li>
 *   <li>{@link kubearchitect.impl.ContainerImpl#getCommand <em>Command</em>}</li>
 *   <li>{@link kubearchitect.impl.ContainerImpl#getArgs <em>Args</em>}</li>
 *   <li>{@link kubearchitect.impl.ContainerImpl#getPorts <em>Ports</em>}</li>
 *   <li>{@link kubearchitect.impl.ContainerImpl#getEnv <em>Env</em>}</li>
 *   <li>{@link kubearchitect.impl.ContainerImpl#getResources <em>Resources</em>}</li>
 *   <li>{@link kubearchitect.impl.ContainerImpl#getProbes <em>Probes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ContainerImpl extends MinimalEObjectImpl.Container implements kubearchitect.Container {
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
	 * The default value of the '{@link #getImage() <em>Image</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getImage()
	 * @generated
	 * @ordered
	 */
	protected static final String IMAGE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getImage() <em>Image</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getImage()
	 * @generated
	 * @ordered
	 */
	protected String image = IMAGE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getCommand() <em>Command</em>}' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCommand()
	 * @generated
	 * @ordered
	 */
	protected EList<String> command;

	/**
	 * The cached value of the '{@link #getArgs() <em>Args</em>}' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getArgs()
	 * @generated
	 * @ordered
	 */
	protected EList<String> args;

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
	 * The cached value of the '{@link #getResources() <em>Resources</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResources()
	 * @generated
	 * @ordered
	 */
	protected ResourceSpec resources;

	/**
	 * The cached value of the '{@link #getProbes() <em>Probes</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProbes()
	 * @generated
	 * @ordered
	 */
	protected ProbeSpec probes;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ContainerImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return KubearchitectPackage.Literals.CONTAINER;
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
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.CONTAINER__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getImage() {
		return image;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setImage(String newImage) {
		String oldImage = image;
		image = newImage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.CONTAINER__IMAGE, oldImage, image));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<String> getCommand() {
		if (command == null) {
			command = new EDataTypeUniqueEList<String>(String.class, this, KubearchitectPackage.CONTAINER__COMMAND);
		}
		return command;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<String> getArgs() {
		if (args == null) {
			args = new EDataTypeUniqueEList<String>(String.class, this, KubearchitectPackage.CONTAINER__ARGS);
		}
		return args;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Port> getPorts() {
		if (ports == null) {
			ports = new EObjectContainmentEList<Port>(Port.class, this, KubearchitectPackage.CONTAINER__PORTS);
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
			env = new EObjectContainmentEList<EnvVar>(EnvVar.class, this, KubearchitectPackage.CONTAINER__ENV);
		}
		return env;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceSpec getResources() {
		return resources;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetResources(ResourceSpec newResources, NotificationChain msgs) {
		ResourceSpec oldResources = resources;
		resources = newResources;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, KubearchitectPackage.CONTAINER__RESOURCES, oldResources, newResources);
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
	public void setResources(ResourceSpec newResources) {
		if (newResources != resources) {
			NotificationChain msgs = null;
			if (resources != null)
				msgs = ((InternalEObject)resources).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - KubearchitectPackage.CONTAINER__RESOURCES, null, msgs);
			if (newResources != null)
				msgs = ((InternalEObject)newResources).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - KubearchitectPackage.CONTAINER__RESOURCES, null, msgs);
			msgs = basicSetResources(newResources, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.CONTAINER__RESOURCES, newResources, newResources));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ProbeSpec getProbes() {
		return probes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetProbes(ProbeSpec newProbes, NotificationChain msgs) {
		ProbeSpec oldProbes = probes;
		probes = newProbes;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, KubearchitectPackage.CONTAINER__PROBES, oldProbes, newProbes);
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
	public void setProbes(ProbeSpec newProbes) {
		if (newProbes != probes) {
			NotificationChain msgs = null;
			if (probes != null)
				msgs = ((InternalEObject)probes).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - KubearchitectPackage.CONTAINER__PROBES, null, msgs);
			if (newProbes != null)
				msgs = ((InternalEObject)newProbes).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - KubearchitectPackage.CONTAINER__PROBES, null, msgs);
			msgs = basicSetProbes(newProbes, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, KubearchitectPackage.CONTAINER__PROBES, newProbes, newProbes));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case KubearchitectPackage.CONTAINER__PORTS:
				return ((InternalEList<?>)getPorts()).basicRemove(otherEnd, msgs);
			case KubearchitectPackage.CONTAINER__ENV:
				return ((InternalEList<?>)getEnv()).basicRemove(otherEnd, msgs);
			case KubearchitectPackage.CONTAINER__RESOURCES:
				return basicSetResources(null, msgs);
			case KubearchitectPackage.CONTAINER__PROBES:
				return basicSetProbes(null, msgs);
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
			case KubearchitectPackage.CONTAINER__NAME:
				return getName();
			case KubearchitectPackage.CONTAINER__IMAGE:
				return getImage();
			case KubearchitectPackage.CONTAINER__COMMAND:
				return getCommand();
			case KubearchitectPackage.CONTAINER__ARGS:
				return getArgs();
			case KubearchitectPackage.CONTAINER__PORTS:
				return getPorts();
			case KubearchitectPackage.CONTAINER__ENV:
				return getEnv();
			case KubearchitectPackage.CONTAINER__RESOURCES:
				return getResources();
			case KubearchitectPackage.CONTAINER__PROBES:
				return getProbes();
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
			case KubearchitectPackage.CONTAINER__NAME:
				setName((String)newValue);
				return;
			case KubearchitectPackage.CONTAINER__IMAGE:
				setImage((String)newValue);
				return;
			case KubearchitectPackage.CONTAINER__COMMAND:
				getCommand().clear();
				getCommand().addAll((Collection<? extends String>)newValue);
				return;
			case KubearchitectPackage.CONTAINER__ARGS:
				getArgs().clear();
				getArgs().addAll((Collection<? extends String>)newValue);
				return;
			case KubearchitectPackage.CONTAINER__PORTS:
				getPorts().clear();
				getPorts().addAll((Collection<? extends Port>)newValue);
				return;
			case KubearchitectPackage.CONTAINER__ENV:
				getEnv().clear();
				getEnv().addAll((Collection<? extends EnvVar>)newValue);
				return;
			case KubearchitectPackage.CONTAINER__RESOURCES:
				setResources((ResourceSpec)newValue);
				return;
			case KubearchitectPackage.CONTAINER__PROBES:
				setProbes((ProbeSpec)newValue);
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
			case KubearchitectPackage.CONTAINER__NAME:
				setName(NAME_EDEFAULT);
				return;
			case KubearchitectPackage.CONTAINER__IMAGE:
				setImage(IMAGE_EDEFAULT);
				return;
			case KubearchitectPackage.CONTAINER__COMMAND:
				getCommand().clear();
				return;
			case KubearchitectPackage.CONTAINER__ARGS:
				getArgs().clear();
				return;
			case KubearchitectPackage.CONTAINER__PORTS:
				getPorts().clear();
				return;
			case KubearchitectPackage.CONTAINER__ENV:
				getEnv().clear();
				return;
			case KubearchitectPackage.CONTAINER__RESOURCES:
				setResources((ResourceSpec)null);
				return;
			case KubearchitectPackage.CONTAINER__PROBES:
				setProbes((ProbeSpec)null);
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
			case KubearchitectPackage.CONTAINER__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case KubearchitectPackage.CONTAINER__IMAGE:
				return IMAGE_EDEFAULT == null ? image != null : !IMAGE_EDEFAULT.equals(image);
			case KubearchitectPackage.CONTAINER__COMMAND:
				return command != null && !command.isEmpty();
			case KubearchitectPackage.CONTAINER__ARGS:
				return args != null && !args.isEmpty();
			case KubearchitectPackage.CONTAINER__PORTS:
				return ports != null && !ports.isEmpty();
			case KubearchitectPackage.CONTAINER__ENV:
				return env != null && !env.isEmpty();
			case KubearchitectPackage.CONTAINER__RESOURCES:
				return resources != null;
			case KubearchitectPackage.CONTAINER__PROBES:
				return probes != null;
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
		result.append(", image: ");
		result.append(image);
		result.append(", command: ");
		result.append(command);
		result.append(", args: ");
		result.append(args);
		result.append(')');
		return result.toString();
	}

} //ContainerImpl
