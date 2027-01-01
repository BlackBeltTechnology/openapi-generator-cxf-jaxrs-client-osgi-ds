# AGENTS.md — `src/main/resources/JavaJaxRS/cxf/osgi/ds`

Mustache templates of the CXF JAX-RS client OSGi DS generator: the API interface, API tests, model classes, the OSGi service activator and the bundle `pom.xml`.

| File | Purpose |
| --- | --- |
| `api.mustache` | JAX-RS client interface: one method per operation with `@ApiOperation` and `@ApiResponses`; `@Path` is on the interface, and on methods only for subresource operations. With `useBeanValidation` it imports `javax.validation` next to `jakarta.ws.rs` imports. |
| `api_test.mustache` | JUnit 4 test per operation. `@Before` creates the client with `JAXRSClientFactory`. Each test declares null arguments, but the `api` call is commented out, so the assertion and the call are both commented out, and the body ends with a "TODO: test validations" comment. `useGzipFeatureForTests` and `useLoggingFeatureForTests` gate the interceptors. |
| `model.mustache` | Output per model: `enumOuterClass` for enums, `osgi/ds/pojo` for classes. Adds `Serializable` when `serializableModel` is set. |
| `modelServiceActivator.mustache` | `ClientApiServiceActivator`: a `@Component` with a `Config` (endpoint, `log_payload`, timeouts) and one `registerService` per API. `ConfigurationPolicy`, `GZIPOutInterceptor`, `GZIPInInterceptor` and `LoggingOutInterceptor` are used without imports, so the output does not compile when those blocks are on. |
| `pojo.mustache` | Partial for model classes: fields with `@ApiModelProperty` and optional `@XmlElement`, getters with `@JsonProperty`, setters, fluent setters, `add*Item` and `put*Item` for containers, `toString`. Read-only properties get no setter. |
| `pom.mustache` | `pom.xml` for `bundle` packaging: `maven-bundle-plugin` exports, CXF, Jackson and Swagger dependencies. Enables the `sonatype-snapshots` repository. The `jetty-version` and `servlet-api-version` properties are not used in this file. |
