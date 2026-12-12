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
public final class PlaybackSession implements java.lang.AutoCloseable {

PlaybackSession() { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.metrics.LogSessionId getSessionId() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public void reportNetworkEvent(@android.annotation.NonNull android.media.metrics.NetworkEvent event) { throw new RuntimeException("Stub!"); }

public void reportPlaybackErrorEvent(@android.annotation.NonNull android.media.metrics.PlaybackErrorEvent event) { throw new RuntimeException("Stub!"); }

public void reportPlaybackMetrics(@android.annotation.NonNull android.media.metrics.PlaybackMetrics metrics) { throw new RuntimeException("Stub!"); }

public void reportPlaybackStateEvent(@android.annotation.NonNull android.media.metrics.PlaybackStateEvent event) { throw new RuntimeException("Stub!"); }

public void reportTrackChangeEvent(@android.annotation.NonNull android.media.metrics.TrackChangeEvent event) { throw new RuntimeException("Stub!"); }
}

