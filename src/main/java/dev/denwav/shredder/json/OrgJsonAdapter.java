package dev.denwav.shredder.json;

import dev.denwav.shredder.Version;
import java.util.Map;
import org.json.JSONObject;
import org.jspecify.annotations.Nullable;

public final class OrgJsonAdapter implements JsonAdapter {
    @Override
    public @Nullable Version parseJson(final String json) {
        final Map<String, Object> map = new JSONObject(json).toMap();
        return JsonAdapter.fromMap(map);
    }
}
