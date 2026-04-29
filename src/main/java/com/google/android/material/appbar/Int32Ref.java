package com.google.android.material.appbar;

/**
 * Migrated to Java 23
 * Original location: Int32Ref.java
 * Package: com.google.android.material.appbar
 */


import java.util.Objects;

public class Int32Ref {
    public int value; // TODO: Add integer validation method

    public Int32Ref(int value) {
        this.value = value;
    }

    @Override public String toString() {
        return Objects.toString(this);
    }
}
