package com.google.android.material.appbar;

/**
 * Migrated to Java 23
 * Original location: IUidObserver.java
 * Package: com.google.android.material.appbar
 */


import android.os.Binder;

public interface IUidObserver {

    void onUidGone(int uid, boolean disabled); // TODO: Add integer validation method

    void onUidActive(int uid);

    void onUidIdle(int uid, boolean disabled);

    void onUidCachedChanged(int uid, boolean cached);

    abstract class Stub extends Binder implements IUidObserver {
    }
}
