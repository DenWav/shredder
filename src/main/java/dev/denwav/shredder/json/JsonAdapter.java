package dev.denwav.shredder.json;

import dev.denwav.shredder.PackVersion;
import dev.denwav.shredder.Version;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/**
 * Use whatever JSON library is available on the classpath... /shrug
 */
public interface JsonAdapter {

    List<Class<? extends JsonAdapter>> ADAPTERS = List.of(
        GensonAdapter.class,
        GsonAdapter.class,
        JsonIoAdapter.class,
        MoshiAdapter.class,
        NewJacksonAdapter.class,
        OldJacksonAdapter.class,
        OrgJsonAdapter.class
    );

    static @Nullable Version parseVersion(final String json) {
        for (final Class<? extends JsonAdapter> adapter : ADAPTERS) {
            try {
                final JsonAdapter instance = adapter.getConstructor().newInstance();
                final Version version = instance.parseJson(json);
                if (version != null) {
                    return version;
                }
            } catch (final Throwable ignored) {
            }
        }
        return null;
    }

    @Nullable Version parseJson(final String json);

    @SuppressWarnings("unchecked")
    static @Nullable Version fromMap(final Map<String, Object> map) {
        try {
            return new Version(
                (String) map.get("id"),
                (String) map.get("name"),
                ((Number) map.get("world_version")).intValue(),
                (String) map.get("series_id"),
                ((Number) map.get("protocol_version")).longValue(),
                packVersion((Map<String, Object>) map.get("pack_version")),
                OffsetDateTime.parse((String) map.get("build_time")).toInstant(),
                (String) map.get("java_component"),
                ((Number) map.get("java_version")).intValue(),
                (boolean) map.get("stable"),
                (boolean) map.get("use_editor")
            );
        } catch (final Throwable ignored) {
            return null;
        }
    }

    private static PackVersion packVersion(final Map<String, Object> map) {
        return new PackVersion(
            ((Number) map.get("resource_major")).intValue(),
            ((Number) map.get("resource_minor")).intValue(),
            ((Number) map.get("data_major")).intValue(),
            ((Number) map.get("data_minor")).intValue()
        );
    }
}
