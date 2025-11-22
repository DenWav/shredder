package dev.denwav.shredder;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record Shred(
    Path bundlerJar,
    List<BundlerLibrary> libraries,
    List<BundlerVersion> versions,
    List<String> classpath,
    String mainClass,
    @Nullable Version version,
    String bundlerFormatVersion
) {
    public void extractTo(final Path outputDir) throws IOException {
        try (final FileSystem fs = FileSystems.newFileSystem(this.bundlerJar)) {
            final Path root = fs.getPath("/");
            final Path librariesRoot = root.resolve("META-INF/libraries");
            final Path versionsRoot = root.resolve("META-INF/versions");
            for (final BundlerLibrary lib : this.libraries) {
                lib.copy(librariesRoot, outputDir.resolve("libraries"));
            }
            for (final BundlerVersion ver : this.versions) {
                ver.copy(versionsRoot, outputDir.resolve("versions"));
            }
        }
    }
}
