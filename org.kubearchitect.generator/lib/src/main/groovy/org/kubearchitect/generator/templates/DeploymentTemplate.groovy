package org.kubearchitect.generator.templates

import org.kubearchitect.kubeArchitect.App
import org.kubearchitect.kubeArchitect.Component
import org.kubearchitect.kubeArchitect.Deployment
import org.kubearchitect.generator.utils.FileWriterUtil

class DeploymentTemplate {
    
    static void generate(App app, Component component, File chartDir) {
        if (!(component instanceof Deployment)) return
        
        Deployment dep = (Deployment) component
        String manifestName = "${component.name}-deployment.yaml"
        File outputFile = new File(FileWriterUtil.getTemplatesDir(chartDir), manifestName)
        
        String manifest = generateDeploymentManifest(app, dep)
        FileWriterUtil.writeFile(outputFile, manifest)
    }
    
    static String generateDeploymentManifest(App app, Deployment dep) {
        String containers = generateContainers(app, dep)
        
        return """apiVersion: apps/v1
kind: Deployment
metadata:
  name: {{ include "chart.fullname" . }}-${app.name}-${dep.name}
  namespace: {{ .Values.namespace | default "default" }}
  labels:
    app: {{ include "chart.fullname" . }}
    component: ${dep.name}
spec:
  replicas: {{ index .Values.apps "${app.name}" "components" "${dep.name}" "replicas" | default 1 }}
  selector:
    matchLabels:
      app: {{ include "chart.fullname" . }}
      component: ${dep.name}
  template:
    metadata:
      labels:
        app: {{ include "chart.fullname" . }}
        component: ${dep.name}
    spec:
      containers:
${containers}
"""
    }
    
    static String generateContainers(App app, Deployment dep) {
        // Generate containers with proper .Values.apps.<appName>.components path
        def containers = []
        dep.containers.each { container ->
            def resources = container.resources ? 
                """
          resources:
            requests:
              cpu: {{ index .Values.apps "${app.name}" "components" "${dep.name}" "resources" "cpu" | default "100m" }}
              memory: {{ index .Values.apps "${app.name}" "components" "${dep.name}" "resources" "mem" | default "128Mi" }}""" : ""
            
            containers.add("""        - name: ${container.name}
          image: {{ index .Values.apps "${app.name}" "components" "${dep.name}" "image" | default "nginx:latest" }}
          ports:
            - containerPort: {{ index .Values.apps "${app.name}" "components" "${dep.name}" "port" | default 8080 }}${resources}""")
        }
        return containers.join("\n")
    }
}
