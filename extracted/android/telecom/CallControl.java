/*
 * Copyright (C) 2022 The Android Open Source Project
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


package android.telecom;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class CallControl {

CallControl() { throw new RuntimeException("Stub!"); }

public void answer(int videoState, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.telecom.CallException> callback) { throw new RuntimeException("Stub!"); }

public void disconnect(@android.annotation.NonNull android.telecom.DisconnectCause disconnectCause, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.telecom.CallException> callback) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.ParcelUuid getCallId() { throw new RuntimeException("Stub!"); }

public void requestCallEndpointChange(@android.annotation.NonNull android.telecom.CallEndpoint callEndpoint, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.telecom.CallException> callback) { throw new RuntimeException("Stub!"); }

public void requestMuteState(boolean isMuted, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.telecom.CallException> callback) { throw new RuntimeException("Stub!"); }

public void requestVideoState(int videoState, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.telecom.CallException> callback) { throw new RuntimeException("Stub!"); }

public void sendEvent(@android.annotation.NonNull java.lang.String event, @android.annotation.NonNull android.os.Bundle extras) { throw new RuntimeException("Stub!"); }

public void setActive(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.telecom.CallException> callback) { throw new RuntimeException("Stub!"); }

public void setInactive(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.telecom.CallException> callback) { throw new RuntimeException("Stub!"); }

public void startCallStreaming(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.telecom.CallException> callback) { throw new RuntimeException("Stub!"); }
}

