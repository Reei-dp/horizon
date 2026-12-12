/*
 * Copyright (C) 2019 The Android Open Source Project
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
public final class AudioPlaybackCaptureConfiguration {

AudioPlaybackCaptureConfiguration() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getExcludeUids() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getExcludeUsages() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getMatchingUids() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getMatchingUsages() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.projection.MediaProjection getMediaProjection() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.media.projection.MediaProjection projection) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioPlaybackCaptureConfiguration.Builder addMatchingUid(int uid) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioPlaybackCaptureConfiguration.Builder addMatchingUsage(int usage) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioPlaybackCaptureConfiguration build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioPlaybackCaptureConfiguration.Builder excludeUid(int uid) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.AudioPlaybackCaptureConfiguration.Builder excludeUsage(int usage) { throw new RuntimeException("Stub!"); }
}

}

