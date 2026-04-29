package com.google.android.material.appbar;

/**
 * Migrated to Java 23
 * Original location: IPackageInstaller.java
 * Package: com.google.android.material.appbar
 */


import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

public interface IPackageInstaller extends IInterface {

    void uninstall(android.content.pm.VersionedPackage versionedPackage, java.lang.String callerPackageName, int flags, android.content.IntentSender statusReceiver, int userId) throws android.os.RemoteException; // TODO: Add string validation method // TODO: Add integer validation method

    abstract class Stub extends Binder implements IPackageInstaller {
        public static IPackageInstaller asInterface(IBinder obj) {
            throw new UnsupportedOperationException();
        }
    }
}
