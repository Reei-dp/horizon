/*
 * Copyright (C) 2007 The Android Open Source Project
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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class StatusBarManager {

StatusBarManager() { throw new RuntimeException("Stub!"); }

public boolean canLaunchCaptureContentActivityForNote(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public void requestAddTileService(@android.annotation.NonNull android.content.ComponentName tileServiceComponentName, @android.annotation.NonNull java.lang.CharSequence tileLabel, @android.annotation.NonNull android.graphics.drawable.Icon icon, @android.annotation.NonNull java.util.concurrent.Executor resultExecutor, @android.annotation.NonNull java.util.function.Consumer<java.lang.Integer> resultCallback) { throw new RuntimeException("Stub!"); }

public static final int TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND = 1004; // 0x3ec

public static final int TILE_ADD_REQUEST_ERROR_BAD_COMPONENT = 1002; // 0x3ea

public static final int TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE = 1000; // 0x3e8

public static final int TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER = 1003; // 0x3eb

public static final int TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE = 1005; // 0x3ed

public static final int TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS = 1001; // 0x3e9

public static final int TILE_ADD_REQUEST_RESULT_TILE_ADDED = 2; // 0x2

public static final int TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED = 1; // 0x1

public static final int TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED = 0; // 0x0
}

