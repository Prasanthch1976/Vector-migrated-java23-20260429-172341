package com.google.android.material.appbar;

/**
 * Migrated to Java 23
 * Original location: IPowerManager.java
 * Package: com.google.android.material.appbar
 */


public interface IPowerManager extends IInterface {
    void reboot(boolean confirm, String reason, boolean wait) throws RemoteException; // TODO: Add string validation method

    abstract class Stub extends Binder implements IPowerManager {

        public static IPowerManager asInterface(IBinder obj) {
            throw new UnsupportedOperationException();
        }
    }
}
