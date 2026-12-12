/*
 * Copyright (C) 2018 The Android Open Source Project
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

package android.telephony.data;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ApnSetting implements android.os.Parcelable {

ApnSetting() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

public java.lang.String getApnName() { throw new RuntimeException("Stub!"); }

public int getApnTypeBitmask() { throw new RuntimeException("Stub!"); }

public int getAuthType() { throw new RuntimeException("Stub!"); }

public int getCarrierId() { throw new RuntimeException("Stub!"); }

public java.lang.String getEntryName() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.net.InetAddress getMmsProxyAddress() { throw new RuntimeException("Stub!"); }

public java.lang.String getMmsProxyAddressAsString() { throw new RuntimeException("Stub!"); }

public int getMmsProxyPort() { throw new RuntimeException("Stub!"); }

public android.net.Uri getMmsc() { throw new RuntimeException("Stub!"); }

public int getMtuV4() { throw new RuntimeException("Stub!"); }

public int getMtuV6() { throw new RuntimeException("Stub!"); }

public int getMvnoType() { throw new RuntimeException("Stub!"); }

public int getNetworkTypeBitmask() { throw new RuntimeException("Stub!"); }

public java.lang.String getOperatorNumeric() { throw new RuntimeException("Stub!"); }

public java.lang.String getPassword() { throw new RuntimeException("Stub!"); }

public int getProfileId() { throw new RuntimeException("Stub!"); }

public int getProtocol() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.net.InetAddress getProxyAddress() { throw new RuntimeException("Stub!"); }

public java.lang.String getProxyAddressAsString() { throw new RuntimeException("Stub!"); }

public int getProxyPort() { throw new RuntimeException("Stub!"); }

public int getRoamingProtocol() { throw new RuntimeException("Stub!"); }

public java.lang.String getUser() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isAlwaysOn() { throw new RuntimeException("Stub!"); }

public boolean isEnabled() { throw new RuntimeException("Stub!"); }

public boolean isPersistent() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final int AUTH_TYPE_CHAP = 2; // 0x2

public static final int AUTH_TYPE_NONE = 0; // 0x0

public static final int AUTH_TYPE_PAP = 1; // 0x1

public static final int AUTH_TYPE_PAP_OR_CHAP = 3; // 0x3

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.data.ApnSetting> CREATOR;
static { CREATOR = null; }

public static final int MVNO_TYPE_GID = 2; // 0x2

public static final int MVNO_TYPE_ICCID = 3; // 0x3

public static final int MVNO_TYPE_IMSI = 1; // 0x1

public static final int MVNO_TYPE_SPN = 0; // 0x0

public static final int PROTOCOL_IP = 0; // 0x0

public static final int PROTOCOL_IPV4V6 = 2; // 0x2

public static final int PROTOCOL_IPV6 = 1; // 0x1

public static final int PROTOCOL_NON_IP = 4; // 0x4

public static final int PROTOCOL_PPP = 3; // 0x3

public static final int PROTOCOL_UNSTRUCTURED = 5; // 0x5

public static final int TYPE_BIP = 8192; // 0x2000

public static final int TYPE_CBS = 128; // 0x80

public static final int TYPE_DEFAULT = 17; // 0x11

public static final int TYPE_DUN = 8; // 0x8

public static final int TYPE_EMERGENCY = 512; // 0x200

public static final int TYPE_ENTERPRISE = 16384; // 0x4000

public static final int TYPE_FOTA = 32; // 0x20

public static final int TYPE_HIPRI = 16; // 0x10

public static final int TYPE_IA = 256; // 0x100

public static final int TYPE_IMS = 64; // 0x40

public static final int TYPE_MCX = 1024; // 0x400

public static final int TYPE_MMS = 2; // 0x2

public static final int TYPE_OEM_PAID = 65536; // 0x10000

public static final int TYPE_OEM_PRIVATE = 131072; // 0x20000

public static final int TYPE_RCS = 32768; // 0x8000

public static final int TYPE_SUPL = 4; // 0x4

public static final int TYPE_VSIM = 4096; // 0x1000

public static final int TYPE_XCAP = 2048; // 0x800
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public android.telephony.data.ApnSetting build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setAlwaysOn(boolean alwaysOn) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setApnName(@android.annotation.Nullable java.lang.String apnName) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setApnTypeBitmask(int apnTypeBitmask) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setAuthType(int authType) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setCarrierEnabled(boolean carrierEnabled) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setCarrierId(int carrierId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setEntryName(@android.annotation.Nullable java.lang.String entryName) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setMmsProxyAddress(@android.annotation.Nullable java.lang.String mmsProxy) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.telephony.data.ApnSetting.Builder setMmsProxyAddress(java.net.InetAddress mmsProxy) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setMmsProxyPort(int mmsPort) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setMmsc(@android.annotation.Nullable android.net.Uri mmsc) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setMtuV4(int mtuV4) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setMtuV6(int mtuV6) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setMvnoType(int mvnoType) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setNetworkTypeBitmask(int networkTypeBitmask) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setOperatorNumeric(@android.annotation.Nullable java.lang.String operatorNumeric) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setPassword(@android.annotation.Nullable java.lang.String password) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setPersistent(boolean isPersistent) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setProfileId(int profileId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setProtocol(int protocol) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setProxyAddress(@android.annotation.Nullable java.lang.String proxy) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.telephony.data.ApnSetting.Builder setProxyAddress(java.net.InetAddress proxy) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setProxyPort(int port) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setRoamingProtocol(int roamingProtocol) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.ApnSetting.Builder setUser(@android.annotation.Nullable java.lang.String user) { throw new RuntimeException("Stub!"); }
}

}

