package org.kubearchitect.generator

import org.kubearchitect.kubeArchitect.App
import org.kubearchitect.kubeArchitect.Deployment
import org.kubearchitect.kubeArchitect.Stateful
import org.kubearchitect.generator.templates.DeploymentTemplate
import org.kubearchitect.generator.templates.StatefulSetTemplate
import org.kubearchitect.generator.templates.ServiceTemplate
import org.kubearchitect.generator.templates.IngressTemplate
import org.kubearchitect.generator.utils.FileWriterUtil

class ModelTraverser {
    
    static void traverseApp(App app, File outputDir) {
        File chartDir = new File(outputDir, app.name)
        FileWriterUtil.createDirectoryStructure(chartDir)
        
        // Generate Chart.yaml
        FileWriterUtil.writeChartYaml(chartDir, app.name)
        
        // Generate values.yaml
        ValuesGenerator.generate(app, chartDir)
        
        // Generate _helpers.tpl
        File templatesDir = new File(chartDir, 'templates')
        templatesDir.mkdirs()
        File helpersFile = new File(templatesDir, '_helpers.tpl')
        helpersFile.text = HelperTemplateGenerator.generate()
        
        // Generate component templates (depth-first)
        app.components.each { component ->
            if (component instanceof Deployment) {
                DeploymentTemplate.generate(app, component, chartDir)
                
                // Also generate service if present
                if (component.service) {
                    ServiceTemplate.generate(app, component, chartDir)
                }
            } 
            else if (component instanceof Stateful) {
                StatefulSetTemplate.generate(app, component, chartDir)
                
                // Also generate service if present
                if (component.service) {
                    ServiceTemplate.generate(app, component, chartDir)
                }
            }
        }
        
        // Generate ingress if present
        IngressTemplate.generate(app, chartDir)
    }
}
