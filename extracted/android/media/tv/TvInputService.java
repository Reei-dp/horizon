/*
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


package android.media.tv;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class TvInputService extends android.app.Service {

public TvInputService() { throw new RuntimeException("Stub!"); }

public final android.os.IBinder onBind(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.media.tv.TvInputService.RecordingSession onCreateRecordingSession(@android.annotation.NonNull java.lang.String inputId) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.media.tv.TvInputService.RecordingSession onCreateRecordingSession(@android.annotation.NonNull java.lang.String inputId, @android.annotation.NonNull java.lang.String sessionId) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public abstract android.media.tv.TvInputService.Session onCreateSession(@android.annotation.NonNull java.lang.String inputId);

@android.annotation.Nullable
public android.media.tv.TvInputService.Session onCreateSession(@android.annotation.NonNull java.lang.String inputId, @android.annotation.NonNull java.lang.String sessionId) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.media.tv.TvInputService.Session onCreateSession(@android.annotation.NonNull java.lang.String inputId, @android.annotation.NonNull java.lang.String sessionId, @android.annotation.NonNull android.content.AttributionSource tvAppAttributionSource) { throw new RuntimeException("Stub!"); }

public static final int PRIORITY_HINT_USE_CASE_TYPE_BACKGROUND = 100; // 0x64

public static final int PRIORITY_HINT_USE_CASE_TYPE_LIVE = 400; // 0x190

public static final int PRIORITY_HINT_USE_CASE_TYPE_PLAYBACK = 300; // 0x12c

public static final int PRIORITY_HINT_USE_CASE_TYPE_RECORD = 500; // 0x1f4

public static final int PRIORITY_HINT_USE_CASE_TYPE_SCAN = 200; // 0xc8

public static final java.lang.String SERVICE_INTERFACE = "android.media.tv.TvInputService";

public static final java.lang.String SERVICE_META_DATA = "android.media.tv.input";
@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class HardwareSession extends android.media.tv.TvInputService.Session {

public HardwareSession(android.content.Context context) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public abstract java.lang.String getHardwareInputId();

public void onHardwareVideoAvailable() { throw new RuntimeException("Stub!"); }

public void onHardwareVideoUnavailable(int reason) { throw new RuntimeException("Stub!"); }

public final boolean onSetSurface(android.view.Surface surface) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class RecordingSession {

public RecordingSession(android.content.Context context) { throw new RuntimeException("Stub!"); }

public void notifyError(int error) { throw new RuntimeException("Stub!"); }

public void notifyRecordingStopped(android.net.Uri recordedProgramUri) { throw new RuntimeException("Stub!"); }

public void notifyTuned(android.net.Uri channelUri) { throw new RuntimeException("Stub!"); }

public void onAppPrivateCommand(@android.annotation.NonNull java.lang.String action, android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public void onPauseRecording(@android.annotation.NonNull android.os.Bundle params) { throw new RuntimeException("Stub!"); }

public abstract void onRelease();

public void onResumeRecording(@android.annotation.NonNull android.os.Bundle params) { throw new RuntimeException("Stub!"); }

public abstract void onStartRecording(@android.annotation.Nullable android.net.Uri programUri);

public void onStartRecording(@android.annotation.Nullable android.net.Uri programUri, @android.annotation.NonNull android.os.Bundle params) { throw new RuntimeException("Stub!"); }

public abstract void onStopRecording();

public abstract void onTune(android.net.Uri channelUri);

public void onTune(android.net.Uri channelUri, android.os.Bundle params) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class Session implements android.view.KeyEvent.Callback {

public Session(android.content.Context context) { throw new RuntimeException("Stub!"); }

public void layoutSurface(int left, int top, int right, int bottom) { throw new RuntimeException("Stub!"); }

public void notifyAdBufferConsumed(@android.annotation.NonNull android.media.tv.AdBuffer buffer) { throw new RuntimeException("Stub!"); }

public void notifyAdResponse(@android.annotation.NonNull android.media.tv.AdResponse response) { throw new RuntimeException("Stub!"); }

public void notifyAitInfoUpdated(@android.annotation.NonNull android.media.tv.AitInfo aitInfo) { throw new RuntimeException("Stub!"); }

public void notifyAudioPresentationChanged(@android.annotation.NonNull java.util.List<android.media.AudioPresentation> audioPresentations) { throw new RuntimeException("Stub!"); }

public void notifyAudioPresentationSelected(int presentationId, int programId) { throw new RuntimeException("Stub!"); }

public void notifyAvailableSpeeds(@android.annotation.NonNull float[] speeds) { throw new RuntimeException("Stub!"); }

public void notifyBroadcastInfoResponse(@android.annotation.NonNull android.media.tv.BroadcastInfoResponse response) { throw new RuntimeException("Stub!"); }

public void notifyChannelRetuned(android.net.Uri channelUri) { throw new RuntimeException("Stub!"); }

public void notifyContentAllowed() { throw new RuntimeException("Stub!"); }

public void notifyContentBlocked(@android.annotation.NonNull android.media.tv.TvContentRating rating) { throw new RuntimeException("Stub!"); }

public void notifyCueingMessageAvailability(boolean available) { throw new RuntimeException("Stub!"); }

public void notifySignalStrength(int strength) { throw new RuntimeException("Stub!"); }

public void notifyTimeShiftMode(int mode) { throw new RuntimeException("Stub!"); }

public void notifyTimeShiftStatusChanged(int status) { throw new RuntimeException("Stub!"); }

public void notifyTrackSelected(int type, java.lang.String trackId) { throw new RuntimeException("Stub!"); }

public void notifyTracksChanged(java.util.List<android.media.tv.TvTrackInfo> tracks) { throw new RuntimeException("Stub!"); }

public void notifyTuned(@android.annotation.NonNull android.net.Uri channelUri) { throw new RuntimeException("Stub!"); }

public void notifyTvMessage(int type, @android.annotation.NonNull android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public void notifyVideoAvailable() { throw new RuntimeException("Stub!"); }

public void notifyVideoFreezeUpdated(boolean isFrozen) { throw new RuntimeException("Stub!"); }

public void notifyVideoUnavailable(int reason) { throw new RuntimeException("Stub!"); }

public void onAdBufferReady(@android.annotation.NonNull android.media.tv.AdBuffer buffer) { throw new RuntimeException("Stub!"); }

public void onAppPrivateCommand(@android.annotation.NonNull java.lang.String action, android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public android.view.View onCreateOverlayView() { throw new RuntimeException("Stub!"); }

public boolean onGenericMotionEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyDown(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyLongPress(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyMultiple(int keyCode, int count, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyUp(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public void onOverlayViewSizeChanged(int width, int height) { throw new RuntimeException("Stub!"); }

public abstract void onRelease();

public void onRemoveBroadcastInfo(int requestId) { throw new RuntimeException("Stub!"); }

public void onRequestAd(@android.annotation.NonNull android.media.tv.AdRequest request) { throw new RuntimeException("Stub!"); }

public void onRequestBroadcastInfo(@android.annotation.NonNull android.media.tv.BroadcastInfoRequest request) { throw new RuntimeException("Stub!"); }

public void onResumePlayback() { throw new RuntimeException("Stub!"); }

public boolean onSelectAudioPresentation(int presentationId, int programId) { throw new RuntimeException("Stub!"); }

public boolean onSelectTrack(int type, @android.annotation.Nullable java.lang.String trackId) { throw new RuntimeException("Stub!"); }

public abstract void onSetCaptionEnabled(boolean enabled);

public void onSetInteractiveAppNotificationEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

public abstract void onSetStreamVolume(float volume);

public abstract boolean onSetSurface(@android.annotation.Nullable android.view.Surface surface);

public void onSetTvMessageEnabled(int type, boolean enabled) { throw new RuntimeException("Stub!"); }

public void onStopPlayback(int mode) { throw new RuntimeException("Stub!"); }

public void onSurfaceChanged(int format, int width, int height) { throw new RuntimeException("Stub!"); }

public long onTimeShiftGetCurrentPosition() { throw new RuntimeException("Stub!"); }

public long onTimeShiftGetStartPosition() { throw new RuntimeException("Stub!"); }

public void onTimeShiftPause() { throw new RuntimeException("Stub!"); }

public void onTimeShiftPlay(android.net.Uri recordedProgramUri) { throw new RuntimeException("Stub!"); }

public void onTimeShiftResume() { throw new RuntimeException("Stub!"); }

public void onTimeShiftSeekTo(long timeMs) { throw new RuntimeException("Stub!"); }

public void onTimeShiftSetMode(int mode) { throw new RuntimeException("Stub!"); }

public void onTimeShiftSetPlaybackParams(android.media.PlaybackParams params) { throw new RuntimeException("Stub!"); }

public boolean onTouchEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public boolean onTrackballEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public abstract boolean onTune(android.net.Uri channelUri);

public boolean onTune(android.net.Uri channelUri, android.os.Bundle params) { throw new RuntimeException("Stub!"); }

public void onTvAdSessionData(@android.annotation.NonNull java.lang.String type, @android.annotation.NonNull android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public void onTvMessage(int type, @android.annotation.NonNull android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public void onUnblockContent(android.media.tv.TvContentRating unblockedRating) { throw new RuntimeException("Stub!"); }

public void sendTvInputSessionData(@android.annotation.NonNull java.lang.String type, @android.annotation.NonNull android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public void setOverlayViewEnabled(boolean enable) { throw new RuntimeException("Stub!"); }
}

}

