/*
 * Copyright (C) 2015 The Android Open Source Project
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
public final class MediaSync {

public MediaSync() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public native android.view.Surface createInputSurface();

protected void finalize() { throw new RuntimeException("Stub!"); }

public void flush() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public native android.media.PlaybackParams getPlaybackParams();

@android.annotation.NonNull
public native android.media.SyncParams getSyncParams();

@android.annotation.Nullable
public android.media.MediaTimestamp getTimestamp() { throw new RuntimeException("Stub!"); }

public void queueAudio(@android.annotation.NonNull java.nio.ByteBuffer audioData, int bufferId, long presentationTimeUs) { throw new RuntimeException("Stub!"); }

public void release() { throw new RuntimeException("Stub!"); }

public void setAudioTrack(@android.annotation.Nullable android.media.AudioTrack audioTrack) { throw new RuntimeException("Stub!"); }

public void setCallback(@android.annotation.Nullable android.media.MediaSync.Callback cb, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void setOnErrorListener(@android.annotation.Nullable android.media.MediaSync.OnErrorListener listener, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void setPlaybackParams(@android.annotation.NonNull android.media.PlaybackParams params) { throw new RuntimeException("Stub!"); }

public void setSurface(@android.annotation.Nullable android.view.Surface surface) { throw new RuntimeException("Stub!"); }

public void setSyncParams(@android.annotation.NonNull android.media.SyncParams params) { throw new RuntimeException("Stub!"); }

public static final int MEDIASYNC_ERROR_AUDIOTRACK_FAIL = 1; // 0x1

public static final int MEDIASYNC_ERROR_SURFACE_FAIL = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class Callback {

public Callback() { throw new RuntimeException("Stub!"); }

public abstract void onAudioBufferConsumed(@android.annotation.NonNull android.media.MediaSync sync, @android.annotation.NonNull java.nio.ByteBuffer audioBuffer, int bufferId);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnErrorListener {

public void onError(@android.annotation.NonNull android.media.MediaSync sync, int what, int extra);
}

}

