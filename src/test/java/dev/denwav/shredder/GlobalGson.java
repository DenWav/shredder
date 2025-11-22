package dev.denwav.shredder;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import io.hosuaby.inject.resources.junit.jupiter.TestsAdvice;
import io.hosuaby.inject.resources.junit.jupiter.WithGson;
import java.io.IOException;
import java.nio.file.Path;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.HexFormat;

@TestsAdvice
public final class GlobalGson {
    @WithGson("global")
    Gson gson() {
        return new GsonBuilder().registerTypeAdapter(Instant.class, new TypeAdapter<Instant>() {
                @Override
                public void write(final JsonWriter out, final Instant value) throws IOException {
                    out.value(value.atOffset(ZoneOffset.UTC).toString());
                }

                @Override
                public Instant read(final JsonReader in) throws IOException {
                    return OffsetDateTime.parse(in.nextString()).toInstant();
                }
            }).registerTypeHierarchyAdapter(Path.class, new TypeAdapter<Path>() {
                @Override
                public void write(final JsonWriter out, final Path value) throws IOException {
                    out.value(value.toString());
                }

                @Override
                public Path read(final JsonReader in) throws IOException {
                    return Path.of(in.nextString());
                }
            }).registerTypeAdapter(byte[].class, new TypeAdapter<byte[]>() {
                @Override
                public void write(final JsonWriter out, final byte[] value) throws IOException {
                    out.value(HexFormat.of().formatHex(value));
                }

                @Override
                public byte[] read(final JsonReader in) throws IOException {
                    return HexFormat.of().parseHex(in.nextString());
                }
            })
            .create();
    }
}
