package hu.blackbelt.openapi;

/*-
 * #%L
 * Blackbelt :: OpeanAPI :: Codegen :: CXF JaxRS OSGi service client
 * %%
 * Copyright (C) 2018 - 2023 BlackBelt Technology
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */

import org.junit.BeforeClass;
import org.junit.ClassRule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.openapitools.codegen.ClientOptInput;
import org.openapitools.codegen.DefaultGenerator;
import org.openapitools.codegen.config.CodegenConfigurator;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class JakartaOutputTest {

  private static final Pattern OLD_API =
      Pattern.compile("javax\\.(ws\\.rs|servlet|xml\\.bind)|com\\.fasterxml\\.jackson\\.jaxrs|io\\.swagger\\.jaxrs");

  // a new folder: the generator does not overwrite an existing pom.xml
  @ClassRule
  public static final TemporaryFolder OUTPUT = new TemporaryFolder();

  private static List<File> generated;

  @BeforeClass
  public static void generate() {
    ClientOptInput input = new CodegenConfigurator()
        .setInputSpec(JakartaOutputTest.class.getResource("/test.yaml").getFile())
        .setGeneratorName("jaxrs-cxf-client-osgi-ds")
        .setOutputDir(OUTPUT.getRoot().getPath())
        .toClientOptInput();
    generated = new DefaultGenerator().opts(input).generate();
  }

  @Test
  public void generatedFilesDoNotUseOldApis() {
    assertFalse(generated.isEmpty());
    List<String> old = generated.stream()
        .filter(f -> OLD_API.matcher(read(f)).find())
        .map(File::getName)
        .collect(Collectors.toList());
    assertEquals("files with old APIs", List.of(), old);
  }

  @Test
  public void generatedCodeUsesJakarta() {
    assertTrue(content("TestServiceApi.java").contains("import jakarta.ws.rs.*;"));
    assertTrue(content("Event.java").contains("import jakarta.xml.bind.annotation.XmlType;"));
    assertTrue(content("ClientApiServiceActivator.java")
        .contains("import com.fasterxml.jackson.jakarta.rs.json.JacksonJsonProvider;"));
  }

  @Test
  public void generatedPomTargetsCxf4() {
    String pom = content("pom.xml");
    assertTrue(pom.contains("jakarta.ws.rs;version=\"[4,5)\""));
    assertTrue(pom.contains("<artifactId>jackson-jakarta-rs-json-provider</artifactId>"));
    assertTrue(pom.contains("<cxf-version>4.2.5</cxf-version>"));
  }

  private static String content(String name) {
    return generated.stream().filter(f -> f.getName().equals(name)).findFirst()
        .map(JakartaOutputTest::read)
        .orElseThrow(() -> new AssertionError(name + " was not generated"));
  }

  private static String read(File file) {
    try {
      return new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }
}
