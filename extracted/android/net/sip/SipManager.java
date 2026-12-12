/*
 * Copyright (C) 2010 The Android Open Source Project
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


package android.net.sip;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class SipManager {

@Deprecated
SipManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public void close(java.lang.String localProfileUri) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipSession createSipSession(android.net.sip.SipProfile localProfile, android.net.sip.SipSession.Listener listener) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String getCallId(android.content.Intent incomingCallIntent) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String getOfferSessionDescription(android.content.Intent incomingCallIntent) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipSession getSessionFor(android.content.Intent incomingCallIntent) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public static boolean isApiSupported(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public static boolean isIncomingCallIntent(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isOpened(java.lang.String localProfileUri) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isRegistered(java.lang.String localProfileUri) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public static boolean isSipWifiOnly(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public static boolean isVoipSupported(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipAudioCall makeAudioCall(android.net.sip.SipProfile localProfile, android.net.sip.SipProfile peerProfile, android.net.sip.SipAudioCall.Listener listener, int timeout) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipAudioCall makeAudioCall(java.lang.String localProfileUri, java.lang.String peerProfileUri, android.net.sip.SipAudioCall.Listener listener, int timeout) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.net.sip.SipManager newInstance(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public void open(android.net.sip.SipProfile localProfile) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public void open(android.net.sip.SipProfile localProfile, android.app.PendingIntent incomingCallPendingIntent, android.net.sip.SipRegistrationListener listener) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public void register(android.net.sip.SipProfile localProfile, int expiryTime, android.net.sip.SipRegistrationListener listener) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public void setRegistrationListener(java.lang.String localProfileUri, android.net.sip.SipRegistrationListener listener) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipAudioCall takeAudioCall(android.content.Intent incomingCallIntent, android.net.sip.SipAudioCall.Listener listener) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public void unregister(android.net.sip.SipProfile localProfile, android.net.sip.SipRegistrationListener listener) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String EXTRA_CALL_ID = "android:sipCallID";

@Deprecated public static final java.lang.String EXTRA_OFFER_SD = "android:sipOfferSD";

@Deprecated public static final int INCOMING_CALL_RESULT_CODE = 101; // 0x65
}

