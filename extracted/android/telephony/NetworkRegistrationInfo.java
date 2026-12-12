/*
 * Copyright 2017 The Android Open Source Project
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
public final class NetworkRegistrationInfo implements android.os.Parcelable {

NetworkRegistrationInfo() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int getAccessNetworkTechnology() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.Integer> getAvailableServices() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.telephony.CellIdentity getCellIdentity() { throw new RuntimeException("Stub!"); }

public int getDomain() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getRegisteredPlmn() { throw new RuntimeException("Stub!"); }

public int getRejectCause() { throw new RuntimeException("Stub!"); }

public int getTransportType() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isNetworkRegistered() { throw new RuntimeException("Stub!"); }

public boolean isNetworkRoaming() { throw new RuntimeException("Stub!"); }

public boolean isNetworkSearching() { throw new RuntimeException("Stub!"); }

public boolean isNonTerrestrialNetwork() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isRegistered() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isRoaming() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isSearching() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.NetworkRegistrationInfo> CREATOR;
static { CREATOR = null; }

public static final int DOMAIN_CS = 1; // 0x1

public static final int DOMAIN_CS_PS = 3; // 0x3

public static final int DOMAIN_PS = 2; // 0x2

public static final int DOMAIN_UNKNOWN = 0; // 0x0

public static final int NR_STATE_CONNECTED = 3; // 0x3

public static final int NR_STATE_NONE = 0; // 0x0

public static final int NR_STATE_NOT_RESTRICTED = 2; // 0x2

public static final int NR_STATE_RESTRICTED = 1; // 0x1

public static final int SERVICE_TYPE_DATA = 2; // 0x2

public static final int SERVICE_TYPE_EMERGENCY = 5; // 0x5

public static final int SERVICE_TYPE_MMS = 6; // 0x6

public static final int SERVICE_TYPE_SMS = 3; // 0x3

public static final int SERVICE_TYPE_UNKNOWN = 0; // 0x0

public static final int SERVICE_TYPE_VIDEO = 4; // 0x4

public static final int SERVICE_TYPE_VOICE = 1; // 0x1
}

