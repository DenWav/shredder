package dev.denwav.shredder.json;

import dev.denwav.shredder.Version;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.json.JsonMapper;

public final class NewJacksonAdapter implements JsonAdapter {
    @Override
    public @Nullable Version parseJson(final String json) {
        try {
            @SuppressWarnings("unchecked")
            final Map<String, Object> map = new JsonMapper().readValue(json, Map.class);
            return JsonAdapter.fromMap(map);
        } catch (final Exception ignored) {
            return null;
        }
    }
}
