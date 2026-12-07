package io.github.ciph3rj.atramentum.util;

public record Range(int min, int max) {
    public static Range create(int min, int max) {
        return new Range(min, max);
    }
    public boolean inInRange(int value) {
        return value >= min && value <= max;
    }
}
