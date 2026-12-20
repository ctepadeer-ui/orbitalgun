package com.orbitalcannon.mod.strike;

public enum StrikeType {
    KINETIC("Кінетичний «Спис»"),
    ION("Іонний промінь"),
    EMP("ЕМІ-імпульс");

    private final String displayName;

    StrikeType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public StrikeType next() {
        StrikeType[] values = values();
        return values[(ordinal() + 1) % values.length];
    }

    public static StrikeType fromId(int id) {
        StrikeType[] values = values();
        if (id < 0 || id >= values.length) return KINETIC;
        return values[id];
    }
}
