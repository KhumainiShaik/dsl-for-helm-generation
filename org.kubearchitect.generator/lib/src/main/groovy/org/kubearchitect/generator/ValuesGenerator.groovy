package org.kubearchitect.generator

import org.kubearchitect.kubeArchitect.App
import org.kubearchitect.kubeArchitect.Component
import org.kubearchitect.kubeArchitect.Deployment
import org.kubearchitect.kubeArchitect.Stateful
import org.kubearchitect.kubeArchitect.Container
import org.kubearchitect.kubeArchitect.Ingress
import org.kubearchitect.generator.utils.FileWriterUtil

class ValuesGenerator {
    
    static void generate(App app, File chartDir) {
        Map values = buildValuesMap(app)
        FileWriterUtil.writeYaml(new File(chartDir, 'values.yaml'), values)
    }
    
    static Map buildValuesMap(App app) {
        Map values = [:]
        
        // Apps hierarchy as per Exercise 4 spec
        Map appsMap = [:]
        Map appEntry = [:]
        
        // Components hierarchy
        Map components = [:]
        
        app.components.each { component ->
            Map componentValues = [:]
            
            if (component instanceof Deployment) {
                Deployment dep = (Deployment) component
                componentValues.put('replicas', dep.replicas ?: 1)
                
                // Service from component level
                if (dep.service) {
                    componentValues.put('service', [
                        type: dep.service.type?.literal ?: 'ClusterIP',
                        port: dep.service.port ?: 8080
                    ])
                }
                
                // Container details
                if (dep.containers && !dep.containers.isEmpty()) {
                    def containersList = []
                    dep.containers.each { Container cont ->
                        containersList.add([
                            name: cont.name,
                            image: cont.image ?: 'latest',
                            port: cont.port ?: 8080
                        ])
                    }
                    componentValues.put('containers', containersList)
                    
                    // For convenience, expose first container's image at top level
                    if (containersList.size() > 0) {
                        componentValues.put('image', containersList[0].image)
                        componentValues.put('port', containersList[0].port)
                    }
                }
                
                // Add resources if present
                if (dep.containers && !dep.containers.isEmpty() && dep.containers[0].resources) {
                    def res = dep.containers[0].resources
                    componentValues.put('resources', [
                        cpu: res.cpu ?: '100m',
                        mem: res.mem ?: '128Mi'
                    ])
                }
            } 
            else if (component instanceof Stateful) {
                Stateful stateful = (Stateful) component
                componentValues.put('image', stateful.image ?: 'postgres:latest')
                componentValues.put('storage', stateful.storage ?: '1Gi')
                
                // Service from component level
                if (stateful.service) {
                    componentValues.put('service', [
                        type: stateful.service.type?.literal ?: 'ClusterIP',
                        port: stateful.service.port ?: 5432
                    ])
                    componentValues.put('port', stateful.service.port ?: 5432)
                }
            }
            
            components.put(component.name, componentValues)
        }
        
        appEntry.put('components', components)
        
        // Ingress if present (singular in DSL)
        if (app.ingress) {
            appEntry.put('ingress', [
                host: app.ingress.host,
                tls: app.ingress.isTls()
            ])
        }
        
        // HPA if present
        if (app.autoscaler) {
            appEntry.put('autoscaler', [
                min: app.autoscaler.min,
                max: app.autoscaler.max,
                cpuPercent: app.autoscaler.cpuPercent
            ])
        }
        
        appsMap.put(app.name, appEntry)
        values.put('apps', appsMap)
        
        return values
    }
}
