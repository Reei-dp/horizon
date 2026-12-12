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


package android.hardware.display;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class DisplayManager {

DisplayManager() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.hardware.display.VirtualDisplay createVirtualDisplay(@android.annotation.NonNull android.hardware.display.VirtualDisplayConfig config) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.hardware.display.VirtualDisplay createVirtualDisplay(@android.annotation.NonNull android.hardware.display.VirtualDisplayConfig config, @android.annotation.Nullable android.os.Handler handler, @android.annotation.Nullable android.hardware.display.VirtualDisplay.Callback callback) { throw new RuntimeException("Stub!"); }

public android.hardware.display.VirtualDisplay createVirtualDisplay(@android.annotation.NonNull java.lang.String name, int width, int height, int densityDpi, @android.annotation.Nullable android.view.Surface surface, int flags) { throw new RuntimeException("Stub!"); }

public android.hardware.display.VirtualDisplay createVirtualDisplay(@android.annotation.NonNull java.lang.String name, int width, int height, int densityDpi, @android.annotation.Nullable android.view.Surface surface, int flags, @android.annotation.Nullable android.hardware.display.VirtualDisplay.Callback callback, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public android.view.Display getDisplay(int displayId) { throw new RuntimeException("Stub!"); }

public android.view.Display[] getDisplays() { throw new RuntimeException("Stub!"); }

public android.view.Display[] getDisplays(java.lang.String category) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.display.HdrConversionMode getHdrConversionMode() { throw new RuntimeException("Stub!"); }

public int getMatchContentFrameRateUserPreference() { throw new RuntimeException("Stub!"); }

public void registerDisplayListener(android.hardware.display.DisplayManager.DisplayListener listener, android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void registerDisplayListener(@android.annotation.NonNull java.util.concurrent.Executor executor, long eventFilter, @android.annotation.NonNull android.hardware.display.DisplayManager.DisplayListener listener) { throw new RuntimeException("Stub!"); }

public void unregisterDisplayListener(android.hardware.display.DisplayManager.DisplayListener listener) { throw new RuntimeException("Stub!"); }

public static final java.lang.String DISPLAY_CATEGORY_PRESENTATION = "android.hardware.display.category.PRESENTATION";

public static final long EVENT_TYPE_DISPLAY_ADDED = 1L; // 0x1L

public static final long EVENT_TYPE_DISPLAY_CHANGED = 4L; // 0x4L

public static final long EVENT_TYPE_DISPLAY_REFRESH_RATE = 8L; // 0x8L

public static final long EVENT_TYPE_DISPLAY_REMOVED = 2L; // 0x2L

public static final long EVENT_TYPE_DISPLAY_STATE = 16L; // 0x10L

public static final int MATCH_CONTENT_FRAMERATE_ALWAYS = 2; // 0x2

public static final int MATCH_CONTENT_FRAMERATE_NEVER = 0; // 0x0

public static final int MATCH_CONTENT_FRAMERATE_SEAMLESSS_ONLY = 1; // 0x1

public static final int MATCH_CONTENT_FRAMERATE_UNKNOWN = -1; // 0xffffffff

public static final int VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR = 16; // 0x10

public static final int VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY = 8; // 0x8

public static final int VIRTUAL_DISPLAY_FLAG_PRESENTATION = 2; // 0x2

public static final int VIRTUAL_DISPLAY_FLAG_PUBLIC = 1; // 0x1

public static final int VIRTUAL_DISPLAY_FLAG_SECURE = 4; // 0x4
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface DisplayListener {

public void onDisplayAdded(int displayId);

public void onDisplayChanged(int displayId);

public void onDisplayRemoved(int displayId);
}

}

