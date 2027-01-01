# AGENTS.md — `src/main/java/hu/blackbelt/openapi/codegen`

OpenAPI Generator codegen package: the generator that produces the CXF JAX-RS client as an OSGi Declarative Services bundle.

| File | Purpose |
| --- | --- |
| `JavaCXFClientOsgiDsCodegen.java` | `JavaCXFClientOsgiDsCodegen` extends `JavaCXFClientCodegen`, name `jaxrs-cxf-client-osgi-ds`. Its constructor swaps the parent's api, api test and model templates for `osgi/ds/` copies. CLI options: `activatorPackage`, `activatorDsConfigurationRequired`, `useGzipFeature`, `useLoggingFeature`. The codegen never sets the test flags read by `api_test.mustache`. `fromModel` only calls super. |
