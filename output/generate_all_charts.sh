#!/bin/bash

# Script to generate Helm charts for all DSL examples
# Usage: ./generate_all_charts.sh

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$SCRIPT_DIR/.."
OUTPUT_DIR="$PROJECT_ROOT/output/generated_helm_charts"
DSL_DIR="$PROJECT_ROOT/org.kubearchitect.dsl/dsl-examples"

echo "[KubeArchitect] Helm Chart Generator"
echo "======================================"
echo "Output directory: $OUTPUT_DIR"
echo ""

# Create output directory
mkdir -p "$OUTPUT_DIR"

# List of examples
examples=(
    "example1-simple-nginx.kube:simple-nginx"
    "example2-blog.kube:blog"
    "example3-shop-ingress.kube:shop"
    "example4-analytics-sidecar.kube:analytics"
    "example5-loadtest-hpa.kube:loadtest"
    "example6-secure-secrets.kube:secure"
    "example7-configmap.kube:config-demo"
    "example8-microservices.kube:micro"
    "example9-gpu-app.kube:gpu-app"
    "example10-configurable.kube:configurable"
    "example11-redis-cache.kube:redis"
    "example12-storefront-complete.kube:storefront"
)

# Generate charts
for example in "${examples[@]}"; do
    IFS=':' read -r file name <<< "$example"
    echo "[Generating]: $name (from $file)"
    
    cd "$PROJECT_ROOT/org.kubearchitect.generator"
    ./gradlew runGenerator --args="$DSL_DIR/$file $OUTPUT_DIR/$name" --quiet
    
    if [ $? -eq 0 ]; then
        echo "   [OK] Success"
    else
        echo "   [FAILED] Failed"
        exit 1
    fi
done

echo ""
echo "[DONE] All charts generated successfully!"
echo "[Location] Charts location: $OUTPUT_DIR"
