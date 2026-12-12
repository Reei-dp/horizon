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
public final class SipSession {

@Deprecated
SipSession() { throw new RuntimeException("Stub!"); }

@Deprecated
public void answerCall(java.lang.String sessionDescription, int timeout) { throw new RuntimeException("Stub!"); }

@Deprecated
public void changeCall(java.lang.String sessionDescription, int timeout) { throw new RuntimeException("Stub!"); }

@Deprecated
public void endCall() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getCallId() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getLocalIp() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile getLocalProfile() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile getPeerProfile() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getState() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isInCall() { throw new RuntimeException("Stub!"); }

@Deprecated
public void makeCall(android.net.sip.SipProfile callee, java.lang.String sessionDescription, int timeout) { throw new RuntimeException("Stub!"); }

@Deprecated
public void register(int duration) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setListener(android.net.sip.SipSession.Listener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void unregister() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Listener {

@Deprecated
public Listener() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallBusy(android.net.sip.SipSession session) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallChangeFailed(android.net.sip.SipSession session, int errorCode, java.lang.String errorMessage) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallEnded(android.net.sip.SipSession session) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallEstablished(android.net.sip.SipSession session, java.lang.String sessionDescription) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCalling(android.net.sip.SipSession session) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onError(android.net.sip.SipSession session, int errorCode, java.lang.String errorMessage) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRegistering(android.net.sip.SipSession session) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRegistrationDone(android.net.sip.SipSession session, int duration) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRegistrationFailed(android.net.sip.SipSession session, int errorCode, java.lang.String errorMessage) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRegistrationTimeout(android.net.sip.SipSession session) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRinging(android.net.sip.SipSession session, android.net.sip.SipProfile caller, java.lang.String sessionDescription) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRingingBack(android.net.sip.SipSession session) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class State {

@Deprecated
State() { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String toString(int state) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int DEREGISTERING = 2; // 0x2

@Deprecated public static final int INCOMING_CALL = 3; // 0x3

@Deprecated public static final int INCOMING_CALL_ANSWERING = 4; // 0x4

@Deprecated public static final int IN_CALL = 8; // 0x8

@Deprecated public static final int NOT_DEFINED = 101; // 0x65

@Deprecated public static final int OUTGOING_CALL = 5; // 0x5

@Deprecated public static final int OUTGOING_CALL_CANCELING = 7; // 0x7

@Deprecated public static final int OUTGOING_CALL_RING_BACK = 6; // 0x6

@Deprecated public static final int PINGING = 9; // 0x9

@Deprecated public static final int READY_TO_CALL = 0; // 0x0

@Deprecated public static final int REGISTERING = 1; // 0x1
}

}

