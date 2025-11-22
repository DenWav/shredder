package dev.denwav.shredder;

import dev.denwav.shredder.json.JsonAdapter;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Properties;

public final class Shredder {
    public static Shred shred(final Path bundlerJar) throws IOException {
        try (final FileSystem fs = FileSystems.newFileSystem(bundlerJar)) {
            final Path root = fs.getPath("/");

            final Path versionFile = root.resolve("version.json");
            final var version = JsonAdapter.parseVersion(Files.readString(versionFile));

            final Properties manifest = new Properties();
            try (final BufferedReader reader = Files.newBufferedReader(root.resolve("META-INF/MANIFEST.MF"))) {
                manifest.load(reader);
            }

            return new Shred(
                bundlerJar,
                BundlerLibrary.parseFile(root.resolve("META-INF/libraries.list")),
                BundlerVersion.parseFile(root.resolve("META-INF/versions.list")),
                List.of(Files.readString(root.resolve("META-INF/classpath-joined")).split(";")),
                Files.readString(root.resolve("META-INF/main-class")),
                version,
                manifest.getProperty("Bundler-Format")
            );
        }
    }
}
