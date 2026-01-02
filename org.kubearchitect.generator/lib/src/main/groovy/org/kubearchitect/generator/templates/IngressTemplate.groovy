package org.kubearchitect.generator.templates

import org.kubearchitect.kubeArchitect.App
import org.kubearchitect.kubeArchitect.Ingress
import org.kubearchitect.generator.utils.FileWriterUtil

class IngressTemplate {
    
    static void generate(App app, File chartDir) {
        if (!app.ingress) return
        
        File outputFile = new File(FileWriterUtil.getTemplatesDir(chartDir), "ingress.yaml")
        String manifest = generateIngressManifest(app)
        FileWriterUtil.writeFile(outputFile, manifest)
    }
    
    static String generateIngressManifest(App app) {
        String tlsSection = app.ingress.isTls() ? """  tls:
    - hosts:
        - ${app.ingress.host}
      secretName: {{ include "chart.fullname" . }}-tls
""" : ""
        
        return """apiVersion: networking.k8s.io/v1
kind: Ingress
metadata:
  name: {{ include "chart.fullname" . }}-ingress
  namespace: {{ .Values.namespace | default "default" }}
  labels:
    app: {{ include "chart.fullname" . }}
spec:
  rules:
    - host: {{ index .Values.apps "${app.name}" "ingress" "host" | default "${app.ingress.host}" }}
      http:
        paths:
          - path: /
            pathType: Prefix
            backend:
              service:
                name: {{ include "chart.fullname" . }}-web
                port:
                  number: 80
${tlsSection}"""
    }
}
