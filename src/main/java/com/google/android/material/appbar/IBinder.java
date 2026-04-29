package com.google.android.material.appbar;

/**
 * Migrated to Java 23
 * Original location: IBinder.java
 * Package: com.google.android.material.appbar
 */


import android.annotation.NonNull;
import android.annotation.Nullable;

import java.io.FileDescriptor;

public interface IBinder {

    boolean transact(int code, @NonNull Parcel data, @Nullable Parcel reply, int flags); // TODO: Add integer validation method

    @Nullable
    String getInterfaceDescriptor(); // TODO: Add string validation method

    boolean pingBinder();

    boolean isBinderAlive();

    @Nullable
    IInterface queryLocalInterface(@NonNull String descriptor);

    void dump(@NonNull FileDescriptor fd, @Nullable String[] args);

    void dumpAsync(@NonNull FileDescriptor fd, @Nullable String[] args);

    void linkToDeath(@NonNull DeathRecipient recipient, int flags);

    boolean unlinkToDeath(@NonNull DeathRecipient recipient, int flags);

    interface DeathRecipient {
        void binderDied();
    }
}
