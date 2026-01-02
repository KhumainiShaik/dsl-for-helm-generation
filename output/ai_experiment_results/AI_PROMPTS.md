# AI Prompts for Exercise 5 Comparison

Each prompt below is **self-contained**: it includes fixed instructions + the DSL model.

**Usage:** Copy/paste the entire prompt block for the example you want. This avoids the model “forgetting” rules across turns.

---

## Fixed Instructions (embedded in every prompt)

All prompts below include the same fixed requirements:
- Output a Helm chart: `Chart.yaml`, `values.yaml`, `templates/*.yaml`.
- Put ALL tunables in `values.yaml` (no hardcoding in templates).
- Use standard Kubernetes API versions; chart must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

---

## Prompt 1: simple-nginx

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, and relevant `templates/*.yaml`.
- No hardcoding: put all tunables in `values.yaml` and reference via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only (no commentary) using `=== path ===` delimiters.

DSL model:
app simple-nginx {
  deployment web {
    image "nginx:1.25"
    replicas 2
    container web image "nginx:1.25" port 80
    service type ClusterIP port 80
  }
}

Example-specific requirements:
- Extract nginx:1.25, replicas=2, port=80 into values.yaml.
- Generate templates/deployment.yaml and templates/service.yaml.
```

---

## Prompt 2: blog

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app blog {
  deployment web {
    image "myblog/web:1.0"
    replicas 3
    container web image "myblog/web:1.0" port 8080
    service type ClusterIP port 8080
  }
  stateful db {
    image "postgres:15"
    storage "10Gi"
    service type ClusterIP port 5432
  }
}

Example-specific requirements:
- Web must be a Deployment + Service.
- DB must be a StatefulSet + Service with volumeClaimTemplates using storage=10Gi from values.yaml.
```

---

## Prompt 3: storefront

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app storefront {
  deployment frontend {
    image "store/front:1"
    container front image "store/front:1" port 80
    service type ClusterIP port 80
  }
  deployment backend {
    image "store/back:1"
    container back image "store/back:1" port 8080
    service type ClusterIP port 8080
  }
  stateful postgres {
    image "postgres:15"
    storage "8Gi"
  }
  stateful redis {
    image "redis:7"
    storage "3Gi"
  }
  ingress host "store.example.com" tls true
}

Example-specific requirements:
- Generate separate Deployments/Services for frontend and backend.
- Generate StatefulSets for postgres and redis (PVC sizes from values.yaml).
- Generate templates/ingress.yaml with TLS enabled (Ingress host from values.yaml).
```

---

## Prompt 4: analytics

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app analytics {
  deployment api {
    image "analytics/api:2"
    replicas 2
    container api image "analytics/api:2" port 9090
      resources { cpu "500m" mem "512Mi" }
    container envoy image "envoy:1.24"
    service type ClusterIP port 9090
  }
}

Example-specific requirements:
- Pod must include BOTH containers (api + envoy sidecar).
- api container resources must come from values.yaml.
- Generate templates/deployment.yaml and templates/service.yaml.
```

---

## Prompt 5: loadtest

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app loadtest {
  deployment worker {
    image "worker:latest"
    replicas 2
    container worker image "worker:latest" port 8080
  }
  hpa min 2 max 10 cpuPercent 75
}

Example-specific requirements:
- Generate templates/deployment.yaml.
- Generate templates/hpa.yaml targeting the worker Deployment.
- Put HPA min/max/cpuPercent in values.yaml.
```

---

## Prompt 6: secure

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app secure {
  deployment auth {
    image "auth:1"
    container auth image "auth:1" port 8081
    secretRef DB_PASS secretName: db-credentials key: password
  }
}

Example-specific requirements:
- Map secretRef into container env using valueFrom.secretKeyRef.
- Put secretName, key, and env var name in values.yaml.
```

---

## Prompt 7: config-demo

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app config-demo {
  deployment configapp {
    image "config-app:1"
    container configapp image "config-app:1" port 8080
    configMapRef app-config configName: app-config
  }
}

Example-specific requirements:
- Map configMapRef to envFrom.configMapRef (or explicit env entries).
- Put configMap name and any keys/strategy in values.yaml.
```

---

## Prompt 8: micro

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app micro {
  deployment api {
    image "micro/api:1"
    container api image "micro/api:1" port 7000
    service type ClusterIP port 7000
  }
  deployment worker {
    image "micro/worker:1"
    container worker image "micro/worker:1" port 9000
    service type ClusterIP port 9000
  }
}

Example-specific requirements:
- Generate separate Deployment+Service for api and for worker (separate template files).
- Put both images and ports in values.yaml.
```

---

## Prompt 9: gpu-app

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app gpu-app {
  deployment trainer {
    image "trainer:gpu"
    replicas 1
    container trainer image "trainer:gpu" resources { cpu "2000m" mem "8Gi" }
  }
}

Example-specific requirements:
- Template resources (requests/limits as appropriate) from values.yaml.
- Template replicas from values.yaml.
```

---

## Prompt 10: configurable

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app configurable {
  deployment web {
    image "web:1"
    replicas 3
    container web image "web:1" port 80
  }
}

Example-specific requirements:
- Replicas must be configurable via values.yaml.
```

---

## Prompt 11: redis

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Convert the DSL model into a production-ready Helm chart.

Rules (strict):
- Output `Chart.yaml`, `values.yaml`, relevant `templates/*.yaml`.
- No hardcoding: all tunables in `values.yaml` via `.Values`.
- Use standard Kubernetes API versions; must pass `helm lint`.
- Output files only using `=== path ===` delimiters.

DSL model:
app redis {
  stateful cache {
    image "redis:7"
    storage "5Gi"
    service type ClusterIP port 6379
  }
}

Example-specific requirements:
- Use StatefulSet + Service.
- Use volumeClaimTemplates with storage size from values.yaml.
```

---

## Prompt 12: shop

**Copy/paste prompt:**

```
You are an expert Kubernetes and Helm engineer.

Task: Convert the DSL model below into a production-ready Helm chart.

Hard requirements:
- Generate: Chart.yaml, values.yaml, and templates/*.yaml (only what’s relevant).
- Extract ALL tunable values into values.yaml (images, tags, ports, replicas, resources, storage, ingress, hpa). Do not hardcode them in templates.
- Use standard Kubernetes API versions.
- Must pass `helm lint`.

Output format (strict): files only, using `=== filename ===` delimiters.

DSL model:
app shop {
  deployment frontend {
    image "shop/ui:2.0"
    container ui image "shop/ui:2.0" port 80
    service type ClusterIP port 80
  }
  ingress host "shop.example.com" tls true
}

Example-specific requirements:
- Generate templates/ingress.yaml with TLS enabled.
- Put host + TLS settings in values.yaml.
```
