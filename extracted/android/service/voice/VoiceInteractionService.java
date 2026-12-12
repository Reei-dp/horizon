/**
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


package android.service.voice;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class VoiceInteractionService extends android.app.Service {

public VoiceInteractionService() { throw new RuntimeException("Stub!"); }

protected void dump(java.io.FileDescriptor fd, java.io.PrintWriter pw, java.lang.String[] args) { throw new RuntimeException("Stub!"); }

public int getDisabledShowContext() { throw new RuntimeException("Stub!"); }

public static boolean isActiveService(android.content.Context context, android.content.ComponentName service) { throw new RuntimeException("Stub!"); }

public android.os.IBinder onBind(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> onGetSupportedVoiceActions(@android.annotation.NonNull java.util.Set<java.lang.String> voiceActions) { throw new RuntimeException("Stub!"); }

public void onLaunchVoiceAssistFromKeyguard() { throw new RuntimeException("Stub!"); }

public void onPrepareToShowSession(@android.annotation.NonNull android.os.Bundle args, int flags) { throw new RuntimeException("Stub!"); }

public void onReady() { throw new RuntimeException("Stub!"); }

public void onShowSessionFailed(@android.annotation.NonNull android.os.Bundle args) { throw new RuntimeException("Stub!"); }

public void onShutdown() { throw new RuntimeException("Stub!"); }

public void setDisabledShowContext(int flags) { throw new RuntimeException("Stub!"); }

public final void setUiHints(@android.annotation.NonNull android.os.Bundle hints) { throw new RuntimeException("Stub!"); }

public void showSession(android.os.Bundle args, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.SERVICE_ACTION) public static final java.lang.String SERVICE_INTERFACE = "android.service.voice.VoiceInteractionService";

public static final java.lang.String SERVICE_META_DATA = "android.voice_interaction";
}

