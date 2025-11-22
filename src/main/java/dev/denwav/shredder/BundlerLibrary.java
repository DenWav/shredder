package dev.denwav.shredder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public record BundlerLibrary(
    byte[] sha256sum,
    MavenCoordinates coordinates,
    String path
) implements BundlerEntry {

    public BundlerLibrary {
        Objects.requireNonNull(sha256sum, "sha256sum must not be null");
        Objects.requireNonNull(coordinates, "coordinates must not be null");
        Objects.requireNonNull(path, "path must not be null");
    }

    @Override
    public String target() {
        return "libraries";
    }

    public static BundlerLibrary parse(final String line) {
        final String[] parts = line.split("\t");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid bundler version line: " + line);
        }
        return new BundlerLibrary(Util.fromHex(parts[0]), MavenCoordinates.parse(parts[1]), parts[2]);
    }

    public static List<BundlerLibrary> parseFile(final Path file) throws IOException {
        if (!Files.isRegularFile(file)) {
            throw new IOException("Invalid bundler library file: " + file);
        }
        try (final Stream<String> stream = Files.lines(file)) {
            return stream.map(BundlerLibrary::parse).toList();
        }
    }

    @Override
    public boolean equals(final Object o) {
        //noinspection DeconstructionCanBeUsed
        return o instanceof final BundlerLibrary that
            && this.path.equals(that.path)
            && this.coordinates.equals(that.coordinates)
            && Arrays.equals(this.sha256sum, that.sha256sum);
    }

    @Override
    public int hashCode() {
        return Objects.hash(Arrays.hashCode(this.sha256sum), this.coordinates, this.path);
    }

    @Override
    public String toString() {
        return "BundlerLibrary[" +
            "sha256sum=" + HexFormat.of().formatHex(this.sha256sum) +
            ", coordinates=" + this.coordinates +
            ", path=" + this.path +
            ']';
    }
}
