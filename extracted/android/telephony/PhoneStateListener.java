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


package android.telephony;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class PhoneStateListener {

@Deprecated
public PhoneStateListener() { throw new RuntimeException("Stub!"); }

@Deprecated
public PhoneStateListener(@android.annotation.NonNull java.util.concurrent.Executor executor) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onActiveDataSubscriptionIdChanged(int subId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onBarringInfoChanged(@android.annotation.NonNull android.telephony.BarringInfo barringInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallDisconnectCauseChanged(int disconnectCause, int preciseDisconnectCause) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallForwardingIndicatorChanged(boolean cfi) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallStateChanged(int state, java.lang.String phoneNumber) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCellInfoChanged(java.util.List<android.telephony.CellInfo> cellInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCellLocationChanged(android.telephony.CellLocation location) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDataActivity(int direction) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDataConnectionStateChanged(int state) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDataConnectionStateChanged(int state, int networkType) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDisplayInfoChanged(@android.annotation.NonNull android.telephony.TelephonyDisplayInfo telephonyDisplayInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onEmergencyNumberListChanged(@android.annotation.NonNull java.util.Map<java.lang.Integer,java.util.List<android.telephony.emergency.EmergencyNumber>> emergencyNumberList) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onImsCallDisconnectCauseChanged(@android.annotation.NonNull android.telephony.ims.ImsReasonInfo imsReasonInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onMessageWaitingIndicatorChanged(boolean mwi) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPreciseDataConnectionStateChanged(@android.annotation.NonNull android.telephony.PreciseDataConnectionState dataConnectionState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRegistrationFailed(@android.annotation.NonNull android.telephony.CellIdentity cellIdentity, @android.annotation.NonNull java.lang.String chosenPlmn, int domain, int causeCode, int additionalCauseCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onServiceStateChanged(android.telephony.ServiceState serviceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onSignalStrengthChanged(int asu) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onSignalStrengthsChanged(android.telephony.SignalStrength signalStrength) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onUserMobileDataStateChanged(boolean enabled) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int LISTEN_ACTIVE_DATA_SUBSCRIPTION_ID_CHANGE = 4194304; // 0x400000

@Deprecated public static final int LISTEN_BARRING_INFO = -2147483648; // 0x80000000

@Deprecated public static final int LISTEN_CALL_DISCONNECT_CAUSES = 33554432; // 0x2000000

@Deprecated public static final int LISTEN_CALL_FORWARDING_INDICATOR = 8; // 0x8

@Deprecated public static final int LISTEN_CALL_STATE = 32; // 0x20

@Deprecated public static final int LISTEN_CELL_INFO = 1024; // 0x400

@Deprecated public static final int LISTEN_CELL_LOCATION = 16; // 0x10

@Deprecated public static final int LISTEN_DATA_ACTIVITY = 128; // 0x80

@Deprecated public static final int LISTEN_DATA_CONNECTION_STATE = 64; // 0x40

@Deprecated public static final int LISTEN_DISPLAY_INFO_CHANGED = 1048576; // 0x100000

@Deprecated public static final int LISTEN_EMERGENCY_NUMBER_LIST = 16777216; // 0x1000000

@Deprecated public static final int LISTEN_IMS_CALL_DISCONNECT_CAUSES = 134217728; // 0x8000000

@Deprecated public static final int LISTEN_MESSAGE_WAITING_INDICATOR = 4; // 0x4

@Deprecated public static final int LISTEN_NONE = 0; // 0x0

@Deprecated public static final int LISTEN_PRECISE_DATA_CONNECTION_STATE = 4096; // 0x1000

@Deprecated public static final int LISTEN_REGISTRATION_FAILURE = 1073741824; // 0x40000000

@Deprecated public static final int LISTEN_SERVICE_STATE = 1; // 0x1

@Deprecated public static final int LISTEN_SIGNAL_STRENGTH = 2; // 0x2

@Deprecated public static final int LISTEN_SIGNAL_STRENGTHS = 256; // 0x100

@Deprecated public static final int LISTEN_USER_MOBILE_DATA_STATE = 524288; // 0x80000
}

