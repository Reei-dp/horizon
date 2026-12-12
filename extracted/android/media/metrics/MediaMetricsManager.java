/*
 * Copyright (C) 2020 The Android Open Source Project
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


package android.media.metrics;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class MediaMetricsManager {

MediaMetricsManager() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.metrics.BundleSession createBundleSession() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.metrics.EditingSession createEditingSession() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.metrics.PlaybackSession createPlaybackSession() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.metrics.RecordingSession createRecordingSession() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.metrics.TranscodingSession createTranscodingSession() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public void releaseSessionId(@android.annotation.NonNull java.lang.String sessionId) { throw new RuntimeException("Stub!"); }

public static final long INVALID_TIMESTAMP = -1L; // 0xffffffffffffffffL
}

