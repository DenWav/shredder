package dev.denwav.shredder;

public record PackVersion(
    int resourceMajor,
    int resourceMinor,
    int dataMajor,
    int dataMinor
) {
}
