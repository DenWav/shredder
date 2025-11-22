package dev.denwav.shredder;

import com.google.common.jimfs.Configuration;
import com.google.common.jimfs.Jimfs;
import io.hosuaby.inject.resources.junit.jupiter.GivenJsonResource;
import io.hosuaby.inject.resources.junit.jupiter.TestWithResources;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HexFormat;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.AutoClose;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@TestWithResources
class ShredderTest {

    @AutoClose
    static FileSystem fs;
    static Path bundlerJar;

    @BeforeAll
    static void setup() throws IOException, InterruptedException {
        fs = Jimfs.newFileSystem(Configuration.unix());
        bundlerJar = fs.getPath("/server.jar");

        final var url = "https://piston-data.mojang.com/v1/objects/2d3568cd561daad8e80fdc605e64270ae8dd8aba/server.jar";
        try (final HttpClient client = HttpClient.newHttpClient()) {
            final HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

            final HttpResponse<Path> resp = client.send(req, HttpResponse.BodyHandlers.ofFile(bundlerJar));
            assertThat(resp.statusCode())
                .isBetween(200, 299);
        }
    }

    @Nested
    @TestWithResources
    class ReadTest {
        @GivenJsonResource(from = "/shred.json", gson = "global")
        Shred expected;

        @Test
        void testRead() throws IOException {
            final Shred actual = Shredder.shred(bundlerJar);

            assertThat(actual)
                .usingRecursiveComparison()
                .withEqualsForFields((actualPath, expectedPath) -> actualPath.toString().equals(expectedPath.toString()), "bundlerJar")
                .isEqualTo(this.expected);
        }
    }

    @Nested
    @TestWithResources
    class ExtractTest {
        @GivenJsonResource(from = "/extract.json", gson = "global")
        List<FileEntry> expected;

        @Test
        void testExtract() throws IOException {
            final Shred shred = Shredder.shred(bundlerJar);

            final List<FileEntry> actual;
            try (final FileSystem fs = Jimfs.newFileSystem(Configuration.unix())) {
                final Path root = fs.getPath("/");

                shred.extractTo(root);

                try (final Stream<Path> stream = Files.walk(root)) {
                    actual = stream.filter(Files::isRegularFile).map(f -> {
                        final String sha256sum;
                        try {
                            final byte[] bytes = Files.readAllBytes(f);
                            final byte[] hashed = Util.sha256Digest.digest(bytes);
                            sha256sum = HexFormat.of().formatHex(hashed);
                        } catch (final IOException e) {
                            throw new RuntimeException(e);
                        }
                        return new FileEntry(f.toString(), sha256sum);
                    }).toList();
                }
            }

            assertThat(actual).isEqualTo(this.expected);
        }
    }
}
