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
public class PermissionInfo extends android.content.pm.PackageItemInfo implements android.os.Parcelable {

@Deprecated
public PermissionInfo() { throw new RuntimeException("Stub!"); }

@Deprecated
public PermissionInfo(@android.annotation.NonNull android.content.pm.PermissionInfo orig) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getProtection() { throw new RuntimeException("Stub!"); }

public int getProtectionFlags() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence loadDescription(@android.annotation.NonNull android.content.pm.PackageManager pm) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int parcelableFlags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.pm.PermissionInfo> CREATOR;
static { CREATOR = null; }

public static final int FLAG_COSTS_MONEY = 1; // 0x1

public static final int FLAG_HARD_RESTRICTED = 4; // 0x4

public static final int FLAG_IMMUTABLY_RESTRICTED = 16; // 0x10

public static final int FLAG_INSTALLED = 1073741824; // 0x40000000

public static final int FLAG_SOFT_RESTRICTED = 8; // 0x8

public static final int PROTECTION_DANGEROUS = 1; // 0x1

public static final int PROTECTION_FLAG_APPOP = 64; // 0x40

public static final int PROTECTION_FLAG_DEVELOPMENT = 32; // 0x20

public static final int PROTECTION_FLAG_INSTALLER = 256; // 0x100

public static final int PROTECTION_FLAG_INSTANT = 4096; // 0x1000

public static final int PROTECTION_FLAG_PRE23 = 128; // 0x80

public static final int PROTECTION_FLAG_PREINSTALLED = 1024; // 0x400

public static final int PROTECTION_FLAG_PRIVILEGED = 16; // 0x10

public static final int PROTECTION_FLAG_RUNTIME_ONLY = 8192; // 0x2000

public static final int PROTECTION_FLAG_SETUP = 2048; // 0x800

@Deprecated public static final int PROTECTION_FLAG_SYSTEM = 16; // 0x10

public static final int PROTECTION_FLAG_VERIFIER = 512; // 0x200

public static final int PROTECTION_INTERNAL = 4; // 0x4

@Deprecated public static final int PROTECTION_MASK_BASE = 15; // 0xf

@Deprecated public static final int PROTECTION_MASK_FLAGS = 65520; // 0xfff0

public static final int PROTECTION_NORMAL = 0; // 0x0

public static final int PROTECTION_SIGNATURE = 2; // 0x2

@Deprecated public static final int PROTECTION_SIGNATURE_OR_SYSTEM = 3; // 0x3

public int descriptionRes;

public int flags;

@android.annotation.Nullable public java.lang.String group;

@android.annotation.Nullable public java.lang.CharSequence nonLocalizedDescription;

@Deprecated public int protectionLevel;
}

