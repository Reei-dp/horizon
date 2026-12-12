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


package android.telephony.gsm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class SmsMessage {

@Deprecated
public SmsMessage() { throw new RuntimeException("Stub!"); }

@Deprecated
public static int[] calculateLength(java.lang.CharSequence messageBody, boolean use7bitOnly) { throw new RuntimeException("Stub!"); }

@Deprecated
public static int[] calculateLength(java.lang.String messageBody, boolean use7bitOnly) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.telephony.gsm.SmsMessage createFromPdu(byte[] pdu) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getDisplayMessageBody() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getDisplayOriginatingAddress() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getEmailBody() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getEmailFrom() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getIndexOnSim() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getMessageBody() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.telephony.gsm.SmsMessage.MessageClass getMessageClass() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getOriginatingAddress() { throw new RuntimeException("Stub!"); }

@Deprecated
public byte[] getPdu() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getProtocolIdentifier() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getPseudoSubject() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getServiceCenterAddress() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getStatus() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getStatusOnSim() { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.telephony.gsm.SmsMessage.SubmitPdu getSubmitPdu(java.lang.String scAddress, java.lang.String destinationAddress, java.lang.String message, boolean statusReportRequested) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.telephony.gsm.SmsMessage.SubmitPdu getSubmitPdu(java.lang.String scAddress, java.lang.String destinationAddress, short destinationPort, byte[] data, boolean statusReportRequested) { throw new RuntimeException("Stub!"); }

@Deprecated
public static int getTPLayerLengthForPDU(java.lang.String pdu) { throw new RuntimeException("Stub!"); }

@Deprecated
public long getTimestampMillis() { throw new RuntimeException("Stub!"); }

@Deprecated
public byte[] getUserData() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isCphsMwiMessage() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isEmail() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isMWIClearMessage() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isMWISetMessage() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isMwiDontStore() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isReplace() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isReplyPathPresent() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isStatusReportMessage() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int ENCODING_16BIT = 3; // 0x3

@Deprecated public static final int ENCODING_7BIT = 1; // 0x1

@Deprecated public static final int ENCODING_8BIT = 2; // 0x2

@Deprecated public static final int ENCODING_UNKNOWN = 0; // 0x0

@Deprecated public static final int MAX_USER_DATA_BYTES = 140; // 0x8c

@Deprecated public static final int MAX_USER_DATA_SEPTETS = 160; // 0xa0

@Deprecated public static final int MAX_USER_DATA_SEPTETS_WITH_HEADER = 153; // 0x99
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public enum MessageClass {
@Deprecated
CLASS_0,
@Deprecated
CLASS_1,
@Deprecated
CLASS_2,
@Deprecated
CLASS_3,
@Deprecated
UNKNOWN;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class SubmitPdu {

@Deprecated
public SubmitPdu() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated public byte[] encodedMessage;

@Deprecated public byte[] encodedScAddress;
}

}

