package dev.denwav.shredder;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public interface BundlerEntry {

    byte[] sha256sum();
    String path();

    String target();

    default void extract(final Path bundlerJar, final Path outputDir) throws IOException {
        try (final FileSystem fs = FileSystems.newFileSystem(bundlerJar)) {
            final Path root = fs.getPath("/");
            this.copy(root.resolve("META-INF/" + this.target()), outputDir);
        }
    }

    default void copy(final Path sourceRoot, final Path outputDir) throws IOException {
        final Path source = sourceRoot.resolve(this.path());
        final Path target = outputDir.resolve(this.path());

        Files.createDirectories(target.getParent());
        if (Files.exists(target)) {
            final byte[] bytes = Files.readAllBytes(target);
            final byte[] hashed = Util.sha256Digest.digest(bytes);
            if (Arrays.equals(hashed, this.sha256sum())) {
                return;
            }
            Files.delete(target);
        }

        Files.copy(source, target);
    }
}
