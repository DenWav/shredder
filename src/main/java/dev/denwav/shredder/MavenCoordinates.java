package dev.denwav.shredder;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

public record MavenCoordinates(
    String group,
    String module,
    String version,
    @Nullable String classifier
) {
    public MavenCoordinates {
        Objects.requireNonNull(group, "group must not be null");
        Objects.requireNonNull(module, "module must not be null");
        Objects.requireNonNull(version, "version must not be null");
    }

    public static MavenCoordinates parse(final String coordinates) {
        final String[] parts = coordinates.split(":");
        if (parts.length == 3) {
            return new MavenCoordinates(parts[0], parts[1], parts[2], null);
        } else if (parts.length == 4) {
            return new MavenCoordinates(parts[0], parts[1], parts[2], parts[3]);
        }
        throw new IllegalArgumentException("Invalid Maven coordinates format: " + coordinates);
    }

    @Override
    public String toString() {
        if (this.classifier == null) {
            return  this.group + ":" + this.module + ":" + this.version;
        } else {
            return  this.group + ":" + this.module + ":" + this.version + ":" + this.classifier;
        }
    }
}
