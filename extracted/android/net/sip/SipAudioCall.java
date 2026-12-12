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
public class SipAudioCall {

@Deprecated
public SipAudioCall(android.content.Context context, android.net.sip.SipProfile localProfile) { throw new RuntimeException("Stub!"); }

@Deprecated
public void answerCall(int timeout) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public void attachCall(android.net.sip.SipSession session, java.lang.String sessionDescription) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public void close() { throw new RuntimeException("Stub!"); }

@Deprecated
public void continueCall(int timeout) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public void endCall() throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile getLocalProfile() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile getPeerProfile() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getState() { throw new RuntimeException("Stub!"); }

@Deprecated
public void holdCall(int timeout) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isInCall() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isMuted() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isOnHold() { throw new RuntimeException("Stub!"); }

@Deprecated
public void makeCall(android.net.sip.SipProfile peerProfile, android.net.sip.SipSession sipSession, int timeout) throws android.net.sip.SipException { throw new RuntimeException("Stub!"); }

@Deprecated
public void sendDtmf(int code) { throw new RuntimeException("Stub!"); }

@Deprecated
public void sendDtmf(int code, android.os.Message result) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setListener(android.net.sip.SipAudioCall.Listener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setListener(android.net.sip.SipAudioCall.Listener listener, boolean callbackImmediately) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSpeakerMode(boolean speakerMode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startAudio() { throw new RuntimeException("Stub!"); }

@Deprecated
public void toggleMute() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Listener {

@Deprecated
public Listener() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallBusy(android.net.sip.SipAudioCall call) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallEnded(android.net.sip.SipAudioCall call) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallEstablished(android.net.sip.SipAudioCall call) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCallHeld(android.net.sip.SipAudioCall call) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCalling(android.net.sip.SipAudioCall call) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onChanged(android.net.sip.SipAudioCall call) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onError(android.net.sip.SipAudioCall call, int errorCode, java.lang.String errorMessage) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onReadyToCall(android.net.sip.SipAudioCall call) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRinging(android.net.sip.SipAudioCall call, android.net.sip.SipProfile caller) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRingingBack(android.net.sip.SipAudioCall call) { throw new RuntimeException("Stub!"); }
}

}

