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
public class VoiceInteractionSession implements android.content.ComponentCallbacks2, android.view.KeyEvent.Callback {

public VoiceInteractionSession(android.content.Context context) { throw new RuntimeException("Stub!"); }

public VoiceInteractionSession(android.content.Context context, android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void closeSystemDialogs() { throw new RuntimeException("Stub!"); }

public void dump(java.lang.String prefix, java.io.FileDescriptor fd, java.io.PrintWriter writer, java.lang.String[] args) { throw new RuntimeException("Stub!"); }

public void finish() { throw new RuntimeException("Stub!"); }

public android.content.Context getContext() { throw new RuntimeException("Stub!"); }

public int getDisabledShowContext() { throw new RuntimeException("Stub!"); }

public android.view.LayoutInflater getLayoutInflater() { throw new RuntimeException("Stub!"); }

public int getUserDisabledShowContext() { throw new RuntimeException("Stub!"); }

public android.app.Dialog getWindow() { throw new RuntimeException("Stub!"); }

public void hide() { throw new RuntimeException("Stub!"); }

public void onAssistStructureFailure(java.lang.Throwable failure) { throw new RuntimeException("Stub!"); }

public void onBackPressed() { throw new RuntimeException("Stub!"); }

public void onCancelRequest(android.service.voice.VoiceInteractionSession.Request request) { throw new RuntimeException("Stub!"); }

public void onCloseSystemDialogs() { throw new RuntimeException("Stub!"); }

public void onComputeInsets(android.service.voice.VoiceInteractionSession.Insets outInsets) { throw new RuntimeException("Stub!"); }

public void onConfigurationChanged(android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

public void onCreate() { throw new RuntimeException("Stub!"); }

public android.view.View onCreateContentView() { throw new RuntimeException("Stub!"); }

public void onDestroy() { throw new RuntimeException("Stub!"); }

public void onDirectActionsInvalidated(@android.annotation.NonNull android.service.voice.VoiceInteractionSession.ActivityId activityId) { throw new RuntimeException("Stub!"); }

public boolean[] onGetSupportedCommands(java.lang.String[] commands) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onHandleAssist(@android.annotation.Nullable android.os.Bundle data, @android.annotation.Nullable android.app.assist.AssistStructure structure, @android.annotation.Nullable android.app.assist.AssistContent content) { throw new RuntimeException("Stub!"); }

public void onHandleAssist(@android.annotation.NonNull android.service.voice.VoiceInteractionSession.AssistState state) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onHandleAssistSecondary(@android.annotation.Nullable android.os.Bundle data, @android.annotation.Nullable android.app.assist.AssistStructure structure, @android.annotation.Nullable android.app.assist.AssistContent content, int index, int count) { throw new RuntimeException("Stub!"); }

public void onHandleScreenshot(@android.annotation.Nullable android.graphics.Bitmap screenshot) { throw new RuntimeException("Stub!"); }

public void onHide() { throw new RuntimeException("Stub!"); }

public boolean onKeyDown(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyLongPress(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyMultiple(int keyCode, int count, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyUp(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public void onLockscreenShown() { throw new RuntimeException("Stub!"); }

public void onLowMemory() { throw new RuntimeException("Stub!"); }

public void onPrepareShow(android.os.Bundle args, int showFlags) { throw new RuntimeException("Stub!"); }

public void onRequestAbortVoice(android.service.voice.VoiceInteractionSession.AbortVoiceRequest request) { throw new RuntimeException("Stub!"); }

public void onRequestCommand(android.service.voice.VoiceInteractionSession.CommandRequest request) { throw new RuntimeException("Stub!"); }

public void onRequestCompleteVoice(android.service.voice.VoiceInteractionSession.CompleteVoiceRequest request) { throw new RuntimeException("Stub!"); }

public void onRequestConfirmation(android.service.voice.VoiceInteractionSession.ConfirmationRequest request) { throw new RuntimeException("Stub!"); }

public void onRequestPickOption(android.service.voice.VoiceInteractionSession.PickOptionRequest request) { throw new RuntimeException("Stub!"); }

public void onShow(@android.annotation.Nullable android.os.Bundle args, int showFlags) { throw new RuntimeException("Stub!"); }

public void onTaskFinished(android.content.Intent intent, int taskId) { throw new RuntimeException("Stub!"); }

public void onTaskStarted(android.content.Intent intent, int taskId) { throw new RuntimeException("Stub!"); }

public void onTrimMemory(int level) { throw new RuntimeException("Stub!"); }

public final void performDirectAction(@android.annotation.NonNull android.app.DirectAction action, @android.annotation.Nullable android.os.Bundle extras, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.concurrent.Executor resultExecutor, @android.annotation.NonNull java.util.function.Consumer<android.os.Bundle> resultListener) { throw new RuntimeException("Stub!"); }

public final void registerVisibleActivityCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.service.voice.VoiceInteractionSession.VisibleActivityCallback callback) { throw new RuntimeException("Stub!"); }

public final void requestDirectActions(@android.annotation.NonNull android.service.voice.VoiceInteractionSession.ActivityId activityId, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.concurrent.Executor resultExecutor, @android.annotation.NonNull java.util.function.Consumer<java.util.List<android.app.DirectAction>> callback) { throw new RuntimeException("Stub!"); }

public void setContentView(android.view.View view) { throw new RuntimeException("Stub!"); }

public void setDisabledShowContext(int flags) { throw new RuntimeException("Stub!"); }

public void setKeepAwake(boolean keepAwake) { throw new RuntimeException("Stub!"); }

public void setTheme(int theme) { throw new RuntimeException("Stub!"); }

public void setUiEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

public void show(android.os.Bundle args, int flags) { throw new RuntimeException("Stub!"); }

public void startAssistantActivity(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void startAssistantActivity(@android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.Bundle bundle) { throw new RuntimeException("Stub!"); }

public void startVoiceActivity(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public final void unregisterVisibleActivityCallback(@android.annotation.NonNull android.service.voice.VoiceInteractionSession.VisibleActivityCallback callback) { throw new RuntimeException("Stub!"); }

public static final java.lang.String KEY_FOREGROUND_ACTIVITIES = "android.service.voice.FOREGROUND_ACTIVITIES";

public static final java.lang.String KEY_SHOW_SESSION_ID = "android.service.voice.SHOW_SESSION_ID";

public static final int SHOW_SOURCE_ACTIVITY = 16; // 0x10

public static final int SHOW_SOURCE_APPLICATION = 8; // 0x8

public static final int SHOW_SOURCE_ASSIST_GESTURE = 4; // 0x4

public static final int SHOW_SOURCE_AUTOMOTIVE_SYSTEM_UI = 128; // 0x80

public static final int SHOW_SOURCE_NOTIFICATION = 64; // 0x40

public static final int SHOW_SOURCE_PUSH_TO_TALK = 32; // 0x20

public static final int SHOW_WITH_ASSIST = 1; // 0x1

public static final int SHOW_WITH_SCREENSHOT = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class AbortVoiceRequest extends android.service.voice.VoiceInteractionSession.Request {

AbortVoiceRequest() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public java.lang.CharSequence getMessage() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.VoiceInteractor.Prompt getVoicePrompt() { throw new RuntimeException("Stub!"); }

public void sendAbortResult(android.os.Bundle result) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class ActivityId {

ActivityId() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class AssistState {

AssistState() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.voice.VoiceInteractionSession.ActivityId getActivityId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.assist.AssistContent getAssistContent() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.Bundle getAssistData() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.assist.AssistStructure getAssistStructure() { throw new RuntimeException("Stub!"); }

public int getCount() { throw new RuntimeException("Stub!"); }

public int getIndex() { throw new RuntimeException("Stub!"); }

public boolean isFocused() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class CommandRequest extends android.service.voice.VoiceInteractionSession.Request {

CommandRequest() { throw new RuntimeException("Stub!"); }

public java.lang.String getCommand() { throw new RuntimeException("Stub!"); }

public void sendIntermediateResult(android.os.Bundle result) { throw new RuntimeException("Stub!"); }

public void sendResult(android.os.Bundle result) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class CompleteVoiceRequest extends android.service.voice.VoiceInteractionSession.Request {

CompleteVoiceRequest() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public java.lang.CharSequence getMessage() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.VoiceInteractor.Prompt getVoicePrompt() { throw new RuntimeException("Stub!"); }

public void sendCompleteResult(android.os.Bundle result) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class ConfirmationRequest extends android.service.voice.VoiceInteractionSession.Request {

ConfirmationRequest() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public java.lang.CharSequence getPrompt() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.VoiceInteractor.Prompt getVoicePrompt() { throw new RuntimeException("Stub!"); }

public void sendConfirmationResult(boolean confirmed, android.os.Bundle result) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Insets {

public Insets() { throw new RuntimeException("Stub!"); }

public static final int TOUCHABLE_INSETS_CONTENT = 1; // 0x1

public static final int TOUCHABLE_INSETS_FRAME = 0; // 0x0

public static final int TOUCHABLE_INSETS_REGION = 3; // 0x3

public final android.graphics.Rect contentInsets;
{ contentInsets = null; }

public int touchableInsets;

public final android.graphics.Region touchableRegion;
{ touchableRegion = null; }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class PickOptionRequest extends android.service.voice.VoiceInteractionSession.Request {

PickOptionRequest() { throw new RuntimeException("Stub!"); }

public android.app.VoiceInteractor.PickOptionRequest.Option[] getOptions() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public java.lang.CharSequence getPrompt() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.VoiceInteractor.Prompt getVoicePrompt() { throw new RuntimeException("Stub!"); }

public void sendIntermediatePickOptionResult(android.app.VoiceInteractor.PickOptionRequest.Option[] selections, android.os.Bundle result) { throw new RuntimeException("Stub!"); }

public void sendPickOptionResult(android.app.VoiceInteractor.PickOptionRequest.Option[] selections, android.os.Bundle result) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Request {

Request() { throw new RuntimeException("Stub!"); }

public void cancel() { throw new RuntimeException("Stub!"); }

public java.lang.String getCallingPackage() { throw new RuntimeException("Stub!"); }

public int getCallingUid() { throw new RuntimeException("Stub!"); }

public android.os.Bundle getExtras() { throw new RuntimeException("Stub!"); }

public boolean isActive() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface VisibleActivityCallback {

public default void onInvisible(@android.annotation.NonNull android.service.voice.VoiceInteractionSession.ActivityId activityId) { throw new RuntimeException("Stub!"); }

public default void onVisible(@android.annotation.NonNull android.service.voice.VisibleActivityInfo activityInfo) { throw new RuntimeException("Stub!"); }
}

}

