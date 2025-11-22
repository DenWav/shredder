package dev.denwav.shredder.json;

import com.owlike.genson.Genson;
import dev.denwav.shredder.Version;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public class GensonAdapter implements JsonAdapter {
    @Override
    public @Nullable Version parseJson(final String json) {
        try {
            @SuppressWarnings("unchecked")
            final var map = (Map<String, Object>) new Genson().deserialize(json, Object.class);
            return JsonAdapter.fromMap(map);
        } catch (final Exception e) {
            return null;
        }
    }
}
