## MODIFIED Requirements

### Requirement: OSGi bundle packaging

The generated POM SHALL configure the output project as an OSGi bundle with correct package exports and JAX-RS import range.

#### Scenario: Bundle manifest
- **WHEN** the generated project is built
- **THEN** the `maven-bundle-plugin` produces a bundle that exports the API and model packages and imports `jakarta.ws.rs;version="[4,5)"`

## ADDED Requirements

### Requirement: Jakarta APIs in generated code

The generator SHALL produce code and a POM that use `jakarta.ws.rs`, `jakarta.xml.bind`, CXF 4 and the Jackson Jakarta REST provider, and SHALL NOT produce references to `javax.ws.rs`, `javax.xml.bind` or `com.fasterxml.jackson.jaxrs`.

#### Scenario: API and model sources
- **WHEN** the generator runs
- **THEN** API interfaces import `jakarta.ws.rs`, model classes import `jakarta.xml.bind.annotation`, and no generated file refers to the old packages

#### Scenario: Activator provider
- **WHEN** the generator produces the activator
- **THEN** it uses `com.fasterxml.jackson.jakarta.rs.json.JacksonJsonProvider`

#### Scenario: Dependencies of the generated project
- **WHEN** the generator produces `pom.xml`
- **THEN** it depends on CXF 4 and `jackson-jakarta-rs-json-provider`, and the generated project compiles
