package org.kubearchitect.generator

import org.eclipse.emf.common.util.URI
import org.eclipse.emf.ecore.resource.Resource
import org.eclipse.xtext.resource.XtextResource
import org.eclipse.xtext.resource.XtextResourceSet
import com.google.inject.Injector
import org.kubearchitect.kubeArchitect.Model
import org.kubearchitect.kubeArchitect.App
import org.kubearchitect.kubeArchitect.Deployment
import org.kubearchitect.kubeArchitect.Stateful
import org.kubearchitect.kubeArchitect.Container
import org.kubearchitect.kubeArchitect.Service
import org.kubearchitect.kubeArchitect.ServiceType
import org.kubearchitect.kubeArchitect.KubeArchitectFactory

class HelmGenerator {
    
    static void main(String[] args) {
        if (args.length < 2) {
            println "Usage: groovy HelmGenerator.groovy <input.kube> <output_dir>"
            System.exit(1)
        }
        
        String inputPath = args[0]
        String outputPath = args[1]
        
        try {
            generate(inputPath, outputPath)
            println "[SUCCESS] Helm chart generated successfully at: $outputPath"
        } catch (Exception e) {
            println "[ERROR] Error during generation: ${e.message}"
            e.printStackTrace()
            System.exit(1)
        }
    }
    
    static void generate(String inputPath, String outputPath) {
        // Initialize EMF
        initializeEMF()
        
        // Load model
        App app = loadModel(inputPath)
        
        // Create output directory
        File outDir = new File(outputPath)
        outDir.mkdirs()
        
        // Traverse and generate
        ModelTraverser.traverseApp(app, outDir)
    }
    
    static void initializeEMF() {
        // Initialize Xtext standalone setup
        try {
            Class.forName("org.kubearchitect.KubeArchitectStandaloneSetup")
                .getDeclaredMethod("doSetup")
                .invoke(null)
            println "[SUCCESS] Xtext standalone setup initialized"
        } catch (Exception e) {
            println "Warning: Could not initialize Xtext standalone: ${e.message}"
        }
    }
    
    static App loadModel(String filePath) {
        File file = new File(filePath)
        if (!file.exists()) {
            throw new IllegalArgumentException("Input file not found: ${filePath}")
        }
        
        try {
            // Initialize Xtext and get injector
            Injector injector = new org.kubearchitect.KubeArchitectStandaloneSetup()
                .createInjectorAndDoEMFRegistration()
            
            // Get XtextResourceSet from injector
            XtextResourceSet resourceSet = injector.getInstance(XtextResourceSet.class)
            resourceSet.addLoadOption(XtextResource.OPTION_RESOLVE_ALL, Boolean.TRUE)
            
            // Load the .kube file
            URI uri = URI.createFileURI(file.absolutePath)
            Resource resource = resourceSet.getResource(uri, true)
            
            if (resource == null || resource.contents.isEmpty()) {
                throw new RuntimeException("Failed to load or parse DSL file: ${filePath}")
            }
            
            // Check for parse errors
            if (!resource.errors.isEmpty()) {
                println "[ERROR] Parse errors found in ${filePath}:"
                resource.errors.each { error ->
                    println "  Line ${error.line}: ${error.message}"
                }
                throw new RuntimeException("DSL file contains ${resource.errors.size()} syntax error(s)")
            }
            
            // Get the root element (should be Model containing Apps)
            def root = resource.contents.get(0)
            
            if (root instanceof Model) {
                Model model = (Model) root
                if (model.apps == null || model.apps.isEmpty()) {
                    throw new RuntimeException("Model contains no applications")
                }
                App app = model.apps.get(0)
                println "[SUCCESS] Successfully loaded application: ${app.name}"
                return app
            } else if (root instanceof App) {
                // Direct App (older DSL versions)
                App app = (App) root
                println "[SUCCESS] Successfully loaded application: ${app.name}"
                return app
            } else {
                throw new RuntimeException("Expected Model or App as root, got: ${root?.class?.name}")
            }
            
        } catch (ClassNotFoundException e) {
            println "[ERROR] Xtext DSL classes not found on classpath"
            println "  Make sure org.kubearchitect.dsl project is compiled"
            throw new RuntimeException("DSL classes not found", e)
        } catch (Exception e) {
            println "[ERROR] Error parsing DSL file: ${e.message}"
            throw e
        }
    }
    
    static App createDemoModel() {
        def factory = KubeArchitectFactory.eINSTANCE
        
        // Create app matching example1-simple-nginx.kube
        App app = factory.createApp()
        app.name = "simple-nginx"
        app.namespace = "default"
        
        // Create deployment component
        Deployment deployment = factory.createDeployment()
        deployment.name = "web"
        deployment.replicas = 2
        
        // Create container
        Container container = factory.createContainer()
        container.name = "web"
        container.image = "nginx:1.25"
        deployment.containers.add(container)
        
        // Create service
        Service service = factory.createService()
        service.type = ServiceType.CLUSTER_IP
        service.port = 80
        
        deployment.service = service
        app.components.add(deployment)
        
        return app
    }
}
