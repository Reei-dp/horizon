/*
 * Copyright (C) 2014 The Android Open Source Project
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


package android.telephony;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PreciseDataConnectionState implements android.os.Parcelable {

PreciseDataConnectionState() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.telephony.data.ApnSetting getApnSetting() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

public int getLastCauseCode() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.net.LinkProperties getLinkProperties() { throw new RuntimeException("Stub!"); }

public int getNetworkType() { throw new RuntimeException("Stub!"); }

public int getNetworkValidationStatus() { throw new RuntimeException("Stub!"); }

public int getState() { throw new RuntimeException("Stub!"); }

public int getTransportType() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.PreciseDataConnectionState> CREATOR;
static { CREATOR = null; }

public static final int NETWORK_VALIDATION_FAILURE = 4; // 0x4

public static final int NETWORK_VALIDATION_IN_PROGRESS = 2; // 0x2

public static final int NETWORK_VALIDATION_NOT_REQUESTED = 1; // 0x1

public static final int NETWORK_VALIDATION_SUCCESS = 3; // 0x3

public static final int NETWORK_VALIDATION_UNSUPPORTED = 0; // 0x0
}

