package org.kubearchitect.generator.templates

import org.kubearchitect.kubeArchitect.App
import org.kubearchitect.kubeArchitect.Component
import org.kubearchitect.kubeArchitect.Stateful
import org.kubearchitect.generator.utils.FileWriterUtil

class StatefulSetTemplate {
    
    static void generate(App app, Component component, File chartDir) {
        if (!(component instanceof Stateful)) return
        
        Stateful stateful = (Stateful) component
        String manifestName = "${component.name}-statefulset.yaml"
        File outputFile = new File(FileWriterUtil.getTemplatesDir(chartDir), manifestName)
        
        String manifest = generateStatefulSetManifest(app, stateful)
        FileWriterUtil.writeFile(outputFile, manifest)
    }
    
    static String generateStatefulSetManifest(App app, Stateful stateful) {
        return """apiVersion: apps/v1
kind: StatefulSet
metadata:
  name: {{ include "chart.fullname" . }}-${app.name}-${stateful.name}
  namespace: {{ .Values.namespace | default "default" }}
  labels:
    app: {{ include "chart.fullname" . }}
    component: ${stateful.name}
spec:
  serviceName: ${stateful.name}
  replicas: 1
  selector:
    matchLabels:
      app: {{ include "chart.fullname" . }}
      component: ${stateful.name}
  template:
    metadata:
      labels:
        app: {{ include "chart.fullname" . }}
        component: ${stateful.name}
    spec:
      containers:
        - name: ${stateful.name}
          image: {{ index .Values.apps "${app.name}" "components" "${stateful.name}" "image" | default "postgres:latest" }}
          ports:
            - containerPort: {{ index .Values.apps "${app.name}" "components" "${stateful.name}" "port" | default 5432 }}
          volumeMounts:
            - name: data
              mountPath: /data
  volumeClaimTemplates:
    - metadata:
        name: data
      spec:
        accessModes: [ "ReadWriteOnce" ]
        resources:
          requests:
            storage: {{ index .Values.apps "${app.name}" "components" "${stateful.name}" "storage" | default "1Gi" }}
"""
    }
}
