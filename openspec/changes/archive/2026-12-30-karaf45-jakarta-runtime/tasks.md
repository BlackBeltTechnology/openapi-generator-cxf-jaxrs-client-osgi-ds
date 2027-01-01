## Tasks for openapi-generator-cxf-jaxrs-client-osgi-ds

Part of feature: **karaf45-jakarta-runtime**

# openapi-generator-cxf-jaxrs-client-osgi-ds (rank 1)

Change `karaf45-jakarta-runtime`. Build and test on JDK 21.

- [x] Run `python openspec/changes/karaf45-jakarta-runtime/convert-jakarta.py <module>` from the superproject, in a commit of its own (design D2, D3) — run; the orchestrator commits. The script does not convert Maven coordinates in `*.mustache`, so these were changed by hand
- [x] Convert `*.hbs` templates and expected test output — the module has no `*.hbs` and no expected output. Its `*.mustache` templates are converted, and the parent templates with `javax` imports are replaced by Jakarta copies
- [x] Set `<revision>` in `pom.xml` from 1.0.2 to 2.0.0, keep a `-SNAPSHOT` suffix if there is one (design D5)
- [x] The module build passes, with the command from the agent prompt — run through `uv` with a placeholder `JUDO_GITHUB_TOKEN`, because the local Python has no `colorama` and no token is set

