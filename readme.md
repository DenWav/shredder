# Shredder

Simple library for dealing with Mojang bundler jars.

Pulls in no dependencies, though some json library is needed in order to parse the `version.json` in the bundler jar. If
no applicable json library is present on the classpath it will just be skipped, and `Version` will be `null`.

JSON libraries supported:
* gson
* moshi
* jackson (both versions 2 and 3)
* json-io
* genson
* org.json

# Usage

```java
import dev.denwav.shredder.Shredder;

final Path bundlerJar;
final Shred shred = Shredder.shred(bundlerJar);
```
