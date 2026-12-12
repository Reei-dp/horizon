/*
 * Copyright (C) 2011 The Android Open Source Project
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
@Deprecated
public class RemoteControlClient {

@Deprecated
public RemoteControlClient(android.app.PendingIntent mediaButtonIntent) { throw new RuntimeException("Stub!"); }

@Deprecated
public RemoteControlClient(android.app.PendingIntent mediaButtonIntent, android.os.Looper looper) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.media.RemoteControlClient.MetadataEditor editMetadata(boolean startEmpty) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.media.session.MediaSession getMediaSession() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setMetadataUpdateListener(android.media.RemoteControlClient.OnMetadataUpdateListener l) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setOnGetPlaybackPositionListener(android.media.RemoteControlClient.OnGetPlaybackPositionListener l) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPlaybackPositionUpdateListener(android.media.RemoteControlClient.OnPlaybackPositionUpdateListener l) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPlaybackState(int state) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPlaybackState(int state, long timeInMs, float playbackSpeed) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setTransportControlFlags(int transportControlFlags) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int FLAG_KEY_MEDIA_FAST_FORWARD = 64; // 0x40

@Deprecated public static final int FLAG_KEY_MEDIA_NEXT = 128; // 0x80

@Deprecated public static final int FLAG_KEY_MEDIA_PAUSE = 16; // 0x10

@Deprecated public static final int FLAG_KEY_MEDIA_PLAY = 4; // 0x4

@Deprecated public static final int FLAG_KEY_MEDIA_PLAY_PAUSE = 8; // 0x8

@Deprecated public static final int FLAG_KEY_MEDIA_POSITION_UPDATE = 256; // 0x100

@Deprecated public static final int FLAG_KEY_MEDIA_PREVIOUS = 1; // 0x1

@Deprecated public static final int FLAG_KEY_MEDIA_RATING = 512; // 0x200

@Deprecated public static final int FLAG_KEY_MEDIA_REWIND = 2; // 0x2

@Deprecated public static final int FLAG_KEY_MEDIA_STOP = 32; // 0x20

@Deprecated public static final int PLAYSTATE_BUFFERING = 8; // 0x8

@Deprecated public static final int PLAYSTATE_ERROR = 9; // 0x9

@Deprecated public static final int PLAYSTATE_FAST_FORWARDING = 4; // 0x4

@Deprecated public static final int PLAYSTATE_PAUSED = 2; // 0x2

@Deprecated public static final int PLAYSTATE_PLAYING = 3; // 0x3

@Deprecated public static final int PLAYSTATE_REWINDING = 5; // 0x5

@Deprecated public static final int PLAYSTATE_SKIPPING_BACKWARDS = 7; // 0x7

@Deprecated public static final int PLAYSTATE_SKIPPING_FORWARDS = 6; // 0x6

@Deprecated public static final int PLAYSTATE_STOPPED = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class MetadataEditor extends android.media.MediaMetadataEditor {

@Deprecated
MetadataEditor() { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized void apply() { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized void clear() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.Object clone() throws java.lang.CloneNotSupportedException { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized android.media.RemoteControlClient.MetadataEditor putBitmap(int key, android.graphics.Bitmap bitmap) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized android.media.RemoteControlClient.MetadataEditor putLong(int key, long value) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized android.media.RemoteControlClient.MetadataEditor putObject(int key, java.lang.Object object) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized android.media.RemoteControlClient.MetadataEditor putString(int key, java.lang.String value) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated public static final int BITMAP_KEY_ARTWORK = 100; // 0x64
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnGetPlaybackPositionListener {

@Deprecated
public long onGetPlaybackPosition();
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnMetadataUpdateListener {

@Deprecated
public void onMetadataUpdate(int key, java.lang.Object newValue);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnPlaybackPositionUpdateListener {

@Deprecated
public void onPlaybackPositionUpdate(long newPositionMs);
}

}

