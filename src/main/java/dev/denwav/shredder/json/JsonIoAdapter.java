package dev.denwav.shredder.json;

import com.cedarsoftware.io.JsonIo;
import com.cedarsoftware.io.ReadOptionsBuilder;
import dev.denwav.shredder.Version;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public final class JsonIoAdapter implements JsonAdapter {
    @Override
    public @Nullable Version parseJson(final String json) {
        try {
            @SuppressWarnings("unchecked")
            final Map<String, Object> map = JsonIo.toJava(json, ReadOptionsBuilder.getDefaultReadOptions())
                .asClass(Map.class);
            return JsonAdapter.fromMap(map);
        } catch (final Exception e) {
            return null;
        }
    }
}
