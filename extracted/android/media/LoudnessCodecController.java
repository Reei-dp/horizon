/*
 * Copyright (C) 2023 The Android Open Source Project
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
public class LoudnessCodecController implements java.lang.AutoCloseable {

LoudnessCodecController() { throw new RuntimeException("Stub!"); }

public boolean addMediaCodec(@android.annotation.NonNull android.media.MediaCodec mediaCodec) { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.media.LoudnessCodecController create(int sessionId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.media.LoudnessCodecController create(int sessionId, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.media.LoudnessCodecController.OnLoudnessCodecUpdateListener listener) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle getLoudnessCodecParams(@android.annotation.NonNull android.media.MediaCodec mediaCodec) { throw new RuntimeException("Stub!"); }

public void removeMediaCodec(@android.annotation.NonNull android.media.MediaCodec mediaCodec) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnLoudnessCodecUpdateListener {

@android.annotation.NonNull
public default android.os.Bundle onLoudnessCodecUpdate(@android.annotation.NonNull android.media.MediaCodec mediaCodec, @android.annotation.NonNull android.os.Bundle codecValues) { throw new RuntimeException("Stub!"); }
}

}

