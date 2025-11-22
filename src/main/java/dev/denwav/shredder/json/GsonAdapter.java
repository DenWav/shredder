package dev.denwav.shredder.json;

import com.google.gson.Gson;
import dev.denwav.shredder.Version;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public final class GsonAdapter implements JsonAdapter {
    @Override
    public @Nullable Version parseJson(final String json) {
        try {
            @SuppressWarnings("unchecked")
            final Map<String, Object> map = new Gson().fromJson(json, Map.class);
            return JsonAdapter.fromMap(map);
        } catch (final Exception ignored) {
            return null;
        }
    }
}
