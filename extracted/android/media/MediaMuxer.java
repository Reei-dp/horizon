/*
 * Copyright (C) 2013 The Android Open Source Project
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
public final class MediaMuxer {

public MediaMuxer(@android.annotation.NonNull java.io.FileDescriptor fd, int format) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public MediaMuxer(@android.annotation.NonNull java.lang.String path, int format) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public int addTrack(@android.annotation.NonNull android.media.MediaFormat format) { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

public void release() { throw new RuntimeException("Stub!"); }

public void setLocation(float latitude, float longitude) { throw new RuntimeException("Stub!"); }

public void setOrientationHint(int degrees) { throw new RuntimeException("Stub!"); }

public void start() { throw new RuntimeException("Stub!"); }

public void stop() { throw new RuntimeException("Stub!"); }

public void writeSampleData(int trackIndex, @android.annotation.NonNull java.nio.ByteBuffer byteBuf, @android.annotation.NonNull android.media.MediaCodec.BufferInfo bufferInfo) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class OutputFormat {

OutputFormat() { throw new RuntimeException("Stub!"); }

public static final int MUXER_OUTPUT_3GPP = 2; // 0x2

public static final int MUXER_OUTPUT_HEIF = 3; // 0x3

public static final int MUXER_OUTPUT_MPEG_4 = 0; // 0x0

public static final int MUXER_OUTPUT_OGG = 4; // 0x4

public static final int MUXER_OUTPUT_WEBM = 1; // 0x1
}

}

