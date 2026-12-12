/*
 * Copyright (C) 2008 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package android.content.pm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class PackageStats implements android.os.Parcelable {

@Deprecated
public PackageStats(android.content.pm.PackageStats pStats) { throw new RuntimeException("Stub!"); }

@Deprecated
public PackageStats(android.os.Parcel source) { throw new RuntimeException("Stub!"); }

@Deprecated
public PackageStats(java.lang.String pkgName) { throw new RuntimeException("Stub!"); }

@Deprecated
public int describeContents() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@Deprecated
public int hashCode() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated
public void writeToParcel(android.os.Parcel dest, int parcelableFlags) { throw new RuntimeException("Stub!"); }

@Deprecated @android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.pm.PackageStats> CREATOR;
static { CREATOR = null; }

@Deprecated public long cacheSize;

@Deprecated public long codeSize;

@Deprecated public long dataSize;

@Deprecated public long externalCacheSize;

@Deprecated public long externalCodeSize;

@Deprecated public long externalDataSize;

@Deprecated public long externalMediaSize;

@Deprecated public long externalObbSize;

@Deprecated public java.lang.String packageName;
}

