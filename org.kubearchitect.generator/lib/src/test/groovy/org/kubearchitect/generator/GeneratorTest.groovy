package org.kubearchitect.generator

import org.junit.Test
import org.junit.Before
import org.kubearchitect.kubeArchitect.KubeArchitectFactory
import org.kubearchitect.kubeArchitect.App
import org.kubearchitect.kubeArchitect.Deployment
import org.kubearchitect.kubeArchitect.Container

class GeneratorTest {
    
    File outputDir
    KubeArchitectFactory factory
    
    @Before
    void setup() {
        outputDir = new File(System.getProperty("java.io.tmpdir"), "test-helm")
        outputDir.deleteDir()
        outputDir.mkdirs()
        factory = KubeArchitectFactory.eINSTANCE
    }
    
    @Test
    void testSimpleDeploymentGeneration() {
        // Create model
        App app = factory.createApp()
        app.name = "test-app"
        
        Deployment dep = factory.createDeployment()
        dep.name = "web"
        dep.replicas = 2
        
        // Add container with image
        def container = factory.createContainer()
        container.name = "nginx"
        container.image = "nginx:latest"
        dep.containers.add(container)
        
        app.components.add(dep)
        
        // Generate
        ModelTraverser.traverseApp(app, outputDir)
        
        // Verify
        File chartYaml = new File(outputDir, "test-app/Chart.yaml")
        assert chartYaml.exists() : "Chart.yaml not generated"
        
        File valuesYaml = new File(outputDir, "test-app/values.yaml")
        assert valuesYaml.exists() : "values.yaml not generated"
        
        File deploymentYaml = new File(outputDir, "test-app/templates/web-deployment.yaml")
        assert deploymentYaml.exists() : "Deployment template not generated"
    }
    
    @Test
    void testValuesYamlContent() {
        App app = factory.createApp()
        app.name = "blog"
        
        Deployment dep = factory.createDeployment()
        dep.name = "db"
        dep.replicas = 1
        
        // Add container with image
        def container = factory.createContainer()
        container.name = "postgres"
        container.image = "postgres:15"
        dep.containers.add(container)
        
        app.components.add(dep)
        
        Map values = ValuesGenerator.buildValuesMap(app)
        
        // Updated to match new apps.<appName>.components structure
        assert values.apps != null
        assert values.apps.blog != null
        assert values.apps.blog.components.db.image == "postgres:15"
        assert values.apps.blog.components.db.replicas == 1
    }
}
