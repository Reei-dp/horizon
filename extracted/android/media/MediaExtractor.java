/*
 * Copyright (C) 2012 The Android Open Source Project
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
public final class MediaExtractor {

public MediaExtractor() { throw new RuntimeException("Stub!"); }

public native boolean advance();

protected void finalize() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.media.AudioPresentation> getAudioPresentations(int trackIndex) { throw new RuntimeException("Stub!"); }

public native long getCachedDuration();

public android.media.MediaExtractor.CasInfo getCasInfo(int index) { throw new RuntimeException("Stub!"); }

public android.media.DrmInitData getDrmInitData() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.metrics.LogSessionId getLogSessionId() { throw new RuntimeException("Stub!"); }

public android.os.PersistableBundle getMetrics() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.util.Map<java.util.UUID,byte[]> getPsshInfo() { throw new RuntimeException("Stub!"); }

public native boolean getSampleCryptoInfo(@android.annotation.NonNull android.media.MediaCodec.CryptoInfo info);

public native int getSampleFlags();

public native long getSampleSize();

public native long getSampleTime();

public native int getSampleTrackIndex();

public native int getTrackCount();

@android.annotation.NonNull
public android.media.MediaFormat getTrackFormat(int index) { throw new RuntimeException("Stub!"); }

public native boolean hasCacheReachedEndOfStream();

public native int readSampleData(@android.annotation.NonNull java.nio.ByteBuffer byteBuf, int offset);

public native void release();

public native void seekTo(long timeUs, int mode);

public native void selectTrack(int index);

public void setDataSource(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.net.Uri uri, @android.annotation.Nullable java.util.Map<java.lang.String,java.lang.String> headers) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void setDataSource(@android.annotation.NonNull android.content.res.AssetFileDescriptor afd) throws java.io.IOException, java.lang.IllegalArgumentException, java.lang.IllegalStateException { throw new RuntimeException("Stub!"); }

public native void setDataSource(@android.annotation.NonNull android.media.MediaDataSource dataSource) throws java.io.IOException;

public void setDataSource(@android.annotation.NonNull java.io.FileDescriptor fd) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public native void setDataSource(@android.annotation.NonNull java.io.FileDescriptor fd, long offset, long length) throws java.io.IOException;

public void setDataSource(@android.annotation.NonNull java.lang.String path) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void setDataSource(@android.annotation.NonNull java.lang.String path, @android.annotation.Nullable java.util.Map<java.lang.String,java.lang.String> headers) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void setLogSessionId(@android.annotation.NonNull android.media.metrics.LogSessionId logSessionId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setMediaCas(@android.annotation.NonNull android.media.MediaCas mediaCas) { throw new RuntimeException("Stub!"); }

public native void unselectTrack(int index);

public static final int SAMPLE_FLAG_ENCRYPTED = 2; // 0x2

public static final int SAMPLE_FLAG_PARTIAL_FRAME = 4; // 0x4

public static final int SAMPLE_FLAG_SYNC = 1; // 0x1

public static final int SEEK_TO_CLOSEST_SYNC = 2; // 0x2

public static final int SEEK_TO_NEXT_SYNC = 1; // 0x1

public static final int SEEK_TO_PREVIOUS_SYNC = 0; // 0x0
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class CasInfo {

CasInfo() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public byte[] getPrivateData() { throw new RuntimeException("Stub!"); }

public android.media.MediaCas.Session getSession() { throw new RuntimeException("Stub!"); }

public int getSystemId() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class MetricsConstants {

MetricsConstants() { throw new RuntimeException("Stub!"); }

public static final java.lang.String FORMAT = "android.media.mediaextractor.fmt";

public static final java.lang.String MIME_TYPE = "android.media.mediaextractor.mime";

public static final java.lang.String TRACKS = "android.media.mediaextractor.ntrk";
}

}

