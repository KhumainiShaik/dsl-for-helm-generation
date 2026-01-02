package org.kubearchitect.generator.utils

import org.yaml.snakeyaml.Yaml

class FileWriterUtil {
    
    static void createDirectoryStructure(File chartDir) {
        new File(chartDir, 'templates').mkdirs()
    }
    
    static void writeFile(File file, String content) {
        file.parentFile.mkdirs()
        file.text = content
    }
    
    static void writeYaml(File file, Map data) {
        Yaml yaml = new Yaml()
        file.text = yaml.dump(data)
    }
    
    static File getTemplatesDir(File chartDir) {
        return new File(chartDir, 'templates')
    }
    
    static void writeChartYaml(File chartDir, String name, String version = "0.1.0", String appVersion = "1.0.0") {
        String chartYaml = """apiVersion: v2
name: ${name}
description: A Helm chart for Kubernetes
version: ${version}
appVersion: "${appVersion}"
"""
        writeFile(new File(chartDir, 'Chart.yaml'), chartYaml)
    }
}
