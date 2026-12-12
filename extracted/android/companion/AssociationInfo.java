/*
 * Copyright (C) 2019 The Android Open Source Project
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

package android.companion;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AssociationInfo implements android.os.Parcelable {

AssociationInfo() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.companion.AssociatedDevice getAssociatedDevice() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.companion.DeviceId getDeviceId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.net.MacAddress getDeviceMacAddress() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getDeviceProfile() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getDisplayName() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

public int getSystemDataSyncFlags() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isSelfManaged() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.companion.AssociationInfo> CREATOR;
static { CREATOR = null; }
}

