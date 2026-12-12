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


package android.media;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class AudioTrack implements android.media.AudioRouting, android.media.VolumeAutomation {

public AudioTrack(android.media.AudioAttributes attributes, android.media.AudioFormat format, int bufferSizeInBytes, int mode, int sessionId) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public AudioTrack(int streamType, int sampleRateInHz, int channelConfig, int audioFormat, int bufferSizeInBytes, int mode) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public AudioTrack(int streamType, int sampleRateInHz, int channelConfig, int audioFormat, int bufferSizeInBytes, int mode, int sessionId) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

public void addOnCodecFormatChangedListener(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.media.AudioTrack.OnCodecFormatChangedListener listener) { throw new RuntimeException("Stub!"); }

public void addOnRoutingChangedListener(android.media.AudioRouting.OnRoutingChangedListener listener, android.os.Handler handler) { throw new RuntimeException("Stub!"); }

@Deprecated
public void addOnRoutingChangedListener(android.media.AudioTrack.OnRoutingChangedListener listener, android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public int attachAuxEffect(int effectId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.VolumeShaper createVolumeShaper(@android.annotation.NonNull android.media.VolumeShaper.Configuration configuration) { throw new RuntimeException("Stub!"); }

protected void finalize() { throw new RuntimeException("Stub!"); }

public void flush() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioAttributes getAudioAttributes() { throw new RuntimeException("Stub!"); }

public float getAudioDescriptionMixLeveldB() { throw new RuntimeException("Stub!"); }

public int getAudioFormat() { throw new RuntimeException("Stub!"); }

public int getAudioSessionId() { throw new RuntimeException("Stub!"); }

public int getBufferCapacityInFrames() { throw new RuntimeException("Stub!"); }

public int getBufferSizeInFrames() { throw new RuntimeException("Stub!"); }

public int getChannelConfiguration() { throw new RuntimeException("Stub!"); }

public int getChannelCount() { throw new RuntimeException("Stub!"); }

public int getDualMonoMode() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioFormat getFormat() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.metrics.LogSessionId getLogSessionId() { throw new RuntimeException("Stub!"); }

public static float getMaxVolume() { throw new RuntimeException("Stub!"); }

public android.os.PersistableBundle getMetrics() { throw new RuntimeException("Stub!"); }

public static int getMinBufferSize(int sampleRateInHz, int channelConfig, int audioFormat) { throw new RuntimeException("Stub!"); }

public static float getMinVolume() { throw new RuntimeException("Stub!"); }

@Deprecated
protected int getNativeFrameCount() { throw new RuntimeException("Stub!"); }

public static int getNativeOutputSampleRate(int streamType) { throw new RuntimeException("Stub!"); }

public int getNotificationMarkerPosition() { throw new RuntimeException("Stub!"); }

public int getOffloadDelay() { throw new RuntimeException("Stub!"); }

public int getOffloadPadding() { throw new RuntimeException("Stub!"); }

public int getPerformanceMode() { throw new RuntimeException("Stub!"); }

public int getPlayState() { throw new RuntimeException("Stub!"); }

public int getPlaybackHeadPosition() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.PlaybackParams getPlaybackParams() { throw new RuntimeException("Stub!"); }

public int getPlaybackRate() { throw new RuntimeException("Stub!"); }

public int getPositionNotificationPeriod() { throw new RuntimeException("Stub!"); }

public android.media.AudioDeviceInfo getPreferredDevice() { throw new RuntimeException("Stub!"); }

public android.media.AudioDeviceInfo getRoutedDevice() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.media.AudioDeviceInfo> getRoutedDevices() { throw new RuntimeException("Stub!"); }

public int getSampleRate() { throw new RuntimeException("Stub!"); }

public int getStartThresholdInFrames() { throw new RuntimeException("Stub!"); }

public int getState() { throw new RuntimeException("Stub!"); }

public int getStreamType() { throw new RuntimeException("Stub!"); }

public boolean getTimestamp(android.media.AudioTimestamp timestamp) { throw new RuntimeException("Stub!"); }

public int getUnderrunCount() { throw new RuntimeException("Stub!"); }

@Deprecated
public static boolean isDirectPlaybackSupported(@android.annotation.NonNull android.media.AudioFormat format, @android.annotation.NonNull android.media.AudioAttributes attributes) { throw new RuntimeException("Stub!"); }

public boolean isOffloadedPlayback() { throw new RuntimeException("Stub!"); }

public void pause() throws java.lang.IllegalStateException { throw new RuntimeException("Stub!"); }

public void play() throws java.lang.IllegalStateException { throw new RuntimeException("Stub!"); }

public void registerStreamEventCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.media.AudioTrack.StreamEventCallback eventCallback) { throw new RuntimeException("Stub!"); }

public void release() { throw new RuntimeException("Stub!"); }

public int reloadStaticData() { throw new RuntimeException("Stub!"); }

public void removeOnCodecFormatChangedListener(@android.annotation.NonNull android.media.AudioTrack.OnCodecFormatChangedListener listener) { throw new RuntimeException("Stub!"); }

public void removeOnRoutingChangedListener(android.media.AudioRouting.OnRoutingChangedListener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void removeOnRoutingChangedListener(android.media.AudioTrack.OnRoutingChangedListener listener) { throw new RuntimeException("Stub!"); }

public boolean setAudioDescriptionMixLeveldB(float level) { throw new RuntimeException("Stub!"); }

public int setAuxEffectSendLevel(float level) { throw new RuntimeException("Stub!"); }

public int setBufferSizeInFrames(int bufferSizeInFrames) { throw new RuntimeException("Stub!"); }

public boolean setDualMonoMode(int dualMonoMode) { throw new RuntimeException("Stub!"); }

public void setLogSessionId(@android.annotation.NonNull android.media.metrics.LogSessionId logSessionId) { throw new RuntimeException("Stub!"); }

public int setLoopPoints(int startInFrames, int endInFrames, int loopCount) { throw new RuntimeException("Stub!"); }

public int setNotificationMarkerPosition(int markerInFrames) { throw new RuntimeException("Stub!"); }

public void setOffloadDelayPadding(int delayInFrames, int paddingInFrames) { throw new RuntimeException("Stub!"); }

public void setOffloadEndOfStream() { throw new RuntimeException("Stub!"); }

public int setPlaybackHeadPosition(int positionInFrames) { throw new RuntimeException("Stub!"); }

public void setPlaybackParams(@android.annotation.NonNull android.media.PlaybackParams params) { throw new RuntimeException("Stub!"); }

public void setPlaybackPositionUpdateListener(android.media.AudioTrack.OnPlaybackPositionUpdateListener listener) { throw new RuntimeException("Stub!"); }

public void setPlaybackPositionUpdateListener(android.media.AudioTrack.OnPlaybackPositionUpdateListener listener, android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public int setPlaybackRate(int sampleRateInHz) { throw new RuntimeException("Stub!"); }

public int setPositionNotificationPeriod(int periodInFrames) { throw new RuntimeException("Stub!"); }

public boolean setPreferredDevice(android.media.AudioDeviceInfo deviceInfo) { throw new RuntimeException("Stub!"); }

public int setPresentation(@android.annotation.NonNull android.media.AudioPresentation presentation) { throw new RuntimeException("Stub!"); }

public int setStartThresholdInFrames(int startThresholdInFrames) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void setState(int state) { throw new RuntimeException("Stub!"); }

@Deprecated
public int setStereoVolume(float leftGain, float rightGain) { throw new RuntimeException("Stub!"); }

public int setVolume(float gain) { throw new RuntimeException("Stub!"); }

public void stop() throws java.lang.IllegalStateException { throw new RuntimeException("Stub!"); }

public void unregisterStreamEventCallback(@android.annotation.NonNull android.media.AudioTrack.StreamEventCallback eventCallback) { throw new RuntimeException("Stub!"); }

public int write(@android.annotation.NonNull byte[] audioData, int offsetInBytes, int sizeInBytes) { throw new RuntimeException("Stub!"); }

public int write(@android.annotation.NonNull byte[] audioData, int offsetInBytes, int sizeInBytes, int writeMode) { throw new RuntimeException("Stub!"); }

public int write(@android.annotation.NonNull float[] audioData, int offsetInFloats, int sizeInFloats, int writeMode) { throw new RuntimeException("Stub!"); }

public int write(@android.annotation.NonNull java.nio.ByteBuffer audioData, int sizeInBytes, int writeMode) { throw new RuntimeException("Stub!"); }

public int write(@android.annotation.NonNull java.nio.ByteBuffer audioData, int sizeInBytes, int writeMode, long timestamp) { throw new RuntimeException("Stub!"); }

public int write(@android.annotation.NonNull short[] audioData, int offsetInShorts, int sizeInShorts) { throw new RuntimeException("Stub!"); }

public int write(@android.annotation.NonNull short[] audioData, int offsetInShorts, int sizeInShorts, int writeMode) { throw new RuntimeException("Stub!"); }

public static final int DUAL_MONO_MODE_LL = 2; // 0x2

public static final int DUAL_MONO_MODE_LR = 1; // 0x1

public static final int DUAL_MONO_MODE_OFF = 0; // 0x0

public static final int DUAL_MONO_MODE_RR = 3; // 0x3

public static final int ENCAPSULATION_METADATA_TYPE_DVB_AD_DESCRIPTOR = 2; // 0x2

public static final int ENCAPSULATION_METADATA_TYPE_FRAMEWORK_TUNER = 1; // 0x1

public static final int ENCAPSULATION_METADATA_TYPE_SUPPLEMENTARY_AUDIO_PLACEMENT = 3; // 0x3

public static final int ENCAPSULATION_MODE_ELEMENTARY_STREAM = 1; // 0x1

public static final int ENCAPSULATION_MODE_NONE = 0; // 0x0

public static final int ERROR = -1; // 0xffffffff

public static final int ERROR_BAD_VALUE = -2; // 0xfffffffe

public static final int ERROR_DEAD_OBJECT = -6; // 0xfffffffa

public static final int ERROR_INVALID_OPERATION = -3; // 0xfffffffd

public static final int MODE_STATIC = 0; // 0x0

public static final int MODE_STREAM = 1; // 0x1

public static final int PERFORMANCE_MODE_LOW_LATENCY = 1; // 0x1

public static final int PERFORMANCE_MODE_NONE = 0; // 0x0

public static final int PERFORMANCE_MODE_POWER_SAVING = 2; // 0x2

public static final int PLAYSTATE_PAUSED = 2; // 0x2

public static final int PLAYSTATE_PLAYING = 3; // 0x3

public static final int PLAYSTATE_STOPPED = 1; // 0x1

public static final int STATE_INITIALIZED = 1; // 0x1

public static final int STATE_NO_STATIC_DATA = 2; // 0x2

public static final int STATE_UNINITIALIZED = 0; // 0x0

public static final int SUCCESS = 0; // 0x0

public static final int SUPPLEMENTARY_AUDIO_PLACEMENT_LEFT = 1; // 0x1

public static final int SUPPLEMENTARY_AUDIO_PLACEMENT_NORMAL = 0; // 0x0

public static final int SUPPLEMENTARY_AUDIO_PLACEMENT_RIGHT = 2; // 0x2

public static final int WRITE_BLOCKING = 0; // 0x0

public static final int WRITE_NON_BLOCKING = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack build() throws java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setAudioAttributes(@android.annotation.NonNull android.media.AudioAttributes attributes) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setAudioFormat(@android.annotation.NonNull android.media.AudioFormat format) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setBufferSizeInBytes(int bufferSizeInBytes) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setContext(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setEncapsulationMode(int encapsulationMode) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setOffloadedPlayback(boolean offload) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setPerformanceMode(int performanceMode) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setSessionId(int sessionId) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioTrack.Builder setTransferMode(int mode) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class MetricsConstants {

MetricsConstants() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String CHANNELMASK = "android.media.audiorecord.channelmask";

public static final java.lang.String CONTENTTYPE = "android.media.audiotrack.type";

@Deprecated public static final java.lang.String SAMPLERATE = "android.media.audiorecord.samplerate";

public static final java.lang.String STREAMTYPE = "android.media.audiotrack.streamtype";

public static final java.lang.String USAGE = "android.media.audiotrack.usage";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnCodecFormatChangedListener {

public void onCodecFormatChanged(@android.annotation.NonNull android.media.AudioTrack audioTrack, @android.annotation.Nullable android.media.AudioMetadataReadMap info);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnPlaybackPositionUpdateListener {

public void onMarkerReached(android.media.AudioTrack track);

public void onPeriodicNotification(android.media.AudioTrack track);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnRoutingChangedListener extends android.media.AudioRouting.OnRoutingChangedListener {

@Deprecated
public default void onRoutingChanged(android.media.AudioRouting router) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRoutingChanged(android.media.AudioTrack audioTrack);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class StreamEventCallback {

public StreamEventCallback() { throw new RuntimeException("Stub!"); }

public void onDataRequest(@android.annotation.NonNull android.media.AudioTrack track, int sizeInFrames) { throw new RuntimeException("Stub!"); }

public void onPresentationEnded(@android.annotation.NonNull android.media.AudioTrack track) { throw new RuntimeException("Stub!"); }

public void onTearDown(@android.annotation.NonNull android.media.AudioTrack track) { throw new RuntimeException("Stub!"); }
}

}

