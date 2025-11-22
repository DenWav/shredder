package dev.denwav.shredder.json;

import com.squareup.moshi.Moshi;
import dev.denwav.shredder.Version;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public final class MoshiAdapter implements JsonAdapter {
    @Override
    public @Nullable Version parseJson(final String json) {
        try {
            @SuppressWarnings("unchecked")
            final Map<String, Object> map = new Moshi.Builder().build().adapter(Map.class).fromJson(json);
            if (map == null) {
                return null;
            }
            return JsonAdapter.fromMap(map);
        } catch (final Exception e) {
            return null;
        }
    }
}
