/*
 * Copyright 2012-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.github.dan323.assertj.jakarta.tests.osgi;

import static org.assertj.core.api.BDDAssertions.then;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.jar.JarFile;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.osgi.framework.Bundle;
import org.osgi.framework.BundleException;
import org.osgi.framework.Constants;
import org.osgi.framework.launch.Framework;
import org.osgi.framework.launch.FrameworkFactory;
import org.osgi.framework.wiring.FrameworkWiring;

/// Verifies that the OSGi metadata of the modules is enough for a framework to resolve them.
class OsgiResolution_Test {

  private static final String PREFIX = "assertj-jakarta-";

  @TempDir
  Path storage;

  @Test
  void should_resolve_all_the_modules() throws Exception {
    // GIVEN
    Framework framework = java.util.ServiceLoader.load(FrameworkFactory.class).iterator().next()
                                                 .newFramework(Map.of(Constants.FRAMEWORK_STORAGE, storage.toString()));
    framework.start();
    try {
      List<Bundle> bundles = installBundlesFromClasspath(framework);
      // WHEN
      framework.adapt(FrameworkWiring.class).resolveBundles(bundles);
      // THEN
      List<Bundle> modules = bundles.stream().filter(bundle -> bundle.getSymbolicName().startsWith(PREFIX)).toList();
      then(modules).hasSize(3);
      for (Bundle module : modules) {
        // start() explains why a bundle cannot be resolved
        module.start();
        then(module.getState()).as(module.getSymbolicName()).isEqualTo(Bundle.ACTIVE);
      }
    } finally {
      framework.stop();
      framework.waitForStop(10_000);
    }
  }

  private static List<Bundle> installBundlesFromClasspath(Framework framework) throws IOException, BundleException {
    List<Bundle> bundles = new ArrayList<>();
    for (String entry : System.getProperty("java.class.path").split(File.pathSeparator)) {
      File file = new File(entry);
      if (file.getName().endsWith(".jar") && !file.getName().contains("felix") && isBundle(file)) {
        bundles.add(framework.getBundleContext().installBundle(file.toURI().toString()));
      }
    }
    return bundles;
  }

  private static boolean isBundle(File file) throws IOException {
    try (JarFile jar = new JarFile(file)) {
      return jar.getManifest() != null && jar.getManifest().getMainAttributes().getValue(Constants.BUNDLE_SYMBOLICNAME) != null;
    }
  }

}
