/**
 */
package kubearchitect;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see kubearchitect.KubearchitectFactory
 * @model kind="package"
 * @generated
 */
public interface KubearchitectPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "kubearchitect";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.kubearchitect.org/model";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "kube";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	KubearchitectPackage eINSTANCE = kubearchitect.impl.KubearchitectPackageImpl.init();

	/**
	 * The meta object id for the '{@link kubearchitect.impl.ApplicationImpl <em>Application</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.ApplicationImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getApplication()
	 * @generated
	 */
	int APPLICATION = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int APPLICATION__NAME = 0;

	/**
	 * The feature id for the '<em><b>Namespace</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int APPLICATION__NAMESPACE = 1;

	/**
	 * The feature id for the '<em><b>Labels</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int APPLICATION__LABELS = 2;

	/**
	 * The feature id for the '<em><b>Components</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int APPLICATION__COMPONENTS = 3;

	/**
	 * The feature id for the '<em><b>Ingresses</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int APPLICATION__INGRESSES = 4;

	/**
	 * The number of structural features of the '<em>Application</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int APPLICATION_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Application</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int APPLICATION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.ComponentImpl <em>Component</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.ComponentImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getComponent()
	 * @generated
	 */
	int COMPONENT = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPONENT__NAME = 0;

	/**
	 * The feature id for the '<em><b>Replicas</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPONENT__REPLICAS = 1;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPONENT__PORTS = 2;

	/**
	 * The feature id for the '<em><b>Env</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPONENT__ENV = 3;

	/**
	 * The feature id for the '<em><b>Services</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPONENT__SERVICES = 4;

	/**
	 * The feature id for the '<em><b>Autoscaler</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPONENT__AUTOSCALER = 5;

	/**
	 * The number of structural features of the '<em>Component</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPONENT_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Component</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPONENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.DeploymentComponentImpl <em>Deployment Component</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.DeploymentComponentImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getDeploymentComponent()
	 * @generated
	 */
	int DEPLOYMENT_COMPONENT = 2;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT__NAME = COMPONENT__NAME;

	/**
	 * The feature id for the '<em><b>Replicas</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT__REPLICAS = COMPONENT__REPLICAS;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT__PORTS = COMPONENT__PORTS;

	/**
	 * The feature id for the '<em><b>Env</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT__ENV = COMPONENT__ENV;

	/**
	 * The feature id for the '<em><b>Services</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT__SERVICES = COMPONENT__SERVICES;

	/**
	 * The feature id for the '<em><b>Autoscaler</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT__AUTOSCALER = COMPONENT__AUTOSCALER;

	/**
	 * The feature id for the '<em><b>Strategy</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT__STRATEGY = COMPONENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Containers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT__CONTAINERS = COMPONENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Deployment Component</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT_FEATURE_COUNT = COMPONENT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Deployment Component</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DEPLOYMENT_COMPONENT_OPERATION_COUNT = COMPONENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.StatefulComponentImpl <em>Stateful Component</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.StatefulComponentImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getStatefulComponent()
	 * @generated
	 */
	int STATEFUL_COMPONENT = 3;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__NAME = COMPONENT__NAME;

	/**
	 * The feature id for the '<em><b>Replicas</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__REPLICAS = COMPONENT__REPLICAS;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__PORTS = COMPONENT__PORTS;

	/**
	 * The feature id for the '<em><b>Env</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__ENV = COMPONENT__ENV;

	/**
	 * The feature id for the '<em><b>Services</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__SERVICES = COMPONENT__SERVICES;

	/**
	 * The feature id for the '<em><b>Autoscaler</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__AUTOSCALER = COMPONENT__AUTOSCALER;

	/**
	 * The feature id for the '<em><b>Service Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__SERVICE_NAME = COMPONENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Storage</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__STORAGE = COMPONENT_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Containers</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT__CONTAINERS = COMPONENT_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Stateful Component</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT_FEATURE_COUNT = COMPONENT_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Stateful Component</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEFUL_COMPONENT_OPERATION_COUNT = COMPONENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.ContainerImpl <em>Container</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.ContainerImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getContainer()
	 * @generated
	 */
	int CONTAINER = 4;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__NAME = 0;

	/**
	 * The feature id for the '<em><b>Image</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__IMAGE = 1;

	/**
	 * The feature id for the '<em><b>Command</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__COMMAND = 2;

	/**
	 * The feature id for the '<em><b>Args</b></em>' attribute list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__ARGS = 3;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__PORTS = 4;

	/**
	 * The feature id for the '<em><b>Env</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__ENV = 5;

	/**
	 * The feature id for the '<em><b>Resources</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__RESOURCES = 6;

	/**
	 * The feature id for the '<em><b>Probes</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER__PROBES = 7;

	/**
	 * The number of structural features of the '<em>Container</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Container</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTAINER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.ServiceImpl <em>Service</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.ServiceImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getService()
	 * @generated
	 */
	int SERVICE = 5;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE__TYPE = 1;

	/**
	 * The feature id for the '<em><b>Ports</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE__PORTS = 2;

	/**
	 * The feature id for the '<em><b>Selector</b></em>' map.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE__SELECTOR = 3;

	/**
	 * The number of structural features of the '<em>Service</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Service</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SERVICE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.IngressImpl <em>Ingress</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.IngressImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getIngress()
	 * @generated
	 */
	int INGRESS = 6;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS__NAME = 0;

	/**
	 * The feature id for the '<em><b>Host</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS__HOST = 1;

	/**
	 * The feature id for the '<em><b>Tls</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS__TLS = 2;

	/**
	 * The feature id for the '<em><b>Rules</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS__RULES = 3;

	/**
	 * The number of structural features of the '<em>Ingress</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Ingress</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.IngressRuleImpl <em>Ingress Rule</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.IngressRuleImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getIngressRule()
	 * @generated
	 */
	int INGRESS_RULE = 7;

	/**
	 * The feature id for the '<em><b>Path</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS_RULE__PATH = 0;

	/**
	 * The feature id for the '<em><b>Service Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS_RULE__SERVICE_NAME = 1;

	/**
	 * The feature id for the '<em><b>Service Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS_RULE__SERVICE_PORT = 2;

	/**
	 * The number of structural features of the '<em>Ingress Rule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS_RULE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Ingress Rule</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INGRESS_RULE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.AutoscalerImpl <em>Autoscaler</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.AutoscalerImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getAutoscaler()
	 * @generated
	 */
	int AUTOSCALER = 8;

	/**
	 * The feature id for the '<em><b>Min Replicas</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOSCALER__MIN_REPLICAS = 0;

	/**
	 * The feature id for the '<em><b>Max Replicas</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOSCALER__MAX_REPLICAS = 1;

	/**
	 * The feature id for the '<em><b>Metric Target</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOSCALER__METRIC_TARGET = 2;

	/**
	 * The feature id for the '<em><b>Metric Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOSCALER__METRIC_NAME = 3;

	/**
	 * The number of structural features of the '<em>Autoscaler</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOSCALER_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Autoscaler</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AUTOSCALER_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.StorageSpecImpl <em>Storage Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.StorageSpecImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getStorageSpec()
	 * @generated
	 */
	int STORAGE_SPEC = 9;

	/**
	 * The feature id for the '<em><b>Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORAGE_SPEC__SIZE = 0;

	/**
	 * The feature id for the '<em><b>Class Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORAGE_SPEC__CLASS_NAME = 1;

	/**
	 * The feature id for the '<em><b>Access Mode</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORAGE_SPEC__ACCESS_MODE = 2;

	/**
	 * The number of structural features of the '<em>Storage Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORAGE_SPEC_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Storage Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STORAGE_SPEC_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.ResourceSpecImpl <em>Resource Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.ResourceSpecImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getResourceSpec()
	 * @generated
	 */
	int RESOURCE_SPEC = 10;

	/**
	 * The feature id for the '<em><b>Cpu Request</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC__CPU_REQUEST = 0;

	/**
	 * The feature id for the '<em><b>Memory Request</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC__MEMORY_REQUEST = 1;

	/**
	 * The feature id for the '<em><b>Cpu Limit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC__CPU_LIMIT = 2;

	/**
	 * The feature id for the '<em><b>Memory Limit</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC__MEMORY_LIMIT = 3;

	/**
	 * The number of structural features of the '<em>Resource Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Resource Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESOURCE_SPEC_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.ProbeSpecImpl <em>Probe Spec</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.ProbeSpecImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getProbeSpec()
	 * @generated
	 */
	int PROBE_SPEC = 11;

	/**
	 * The feature id for the '<em><b>Http Path</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROBE_SPEC__HTTP_PATH = 0;

	/**
	 * The feature id for the '<em><b>Http Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROBE_SPEC__HTTP_PORT = 1;

	/**
	 * The feature id for the '<em><b>Initial Delay Seconds</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROBE_SPEC__INITIAL_DELAY_SECONDS = 2;

	/**
	 * The feature id for the '<em><b>Period Seconds</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROBE_SPEC__PERIOD_SECONDS = 3;

	/**
	 * The number of structural features of the '<em>Probe Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROBE_SPEC_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Probe Spec</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PROBE_SPEC_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.EnvVarImpl <em>Env Var</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.EnvVarImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getEnvVar()
	 * @generated
	 */
	int ENV_VAR = 12;

	/**
	 * The feature id for the '<em><b>Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENV_VAR__KEY = 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENV_VAR__VALUE = 1;

	/**
	 * The feature id for the '<em><b>Value From</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENV_VAR__VALUE_FROM = 2;

	/**
	 * The number of structural features of the '<em>Env Var</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENV_VAR_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Env Var</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENV_VAR_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.PortImpl <em>Port</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.PortImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getPort()
	 * @generated
	 */
	int PORT = 13;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__NAME = 0;

	/**
	 * The feature id for the '<em><b>Container Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__CONTAINER_PORT = 1;

	/**
	 * The feature id for the '<em><b>Service Port</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__SERVICE_PORT = 2;

	/**
	 * The feature id for the '<em><b>Protocol</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT__PROTOCOL = 3;

	/**
	 * The number of structural features of the '<em>Port</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Port</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PORT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.impl.EStringToStringMapEntryImpl <em>EString To String Map Entry</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.impl.EStringToStringMapEntryImpl
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getEStringToStringMapEntry()
	 * @generated
	 */
	int ESTRING_TO_STRING_MAP_ENTRY = 14;

	/**
	 * The feature id for the '<em><b>Key</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ESTRING_TO_STRING_MAP_ENTRY__KEY = 0;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ESTRING_TO_STRING_MAP_ENTRY__VALUE = 1;

	/**
	 * The number of structural features of the '<em>EString To String Map Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ESTRING_TO_STRING_MAP_ENTRY_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>EString To String Map Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ESTRING_TO_STRING_MAP_ENTRY_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link kubearchitect.ServiceType <em>Service Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see kubearchitect.ServiceType
	 * @see kubearchitect.impl.KubearchitectPackageImpl#getServiceType()
	 * @generated
	 */
	int SERVICE_TYPE = 15;


	/**
	 * Returns the meta object for class '{@link kubearchitect.Application <em>Application</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Application</em>'.
	 * @see kubearchitect.Application
	 * @generated
	 */
	EClass getApplication();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Application#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see kubearchitect.Application#getName()
	 * @see #getApplication()
	 * @generated
	 */
	EAttribute getApplication_Name();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Application#getNamespace <em>Namespace</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Namespace</em>'.
	 * @see kubearchitect.Application#getNamespace()
	 * @see #getApplication()
	 * @generated
	 */
	EAttribute getApplication_Namespace();

	/**
	 * Returns the meta object for the map '{@link kubearchitect.Application#getLabels <em>Labels</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the map '<em>Labels</em>'.
	 * @see kubearchitect.Application#getLabels()
	 * @see #getApplication()
	 * @generated
	 */
	EReference getApplication_Labels();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Application#getComponents <em>Components</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Components</em>'.
	 * @see kubearchitect.Application#getComponents()
	 * @see #getApplication()
	 * @generated
	 */
	EReference getApplication_Components();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Application#getIngresses <em>Ingresses</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ingresses</em>'.
	 * @see kubearchitect.Application#getIngresses()
	 * @see #getApplication()
	 * @generated
	 */
	EReference getApplication_Ingresses();

	/**
	 * Returns the meta object for class '{@link kubearchitect.Component <em>Component</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Component</em>'.
	 * @see kubearchitect.Component
	 * @generated
	 */
	EClass getComponent();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Component#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see kubearchitect.Component#getName()
	 * @see #getComponent()
	 * @generated
	 */
	EAttribute getComponent_Name();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Component#getReplicas <em>Replicas</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Replicas</em>'.
	 * @see kubearchitect.Component#getReplicas()
	 * @see #getComponent()
	 * @generated
	 */
	EAttribute getComponent_Replicas();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Component#getPorts <em>Ports</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ports</em>'.
	 * @see kubearchitect.Component#getPorts()
	 * @see #getComponent()
	 * @generated
	 */
	EReference getComponent_Ports();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Component#getEnv <em>Env</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Env</em>'.
	 * @see kubearchitect.Component#getEnv()
	 * @see #getComponent()
	 * @generated
	 */
	EReference getComponent_Env();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Component#getServices <em>Services</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Services</em>'.
	 * @see kubearchitect.Component#getServices()
	 * @see #getComponent()
	 * @generated
	 */
	EReference getComponent_Services();

	/**
	 * Returns the meta object for the containment reference '{@link kubearchitect.Component#getAutoscaler <em>Autoscaler</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Autoscaler</em>'.
	 * @see kubearchitect.Component#getAutoscaler()
	 * @see #getComponent()
	 * @generated
	 */
	EReference getComponent_Autoscaler();

	/**
	 * Returns the meta object for class '{@link kubearchitect.DeploymentComponent <em>Deployment Component</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Deployment Component</em>'.
	 * @see kubearchitect.DeploymentComponent
	 * @generated
	 */
	EClass getDeploymentComponent();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.DeploymentComponent#getStrategy <em>Strategy</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Strategy</em>'.
	 * @see kubearchitect.DeploymentComponent#getStrategy()
	 * @see #getDeploymentComponent()
	 * @generated
	 */
	EAttribute getDeploymentComponent_Strategy();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.DeploymentComponent#getContainers <em>Containers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Containers</em>'.
	 * @see kubearchitect.DeploymentComponent#getContainers()
	 * @see #getDeploymentComponent()
	 * @generated
	 */
	EReference getDeploymentComponent_Containers();

	/**
	 * Returns the meta object for class '{@link kubearchitect.StatefulComponent <em>Stateful Component</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Stateful Component</em>'.
	 * @see kubearchitect.StatefulComponent
	 * @generated
	 */
	EClass getStatefulComponent();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.StatefulComponent#getServiceName <em>Service Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Service Name</em>'.
	 * @see kubearchitect.StatefulComponent#getServiceName()
	 * @see #getStatefulComponent()
	 * @generated
	 */
	EAttribute getStatefulComponent_ServiceName();

	/**
	 * Returns the meta object for the containment reference '{@link kubearchitect.StatefulComponent#getStorage <em>Storage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Storage</em>'.
	 * @see kubearchitect.StatefulComponent#getStorage()
	 * @see #getStatefulComponent()
	 * @generated
	 */
	EReference getStatefulComponent_Storage();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.StatefulComponent#getContainers <em>Containers</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Containers</em>'.
	 * @see kubearchitect.StatefulComponent#getContainers()
	 * @see #getStatefulComponent()
	 * @generated
	 */
	EReference getStatefulComponent_Containers();

	/**
	 * Returns the meta object for class '{@link kubearchitect.Container <em>Container</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Container</em>'.
	 * @see kubearchitect.Container
	 * @generated
	 */
	EClass getContainer();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Container#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see kubearchitect.Container#getName()
	 * @see #getContainer()
	 * @generated
	 */
	EAttribute getContainer_Name();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Container#getImage <em>Image</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Image</em>'.
	 * @see kubearchitect.Container#getImage()
	 * @see #getContainer()
	 * @generated
	 */
	EAttribute getContainer_Image();

	/**
	 * Returns the meta object for the attribute list '{@link kubearchitect.Container#getCommand <em>Command</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Command</em>'.
	 * @see kubearchitect.Container#getCommand()
	 * @see #getContainer()
	 * @generated
	 */
	EAttribute getContainer_Command();

	/**
	 * Returns the meta object for the attribute list '{@link kubearchitect.Container#getArgs <em>Args</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute list '<em>Args</em>'.
	 * @see kubearchitect.Container#getArgs()
	 * @see #getContainer()
	 * @generated
	 */
	EAttribute getContainer_Args();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Container#getPorts <em>Ports</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ports</em>'.
	 * @see kubearchitect.Container#getPorts()
	 * @see #getContainer()
	 * @generated
	 */
	EReference getContainer_Ports();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Container#getEnv <em>Env</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Env</em>'.
	 * @see kubearchitect.Container#getEnv()
	 * @see #getContainer()
	 * @generated
	 */
	EReference getContainer_Env();

	/**
	 * Returns the meta object for the containment reference '{@link kubearchitect.Container#getResources <em>Resources</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Resources</em>'.
	 * @see kubearchitect.Container#getResources()
	 * @see #getContainer()
	 * @generated
	 */
	EReference getContainer_Resources();

	/**
	 * Returns the meta object for the containment reference '{@link kubearchitect.Container#getProbes <em>Probes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Probes</em>'.
	 * @see kubearchitect.Container#getProbes()
	 * @see #getContainer()
	 * @generated
	 */
	EReference getContainer_Probes();

	/**
	 * Returns the meta object for class '{@link kubearchitect.Service <em>Service</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Service</em>'.
	 * @see kubearchitect.Service
	 * @generated
	 */
	EClass getService();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Service#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see kubearchitect.Service#getName()
	 * @see #getService()
	 * @generated
	 */
	EAttribute getService_Name();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Service#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see kubearchitect.Service#getType()
	 * @see #getService()
	 * @generated
	 */
	EAttribute getService_Type();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Service#getPorts <em>Ports</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Ports</em>'.
	 * @see kubearchitect.Service#getPorts()
	 * @see #getService()
	 * @generated
	 */
	EReference getService_Ports();

	/**
	 * Returns the meta object for the map '{@link kubearchitect.Service#getSelector <em>Selector</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the map '<em>Selector</em>'.
	 * @see kubearchitect.Service#getSelector()
	 * @see #getService()
	 * @generated
	 */
	EReference getService_Selector();

	/**
	 * Returns the meta object for class '{@link kubearchitect.Ingress <em>Ingress</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Ingress</em>'.
	 * @see kubearchitect.Ingress
	 * @generated
	 */
	EClass getIngress();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Ingress#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see kubearchitect.Ingress#getName()
	 * @see #getIngress()
	 * @generated
	 */
	EAttribute getIngress_Name();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Ingress#getHost <em>Host</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Host</em>'.
	 * @see kubearchitect.Ingress#getHost()
	 * @see #getIngress()
	 * @generated
	 */
	EAttribute getIngress_Host();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Ingress#isTls <em>Tls</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Tls</em>'.
	 * @see kubearchitect.Ingress#isTls()
	 * @see #getIngress()
	 * @generated
	 */
	EAttribute getIngress_Tls();

	/**
	 * Returns the meta object for the containment reference list '{@link kubearchitect.Ingress#getRules <em>Rules</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Rules</em>'.
	 * @see kubearchitect.Ingress#getRules()
	 * @see #getIngress()
	 * @generated
	 */
	EReference getIngress_Rules();

	/**
	 * Returns the meta object for class '{@link kubearchitect.IngressRule <em>Ingress Rule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Ingress Rule</em>'.
	 * @see kubearchitect.IngressRule
	 * @generated
	 */
	EClass getIngressRule();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.IngressRule#getPath <em>Path</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Path</em>'.
	 * @see kubearchitect.IngressRule#getPath()
	 * @see #getIngressRule()
	 * @generated
	 */
	EAttribute getIngressRule_Path();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.IngressRule#getServiceName <em>Service Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Service Name</em>'.
	 * @see kubearchitect.IngressRule#getServiceName()
	 * @see #getIngressRule()
	 * @generated
	 */
	EAttribute getIngressRule_ServiceName();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.IngressRule#getServicePort <em>Service Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Service Port</em>'.
	 * @see kubearchitect.IngressRule#getServicePort()
	 * @see #getIngressRule()
	 * @generated
	 */
	EAttribute getIngressRule_ServicePort();

	/**
	 * Returns the meta object for class '{@link kubearchitect.Autoscaler <em>Autoscaler</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Autoscaler</em>'.
	 * @see kubearchitect.Autoscaler
	 * @generated
	 */
	EClass getAutoscaler();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Autoscaler#getMinReplicas <em>Min Replicas</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min Replicas</em>'.
	 * @see kubearchitect.Autoscaler#getMinReplicas()
	 * @see #getAutoscaler()
	 * @generated
	 */
	EAttribute getAutoscaler_MinReplicas();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Autoscaler#getMaxReplicas <em>Max Replicas</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max Replicas</em>'.
	 * @see kubearchitect.Autoscaler#getMaxReplicas()
	 * @see #getAutoscaler()
	 * @generated
	 */
	EAttribute getAutoscaler_MaxReplicas();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Autoscaler#getMetricTarget <em>Metric Target</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Metric Target</em>'.
	 * @see kubearchitect.Autoscaler#getMetricTarget()
	 * @see #getAutoscaler()
	 * @generated
	 */
	EAttribute getAutoscaler_MetricTarget();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Autoscaler#getMetricName <em>Metric Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Metric Name</em>'.
	 * @see kubearchitect.Autoscaler#getMetricName()
	 * @see #getAutoscaler()
	 * @generated
	 */
	EAttribute getAutoscaler_MetricName();

	/**
	 * Returns the meta object for class '{@link kubearchitect.StorageSpec <em>Storage Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Storage Spec</em>'.
	 * @see kubearchitect.StorageSpec
	 * @generated
	 */
	EClass getStorageSpec();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.StorageSpec#getSize <em>Size</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Size</em>'.
	 * @see kubearchitect.StorageSpec#getSize()
	 * @see #getStorageSpec()
	 * @generated
	 */
	EAttribute getStorageSpec_Size();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.StorageSpec#getClassName <em>Class Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Class Name</em>'.
	 * @see kubearchitect.StorageSpec#getClassName()
	 * @see #getStorageSpec()
	 * @generated
	 */
	EAttribute getStorageSpec_ClassName();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.StorageSpec#getAccessMode <em>Access Mode</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Access Mode</em>'.
	 * @see kubearchitect.StorageSpec#getAccessMode()
	 * @see #getStorageSpec()
	 * @generated
	 */
	EAttribute getStorageSpec_AccessMode();

	/**
	 * Returns the meta object for class '{@link kubearchitect.ResourceSpec <em>Resource Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Resource Spec</em>'.
	 * @see kubearchitect.ResourceSpec
	 * @generated
	 */
	EClass getResourceSpec();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.ResourceSpec#getCpuRequest <em>Cpu Request</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cpu Request</em>'.
	 * @see kubearchitect.ResourceSpec#getCpuRequest()
	 * @see #getResourceSpec()
	 * @generated
	 */
	EAttribute getResourceSpec_CpuRequest();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.ResourceSpec#getMemoryRequest <em>Memory Request</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Memory Request</em>'.
	 * @see kubearchitect.ResourceSpec#getMemoryRequest()
	 * @see #getResourceSpec()
	 * @generated
	 */
	EAttribute getResourceSpec_MemoryRequest();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.ResourceSpec#getCpuLimit <em>Cpu Limit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cpu Limit</em>'.
	 * @see kubearchitect.ResourceSpec#getCpuLimit()
	 * @see #getResourceSpec()
	 * @generated
	 */
	EAttribute getResourceSpec_CpuLimit();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.ResourceSpec#getMemoryLimit <em>Memory Limit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Memory Limit</em>'.
	 * @see kubearchitect.ResourceSpec#getMemoryLimit()
	 * @see #getResourceSpec()
	 * @generated
	 */
	EAttribute getResourceSpec_MemoryLimit();

	/**
	 * Returns the meta object for class '{@link kubearchitect.ProbeSpec <em>Probe Spec</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Probe Spec</em>'.
	 * @see kubearchitect.ProbeSpec
	 * @generated
	 */
	EClass getProbeSpec();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.ProbeSpec#getHttpPath <em>Http Path</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Http Path</em>'.
	 * @see kubearchitect.ProbeSpec#getHttpPath()
	 * @see #getProbeSpec()
	 * @generated
	 */
	EAttribute getProbeSpec_HttpPath();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.ProbeSpec#getHttpPort <em>Http Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Http Port</em>'.
	 * @see kubearchitect.ProbeSpec#getHttpPort()
	 * @see #getProbeSpec()
	 * @generated
	 */
	EAttribute getProbeSpec_HttpPort();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.ProbeSpec#getInitialDelaySeconds <em>Initial Delay Seconds</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Initial Delay Seconds</em>'.
	 * @see kubearchitect.ProbeSpec#getInitialDelaySeconds()
	 * @see #getProbeSpec()
	 * @generated
	 */
	EAttribute getProbeSpec_InitialDelaySeconds();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.ProbeSpec#getPeriodSeconds <em>Period Seconds</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Period Seconds</em>'.
	 * @see kubearchitect.ProbeSpec#getPeriodSeconds()
	 * @see #getProbeSpec()
	 * @generated
	 */
	EAttribute getProbeSpec_PeriodSeconds();

	/**
	 * Returns the meta object for class '{@link kubearchitect.EnvVar <em>Env Var</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Env Var</em>'.
	 * @see kubearchitect.EnvVar
	 * @generated
	 */
	EClass getEnvVar();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.EnvVar#getKey <em>Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Key</em>'.
	 * @see kubearchitect.EnvVar#getKey()
	 * @see #getEnvVar()
	 * @generated
	 */
	EAttribute getEnvVar_Key();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.EnvVar#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see kubearchitect.EnvVar#getValue()
	 * @see #getEnvVar()
	 * @generated
	 */
	EAttribute getEnvVar_Value();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.EnvVar#getValueFrom <em>Value From</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value From</em>'.
	 * @see kubearchitect.EnvVar#getValueFrom()
	 * @see #getEnvVar()
	 * @generated
	 */
	EAttribute getEnvVar_ValueFrom();

	/**
	 * Returns the meta object for class '{@link kubearchitect.Port <em>Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Port</em>'.
	 * @see kubearchitect.Port
	 * @generated
	 */
	EClass getPort();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Port#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see kubearchitect.Port#getName()
	 * @see #getPort()
	 * @generated
	 */
	EAttribute getPort_Name();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Port#getContainerPort <em>Container Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Container Port</em>'.
	 * @see kubearchitect.Port#getContainerPort()
	 * @see #getPort()
	 * @generated
	 */
	EAttribute getPort_ContainerPort();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Port#getServicePort <em>Service Port</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Service Port</em>'.
	 * @see kubearchitect.Port#getServicePort()
	 * @see #getPort()
	 * @generated
	 */
	EAttribute getPort_ServicePort();

	/**
	 * Returns the meta object for the attribute '{@link kubearchitect.Port#getProtocol <em>Protocol</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Protocol</em>'.
	 * @see kubearchitect.Port#getProtocol()
	 * @see #getPort()
	 * @generated
	 */
	EAttribute getPort_Protocol();

	/**
	 * Returns the meta object for class '{@link java.util.Map.Entry <em>EString To String Map Entry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>EString To String Map Entry</em>'.
	 * @see java.util.Map.Entry
	 * @model keyDataType="org.eclipse.emf.ecore.EString"
	 *        valueDataType="org.eclipse.emf.ecore.EString"
	 * @generated
	 */
	EClass getEStringToStringMapEntry();

	/**
	 * Returns the meta object for the attribute '{@link java.util.Map.Entry <em>Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Key</em>'.
	 * @see java.util.Map.Entry
	 * @see #getEStringToStringMapEntry()
	 * @generated
	 */
	EAttribute getEStringToStringMapEntry_Key();

	/**
	 * Returns the meta object for the attribute '{@link java.util.Map.Entry <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see java.util.Map.Entry
	 * @see #getEStringToStringMapEntry()
	 * @generated
	 */
	EAttribute getEStringToStringMapEntry_Value();

	/**
	 * Returns the meta object for enum '{@link kubearchitect.ServiceType <em>Service Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Service Type</em>'.
	 * @see kubearchitect.ServiceType
	 * @generated
	 */
	EEnum getServiceType();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	KubearchitectFactory getKubearchitectFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link kubearchitect.impl.ApplicationImpl <em>Application</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.ApplicationImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getApplication()
		 * @generated
		 */
		EClass APPLICATION = eINSTANCE.getApplication();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute APPLICATION__NAME = eINSTANCE.getApplication_Name();

		/**
		 * The meta object literal for the '<em><b>Namespace</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute APPLICATION__NAMESPACE = eINSTANCE.getApplication_Namespace();

		/**
		 * The meta object literal for the '<em><b>Labels</b></em>' map feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference APPLICATION__LABELS = eINSTANCE.getApplication_Labels();

		/**
		 * The meta object literal for the '<em><b>Components</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference APPLICATION__COMPONENTS = eINSTANCE.getApplication_Components();

		/**
		 * The meta object literal for the '<em><b>Ingresses</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference APPLICATION__INGRESSES = eINSTANCE.getApplication_Ingresses();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.ComponentImpl <em>Component</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.ComponentImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getComponent()
		 * @generated
		 */
		EClass COMPONENT = eINSTANCE.getComponent();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPONENT__NAME = eINSTANCE.getComponent_Name();

		/**
		 * The meta object literal for the '<em><b>Replicas</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COMPONENT__REPLICAS = eINSTANCE.getComponent_Replicas();

		/**
		 * The meta object literal for the '<em><b>Ports</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPONENT__PORTS = eINSTANCE.getComponent_Ports();

		/**
		 * The meta object literal for the '<em><b>Env</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPONENT__ENV = eINSTANCE.getComponent_Env();

		/**
		 * The meta object literal for the '<em><b>Services</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPONENT__SERVICES = eINSTANCE.getComponent_Services();

		/**
		 * The meta object literal for the '<em><b>Autoscaler</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference COMPONENT__AUTOSCALER = eINSTANCE.getComponent_Autoscaler();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.DeploymentComponentImpl <em>Deployment Component</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.DeploymentComponentImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getDeploymentComponent()
		 * @generated
		 */
		EClass DEPLOYMENT_COMPONENT = eINSTANCE.getDeploymentComponent();

		/**
		 * The meta object literal for the '<em><b>Strategy</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DEPLOYMENT_COMPONENT__STRATEGY = eINSTANCE.getDeploymentComponent_Strategy();

		/**
		 * The meta object literal for the '<em><b>Containers</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference DEPLOYMENT_COMPONENT__CONTAINERS = eINSTANCE.getDeploymentComponent_Containers();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.StatefulComponentImpl <em>Stateful Component</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.StatefulComponentImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getStatefulComponent()
		 * @generated
		 */
		EClass STATEFUL_COMPONENT = eINSTANCE.getStatefulComponent();

		/**
		 * The meta object literal for the '<em><b>Service Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATEFUL_COMPONENT__SERVICE_NAME = eINSTANCE.getStatefulComponent_ServiceName();

		/**
		 * The meta object literal for the '<em><b>Storage</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference STATEFUL_COMPONENT__STORAGE = eINSTANCE.getStatefulComponent_Storage();

		/**
		 * The meta object literal for the '<em><b>Containers</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference STATEFUL_COMPONENT__CONTAINERS = eINSTANCE.getStatefulComponent_Containers();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.ContainerImpl <em>Container</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.ContainerImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getContainer()
		 * @generated
		 */
		EClass CONTAINER = eINSTANCE.getContainer();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTAINER__NAME = eINSTANCE.getContainer_Name();

		/**
		 * The meta object literal for the '<em><b>Image</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTAINER__IMAGE = eINSTANCE.getContainer_Image();

		/**
		 * The meta object literal for the '<em><b>Command</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTAINER__COMMAND = eINSTANCE.getContainer_Command();

		/**
		 * The meta object literal for the '<em><b>Args</b></em>' attribute list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CONTAINER__ARGS = eINSTANCE.getContainer_Args();

		/**
		 * The meta object literal for the '<em><b>Ports</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONTAINER__PORTS = eINSTANCE.getContainer_Ports();

		/**
		 * The meta object literal for the '<em><b>Env</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONTAINER__ENV = eINSTANCE.getContainer_Env();

		/**
		 * The meta object literal for the '<em><b>Resources</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONTAINER__RESOURCES = eINSTANCE.getContainer_Resources();

		/**
		 * The meta object literal for the '<em><b>Probes</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONTAINER__PROBES = eINSTANCE.getContainer_Probes();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.ServiceImpl <em>Service</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.ServiceImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getService()
		 * @generated
		 */
		EClass SERVICE = eINSTANCE.getService();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERVICE__NAME = eINSTANCE.getService_Name();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SERVICE__TYPE = eINSTANCE.getService_Type();

		/**
		 * The meta object literal for the '<em><b>Ports</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE__PORTS = eINSTANCE.getService_Ports();

		/**
		 * The meta object literal for the '<em><b>Selector</b></em>' map feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SERVICE__SELECTOR = eINSTANCE.getService_Selector();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.IngressImpl <em>Ingress</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.IngressImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getIngress()
		 * @generated
		 */
		EClass INGRESS = eINSTANCE.getIngress();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGRESS__NAME = eINSTANCE.getIngress_Name();

		/**
		 * The meta object literal for the '<em><b>Host</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGRESS__HOST = eINSTANCE.getIngress_Host();

		/**
		 * The meta object literal for the '<em><b>Tls</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGRESS__TLS = eINSTANCE.getIngress_Tls();

		/**
		 * The meta object literal for the '<em><b>Rules</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference INGRESS__RULES = eINSTANCE.getIngress_Rules();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.IngressRuleImpl <em>Ingress Rule</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.IngressRuleImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getIngressRule()
		 * @generated
		 */
		EClass INGRESS_RULE = eINSTANCE.getIngressRule();

		/**
		 * The meta object literal for the '<em><b>Path</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGRESS_RULE__PATH = eINSTANCE.getIngressRule_Path();

		/**
		 * The meta object literal for the '<em><b>Service Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGRESS_RULE__SERVICE_NAME = eINSTANCE.getIngressRule_ServiceName();

		/**
		 * The meta object literal for the '<em><b>Service Port</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute INGRESS_RULE__SERVICE_PORT = eINSTANCE.getIngressRule_ServicePort();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.AutoscalerImpl <em>Autoscaler</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.AutoscalerImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getAutoscaler()
		 * @generated
		 */
		EClass AUTOSCALER = eINSTANCE.getAutoscaler();

		/**
		 * The meta object literal for the '<em><b>Min Replicas</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTOSCALER__MIN_REPLICAS = eINSTANCE.getAutoscaler_MinReplicas();

		/**
		 * The meta object literal for the '<em><b>Max Replicas</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTOSCALER__MAX_REPLICAS = eINSTANCE.getAutoscaler_MaxReplicas();

		/**
		 * The meta object literal for the '<em><b>Metric Target</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTOSCALER__METRIC_TARGET = eINSTANCE.getAutoscaler_MetricTarget();

		/**
		 * The meta object literal for the '<em><b>Metric Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute AUTOSCALER__METRIC_NAME = eINSTANCE.getAutoscaler_MetricName();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.StorageSpecImpl <em>Storage Spec</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.StorageSpecImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getStorageSpec()
		 * @generated
		 */
		EClass STORAGE_SPEC = eINSTANCE.getStorageSpec();

		/**
		 * The meta object literal for the '<em><b>Size</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STORAGE_SPEC__SIZE = eINSTANCE.getStorageSpec_Size();

		/**
		 * The meta object literal for the '<em><b>Class Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STORAGE_SPEC__CLASS_NAME = eINSTANCE.getStorageSpec_ClassName();

		/**
		 * The meta object literal for the '<em><b>Access Mode</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STORAGE_SPEC__ACCESS_MODE = eINSTANCE.getStorageSpec_AccessMode();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.ResourceSpecImpl <em>Resource Spec</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.ResourceSpecImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getResourceSpec()
		 * @generated
		 */
		EClass RESOURCE_SPEC = eINSTANCE.getResourceSpec();

		/**
		 * The meta object literal for the '<em><b>Cpu Request</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_SPEC__CPU_REQUEST = eINSTANCE.getResourceSpec_CpuRequest();

		/**
		 * The meta object literal for the '<em><b>Memory Request</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_SPEC__MEMORY_REQUEST = eINSTANCE.getResourceSpec_MemoryRequest();

		/**
		 * The meta object literal for the '<em><b>Cpu Limit</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_SPEC__CPU_LIMIT = eINSTANCE.getResourceSpec_CpuLimit();

		/**
		 * The meta object literal for the '<em><b>Memory Limit</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESOURCE_SPEC__MEMORY_LIMIT = eINSTANCE.getResourceSpec_MemoryLimit();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.ProbeSpecImpl <em>Probe Spec</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.ProbeSpecImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getProbeSpec()
		 * @generated
		 */
		EClass PROBE_SPEC = eINSTANCE.getProbeSpec();

		/**
		 * The meta object literal for the '<em><b>Http Path</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PROBE_SPEC__HTTP_PATH = eINSTANCE.getProbeSpec_HttpPath();

		/**
		 * The meta object literal for the '<em><b>Http Port</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PROBE_SPEC__HTTP_PORT = eINSTANCE.getProbeSpec_HttpPort();

		/**
		 * The meta object literal for the '<em><b>Initial Delay Seconds</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PROBE_SPEC__INITIAL_DELAY_SECONDS = eINSTANCE.getProbeSpec_InitialDelaySeconds();

		/**
		 * The meta object literal for the '<em><b>Period Seconds</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PROBE_SPEC__PERIOD_SECONDS = eINSTANCE.getProbeSpec_PeriodSeconds();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.EnvVarImpl <em>Env Var</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.EnvVarImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getEnvVar()
		 * @generated
		 */
		EClass ENV_VAR = eINSTANCE.getEnvVar();

		/**
		 * The meta object literal for the '<em><b>Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENV_VAR__KEY = eINSTANCE.getEnvVar_Key();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENV_VAR__VALUE = eINSTANCE.getEnvVar_Value();

		/**
		 * The meta object literal for the '<em><b>Value From</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ENV_VAR__VALUE_FROM = eINSTANCE.getEnvVar_ValueFrom();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.PortImpl <em>Port</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.PortImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getPort()
		 * @generated
		 */
		EClass PORT = eINSTANCE.getPort();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT__NAME = eINSTANCE.getPort_Name();

		/**
		 * The meta object literal for the '<em><b>Container Port</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT__CONTAINER_PORT = eINSTANCE.getPort_ContainerPort();

		/**
		 * The meta object literal for the '<em><b>Service Port</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT__SERVICE_PORT = eINSTANCE.getPort_ServicePort();

		/**
		 * The meta object literal for the '<em><b>Protocol</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PORT__PROTOCOL = eINSTANCE.getPort_Protocol();

		/**
		 * The meta object literal for the '{@link kubearchitect.impl.EStringToStringMapEntryImpl <em>EString To String Map Entry</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.impl.EStringToStringMapEntryImpl
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getEStringToStringMapEntry()
		 * @generated
		 */
		EClass ESTRING_TO_STRING_MAP_ENTRY = eINSTANCE.getEStringToStringMapEntry();

		/**
		 * The meta object literal for the '<em><b>Key</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ESTRING_TO_STRING_MAP_ENTRY__KEY = eINSTANCE.getEStringToStringMapEntry_Key();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ESTRING_TO_STRING_MAP_ENTRY__VALUE = eINSTANCE.getEStringToStringMapEntry_Value();

		/**
		 * The meta object literal for the '{@link kubearchitect.ServiceType <em>Service Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see kubearchitect.ServiceType
		 * @see kubearchitect.impl.KubearchitectPackageImpl#getServiceType()
		 * @generated
		 */
		EEnum SERVICE_TYPE = eINSTANCE.getServiceType();

	}

} //KubearchitectPackage
