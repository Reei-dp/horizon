/*
 * Copyright (C) 2022 The Android Open Source Project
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


package android.app.admin;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PackagePolicy implements android.os.Parcelable {

public PackagePolicy(int policyType) { throw new RuntimeException("Stub!"); }

public PackagePolicy(int policyType, @android.annotation.NonNull java.util.Set<java.lang.String> packageNames) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object thatObject) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> getPackageNames() { throw new RuntimeException("Stub!"); }

public int getPolicyType() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.admin.PackagePolicy> CREATOR;
static { CREATOR = null; }

public static final int PACKAGE_POLICY_ALLOWLIST = 3; // 0x3

public static final int PACKAGE_POLICY_ALLOWLIST_AND_SYSTEM = 2; // 0x2

public static final int PACKAGE_POLICY_BLOCKLIST = 1; // 0x1
}

