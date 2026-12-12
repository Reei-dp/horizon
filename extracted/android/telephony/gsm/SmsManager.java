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


package android.telephony.gsm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public final class SmsManager {

@Deprecated
SmsManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.ArrayList<java.lang.String> divideMessage(java.lang.String text) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.telephony.gsm.SmsManager getDefault() { throw new RuntimeException("Stub!"); }

@Deprecated
public void sendDataMessage(java.lang.String destinationAddress, java.lang.String scAddress, short destinationPort, byte[] data, android.app.PendingIntent sentIntent, android.app.PendingIntent deliveryIntent) { throw new RuntimeException("Stub!"); }

@Deprecated
public void sendMultipartTextMessage(java.lang.String destinationAddress, java.lang.String scAddress, java.util.ArrayList<java.lang.String> parts, java.util.ArrayList<android.app.PendingIntent> sentIntents, java.util.ArrayList<android.app.PendingIntent> deliveryIntents) { throw new RuntimeException("Stub!"); }

@Deprecated
public void sendTextMessage(java.lang.String destinationAddress, java.lang.String scAddress, java.lang.String text, android.app.PendingIntent sentIntent, android.app.PendingIntent deliveryIntent) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int RESULT_ERROR_GENERIC_FAILURE = 1; // 0x1

@Deprecated public static final int RESULT_ERROR_NO_SERVICE = 4; // 0x4

@Deprecated public static final int RESULT_ERROR_NULL_PDU = 3; // 0x3

@Deprecated public static final int RESULT_ERROR_RADIO_OFF = 2; // 0x2

@Deprecated public static final int STATUS_ON_SIM_FREE = 0; // 0x0

@Deprecated public static final int STATUS_ON_SIM_READ = 1; // 0x1

@Deprecated public static final int STATUS_ON_SIM_SENT = 5; // 0x5

@Deprecated public static final int STATUS_ON_SIM_UNREAD = 3; // 0x3

@Deprecated public static final int STATUS_ON_SIM_UNSENT = 7; // 0x7
}

