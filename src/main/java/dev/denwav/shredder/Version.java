package dev.denwav.shredder;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record Version(
    @Nullable String id,
    @Nullable String name,
    int worldVersion,
    @Nullable String seriesId,
    long protocolVersion,
    @Nullable PackVersion packVersion,
    @Nullable Instant buildTime,
    @Nullable String javaComponent,
    int javaVersion,
    boolean stable,
    boolean useEditor
) {
}
