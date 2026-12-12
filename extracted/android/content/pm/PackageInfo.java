/*
 * Copyright (C) 2007 The Android Open Source Project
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
public class PackageInfo implements android.os.Parcelable {

public PackageInfo() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getApexPackageName() { throw new RuntimeException("Stub!"); }

public long getArchiveTimeMillis() { throw new RuntimeException("Stub!"); }

public long getLongVersionCode() { throw new RuntimeException("Stub!"); }

public void setLongVersionCode(long longVersionCode) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int parcelableFlags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.pm.PackageInfo> CREATOR;
static { CREATOR = null; }

public static final int INSTALL_LOCATION_AUTO = 0; // 0x0

public static final int INSTALL_LOCATION_INTERNAL_ONLY = 1; // 0x1

public static final int INSTALL_LOCATION_PREFER_EXTERNAL = 2; // 0x2

public static final int REQUESTED_PERMISSION_GRANTED = 2; // 0x2

public static final int REQUESTED_PERMISSION_IMPLICIT = 4; // 0x4

public static final int REQUESTED_PERMISSION_NEVER_FOR_LOCATION = 65536; // 0x10000

@android.annotation.Nullable public android.content.pm.ActivityInfo[] activities;

@android.annotation.Nullable public android.content.pm.ApplicationInfo applicationInfo;

@android.annotation.Nullable public android.content.pm.Attribution[] attributions;

public int baseRevisionCode;

@android.annotation.Nullable public android.content.pm.ConfigurationInfo[] configPreferences;

@android.annotation.Nullable public android.content.pm.FeatureGroupInfo[] featureGroups;

public long firstInstallTime;

@android.annotation.Nullable public int[] gids;

public int installLocation = 1; // 0x1

@android.annotation.Nullable public android.content.pm.InstrumentationInfo[] instrumentation;

public boolean isApex;

public long lastUpdateTime;

@android.annotation.NonNull public java.lang.String packageName;

@android.annotation.Nullable public android.content.pm.PermissionInfo[] permissions;

@android.annotation.Nullable public android.content.pm.ProviderInfo[] providers;

@android.annotation.Nullable public android.content.pm.ActivityInfo[] receivers;

@android.annotation.Nullable public android.content.pm.FeatureInfo[] reqFeatures;

@android.annotation.Nullable public java.lang.String[] requestedPermissions;

@android.annotation.Nullable public int[] requestedPermissionsFlags;

@android.annotation.Nullable public android.content.pm.ServiceInfo[] services;

@android.annotation.Nullable public java.lang.String sharedUserId;

public int sharedUserLabel;

@Deprecated @android.annotation.Nullable public android.content.pm.Signature[] signatures;

@android.annotation.Nullable public android.content.pm.SigningInfo signingInfo;

@android.annotation.NonNull public java.lang.String[] splitNames;

@android.annotation.NonNull public int[] splitRevisionCodes;

@Deprecated public int versionCode;

@android.annotation.Nullable public java.lang.String versionName;
}

