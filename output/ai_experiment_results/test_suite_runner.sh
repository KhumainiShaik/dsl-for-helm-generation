#!/bin/bash

# Output directory
OUTPUT_BASE="./lib/output"
EXAMPLES_DIR="./examples"
REPORT_FILE="./TEST_SUITE_RESULTS.md"

# Create report header
echo "# Test Suite Results" > "$REPORT_FILE"
echo "" >> "$REPORT_FILE"
echo "| Example | Generator Status | Helm Lint Status | Notes |" >> "$REPORT_FILE"
echo "|---|---|---|---|" >> "$REPORT_FILE"

# Build the project first
echo "Building project..."
./gradlew clean build -x test > /dev/null 2>&1

if [ $? -ne 0 ]; then
    echo "Build failed. Aborting."
    exit 1
fi

# Iterate over all .kube files in examples
for kube_file in "$EXAMPLES_DIR"/*.kube; do
    filename=$(basename -- "$kube_file")
    name="${filename%.*}"
    
    echo "Processing $name..."
    
    # Run Generator
    ./gradlew run --args="$kube_file $OUTPUT_BASE" > /dev/null 2>&1
    GEN_EXIT=$?
    
    if [ $GEN_EXIT -eq 0 ]; then
        GEN_STATUS="PASS"
    else
        GEN_STATUS="FAIL"
    fi
    
    # Run Helm Lint
    CHART_DIR="$OUTPUT_BASE/$name"
    if [ -d "$CHART_DIR" ]; then
        LINT_OUTPUT=$(helm lint "$CHART_DIR" 2>&1)
        LINT_EXIT=$?
        
        if [ $LINT_EXIT -eq 0 ]; then
            LINT_STATUS="PASS"
            NOTE="Clean"
        else
            LINT_STATUS="FAIL"
            NOTE="Lint errors found"
        fi
    else
        LINT_STATUS="N/A"
        NOTE="Chart not generated"
    fi
    
    echo "| $name | $GEN_STATUS | $LINT_STATUS | $NOTE |" >> "$REPORT_FILE"
done

echo "Test suite completed. Results in $REPORT_FILE"
