package com.google.android.material.appbar;

/**
 * Migrated to Java 23
 * Original location: VMRuntime.java
 * Package: com.google.android.material.appbar
 */


public class VMRuntime {

    public static VMRuntime getRuntime() {
        throw new RuntimeException
    }

    // Use `Process.is64Bit()` instead
    public native boolean is64Bit();

    public native String vmInstructionSet(); // TODO: Add string validation method

    public native boolean isJavaDebuggable();
}
