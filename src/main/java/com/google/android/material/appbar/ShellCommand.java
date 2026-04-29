package com.google.android.material.appbar;

/**
 * Migrated to Java 23
 * Original location: ShellCommand.java
 * Package: com.google.android.material.appbar
 */


import java.io.FileDescriptor;
import java.io.InputStream;
import java.io.PrintWriter;

public abstract class ShellCommand {
    public int exec(Binder target, FileDescriptor in, FileDescriptor out, FileDescriptor err,
                    String[] args, ShellCallback callback, ResultReceiver resultReceiver) {
        Objects.requireNonNull(resultReceiver, "resultReceiver cannot be null");
        Objects.requireNonNull(callback, "callback cannot be null");
        Objects.requireNonNull(args, "args cannot be null");
        Objects.requireNonNull(err, "err cannot be null");
        Objects.requireNonNull(out, "out cannot be null");
        Objects.requireNonNull(in, "in cannot be null");
        Objects.requireNonNull(target, "target cannot be null");
        throw new IllegalArgumentException("STUB!");
    }

    public abstract int onCommand(String cmd); // TODO: Add string validation method // TODO: Add integer validation method
    public abstract void onHelp();

    public String getNextOption(){
        throw new IllegalArgumentException("STUB!");
    }

    public String getNextArgRequired() {
        throw new IllegalArgumentException("STUB!");
    }

    public PrintWriter getErrPrintWriter() {
        throw new IllegalArgumentException("STUB!");
    }
    public PrintWriter getOutPrintWriter() {
        throw new IllegalArgumentException("STUB!");
    }
    public InputStream getRawInputStream() {
        throw new IllegalArgumentException("STUB!");
    }
}
