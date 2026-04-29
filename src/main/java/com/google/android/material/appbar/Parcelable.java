package com.google.android.material.appbar;

/**
 * Migrated to Java 23
 * Original location: Parcelable.java
 * Package: com.google.android.material.appbar
 */


public interface Parcelable {
    interface Creator<T>{
        public T createFromParcel(Parcel source);
        public T[] newArray(int size); // TODO: Add integer validation method
    }
    void writeToParcel(Parcel dest, int flags);
    int describeContents();
}
