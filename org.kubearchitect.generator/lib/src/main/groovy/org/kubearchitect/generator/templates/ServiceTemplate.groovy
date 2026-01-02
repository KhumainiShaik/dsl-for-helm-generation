package org.kubearchitect.generator.templates

import org.kubearchitect.kubeArchitect.App
import org.kubearchitect.kubeArchitect.Component
import org.kubearchitect.kubeArchitect.Service
import org.kubearchitect.generator.utils.FileWriterUtil

class ServiceTemplate {
    
    static void generate(App app, Component component, File chartDir) {
        if (!component.service) return

        Service svc = component.service
        String safeName = component.name
        File outputFile = new File(FileWriterUtil.getTemplatesDir(chartDir), "${component.name}-service.yaml")

        String serviceType = svc.type?.literal ?: 'ClusterIP'
        int port = svc.port ?: 80

        String manifest = generateServiceManifest(app, component, safeName, port, serviceType)
        FileWriterUtil.writeFile(outputFile, manifest)
    }
    
    static String generateServiceManifest(App app, Component component, String serviceName, int port, String serviceType) {
        return """apiVersion: v1
kind: Service
metadata:
  name: {{ include "chart.fullname" . }}-${app.name}-${component.name}
  namespace: {{ .Values.namespace | default "default" }}
  labels:
    app: {{ include "chart.fullname" . }}
    component: ${component.name}
spec:
  type: ${serviceType}
  ports:
    - port: {{ index .Values.apps \"${app.name}\" \"components\" \"${component.name}\" \"service\" \"port\" | default ${port} }}
      targetPort: {{ index .Values.apps \"${app.name}\" \"components\" \"${component.name}\" \"service\" \"port\" | default ${port} }}
      protocol: TCP
  selector:
    app: {{ include "chart.fullname" . }}
    component: ${component.name}
"""
    }
}
