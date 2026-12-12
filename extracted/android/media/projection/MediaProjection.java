/*
 * Copyright (C) 2014 The Android Open Source Project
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


package android.media.projection;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class MediaProjection {

MediaProjection() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.hardware.display.VirtualDisplay createVirtualDisplay(@android.annotation.NonNull java.lang.String name, int width, int height, int dpi, int flags, @android.annotation.Nullable android.view.Surface surface, @android.annotation.Nullable android.hardware.display.VirtualDisplay.Callback callback, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void registerCallback(@android.annotation.NonNull android.media.projection.MediaProjection.Callback callback, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void stop() { throw new RuntimeException("Stub!"); }

public void unregisterCallback(@android.annotation.NonNull android.media.projection.MediaProjection.Callback callback) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class Callback {

public Callback() { throw new RuntimeException("Stub!"); }

public void onCapturedContentResize(int width, int height) { throw new RuntimeException("Stub!"); }

public void onCapturedContentVisibilityChanged(boolean isVisible) { throw new RuntimeException("Stub!"); }

public void onStop() { throw new RuntimeException("Stub!"); }
}

}

