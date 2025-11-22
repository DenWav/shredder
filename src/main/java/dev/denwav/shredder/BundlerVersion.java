package dev.denwav.shredder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public record BundlerVersion(
    byte[] sha256sum,
    String name,
    String path
) implements BundlerEntry {

    public BundlerVersion {
        Objects.requireNonNull(sha256sum, "sha256sum must not be null");
        Objects.requireNonNull(name, "name must not be null");
        Objects.requireNonNull(path, "path must not be null");
    }

    @Override
    public String target() {
        return "versions";
    }

    public static BundlerVersion parse(final String line) {
        final String[] parts = line.split("\t");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid bundler version line: " + line);
        }
        return new BundlerVersion(Util.fromHex(parts[0]), parts[1], parts[2]);
    }

    public static List<BundlerVersion> parseFile(final Path file) throws IOException {
        if (!Files.isRegularFile(file)) {
            throw new IOException("Invalid bundler versions file: " + file);
        }
        try (final Stream<String> stream = Files.lines(file)) {
            return stream.map(BundlerVersion::parse).toList();
        }
    }

    @Override
    public boolean equals(final Object o) {
        //noinspection DeconstructionCanBeUsed
        return o instanceof final BundlerVersion that
            && this.name.equals(that.name)
            && this.path.equals(that.path)
            && Arrays.equals(this.sha256sum, that.sha256sum);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(this.sha256sum), this.name, this.path);
    }

    @Override
    public String toString() {
        return "BundlerVersion[" +
            "sha256sum=" + HexFormat.of().formatHex(this.sha256sum) +
            ", name=" + this.name +
            ", path=" + this.path +
            ']';
    }
}
