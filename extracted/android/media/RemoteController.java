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
@Deprecated
public final class RemoteController {

@Deprecated
public RemoteController(android.content.Context context, android.media.RemoteController.OnClientUpdateListener updateListener) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public RemoteController(android.content.Context context, android.media.RemoteController.OnClientUpdateListener updateListener, android.os.Looper looper) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean clearArtworkConfiguration() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.media.RemoteController.MetadataEditor editMetadata() { throw new RuntimeException("Stub!"); }

@Deprecated
public long getEstimatedMediaPosition() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean seekTo(long timeMs) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean sendMediaKeyEvent(android.view.KeyEvent keyEvent) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean setArtworkConfiguration(int width, int height) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean setSynchronizationMode(int sync) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated public static final int POSITION_SYNCHRONIZATION_CHECK = 1; // 0x1

@Deprecated public static final int POSITION_SYNCHRONIZATION_NONE = 0; // 0x0
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class MetadataEditor extends android.media.MediaMetadataEditor {

@Deprecated
MetadataEditor() { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized void apply() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnClientUpdateListener {

@Deprecated
public void onClientChange(boolean clearing);

@Deprecated
public void onClientMetadataUpdate(android.media.RemoteController.MetadataEditor metadataEditor);

@Deprecated
public void onClientPlaybackStateUpdate(int state);

@Deprecated
public void onClientPlaybackStateUpdate(int state, long stateChangeTimeMs, long currentPosMs, float speed);

@Deprecated
public void onClientTransportControlUpdate(int transportControlFlags);
}

}

