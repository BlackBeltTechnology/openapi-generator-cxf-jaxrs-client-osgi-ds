# AGENTS.md — `src/test/java/hu/blackbelt/openapi`

JUnit 4 tests for the `jaxrs-cxf-client-osgi-ds` OpenAPI generator: one checks the Jakarta output of a generated client, the other runs the generator as a sample.

| File | Purpose |
| --- | --- |
| `JakartaOutputTest.java` | `@BeforeClass generate()` runs `DefaultGenerator` on `test.yaml` into a `@ClassRule` `TemporaryFolder`. `generatedFilesDoNotUseOldApis` matches `javax.ws.rs`, `javax.servlet`, `javax.xml.bind` and Jackson/swagger jaxrs text anywhere, not only imports. `generatedCodeUsesJakarta` checks three generated files. `generatedPomTargetsCxf4` expects CXF `4.2.5`. |
| `SampleRunner.java` | JUnit 4 `runGenerator` calls `OpenAPIGenerator.main` with `generate` on `test.yaml`, sets `pubName` to `sample_app` and `activatorPackage` to `org.activator`, and writes to `target/` plus the class name. It has no assertion, so it passes unless the generator throws. |
