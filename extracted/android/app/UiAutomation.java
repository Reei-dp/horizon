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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class UiAutomation {

UiAutomation() { throw new RuntimeException("Stub!"); }

public void adoptShellPermissionIdentity() { throw new RuntimeException("Stub!"); }

public void adoptShellPermissionIdentity(@android.annotation.Nullable java.lang.String... permissions) { throw new RuntimeException("Stub!"); }

public boolean clearCache() { throw new RuntimeException("Stub!"); }

@Deprecated
public void clearWindowAnimationFrameStats() { throw new RuntimeException("Stub!"); }

public boolean clearWindowContentFrameStats(int windowId) { throw new RuntimeException("Stub!"); }

public void dropShellPermissionIdentity() { throw new RuntimeException("Stub!"); }

public android.view.accessibility.AccessibilityEvent executeAndWaitForEvent(java.lang.Runnable command, android.app.UiAutomation.AccessibilityEventFilter filter, long timeoutMillis) throws java.util.concurrent.TimeoutException { throw new RuntimeException("Stub!"); }

public android.os.ParcelFileDescriptor executeShellCommand(java.lang.String command) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.ParcelFileDescriptor[] executeShellCommandRw(@android.annotation.NonNull java.lang.String command) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.ParcelFileDescriptor[] executeShellCommandRwe(@android.annotation.NonNull java.lang.String command) { throw new RuntimeException("Stub!"); }

public android.view.accessibility.AccessibilityNodeInfo findFocus(int focus) { throw new RuntimeException("Stub!"); }

public android.view.accessibility.AccessibilityNodeInfo getRootInActiveWindow() { throw new RuntimeException("Stub!"); }

public android.accessibilityservice.AccessibilityServiceInfo getServiceInfo() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.view.WindowAnimationFrameStats getWindowAnimationFrameStats() { throw new RuntimeException("Stub!"); }

public android.view.WindowContentFrameStats getWindowContentFrameStats(int windowId) { throw new RuntimeException("Stub!"); }

public java.util.List<android.view.accessibility.AccessibilityWindowInfo> getWindows() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.util.SparseArray<java.util.List<android.view.accessibility.AccessibilityWindowInfo>> getWindowsOnAllDisplays() { throw new RuntimeException("Stub!"); }

public void grantRuntimePermission(java.lang.String packageName, java.lang.String permission) { throw new RuntimeException("Stub!"); }

public void grantRuntimePermissionAsUser(java.lang.String packageName, java.lang.String permission, android.os.UserHandle userHandle) { throw new RuntimeException("Stub!"); }

public boolean injectInputEvent(android.view.InputEvent event, boolean sync) { throw new RuntimeException("Stub!"); }

public boolean performGlobalAction(int action) { throw new RuntimeException("Stub!"); }

public void revokeRuntimePermission(java.lang.String packageName, java.lang.String permission) { throw new RuntimeException("Stub!"); }

public void revokeRuntimePermissionAsUser(java.lang.String packageName, java.lang.String permission, android.os.UserHandle userHandle) { throw new RuntimeException("Stub!"); }

public void setAnimationScale(float scale) { throw new RuntimeException("Stub!"); }

public void setOnAccessibilityEventListener(android.app.UiAutomation.OnAccessibilityEventListener listener) { throw new RuntimeException("Stub!"); }

public boolean setRotation(int rotation) { throw new RuntimeException("Stub!"); }

public void setRunAsMonkey(boolean enable) { throw new RuntimeException("Stub!"); }

public void setServiceInfo(android.accessibilityservice.AccessibilityServiceInfo info) { throw new RuntimeException("Stub!"); }

public android.graphics.Bitmap takeScreenshot() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Bitmap takeScreenshot(@android.annotation.NonNull android.view.Window window) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void waitForIdle(long idleTimeoutMillis, long globalTimeoutMillis) throws java.util.concurrent.TimeoutException { throw new RuntimeException("Stub!"); }

public static final int FLAG_DONT_SUPPRESS_ACCESSIBILITY_SERVICES = 1; // 0x1

public static final int FLAG_DONT_USE_ACCESSIBILITY = 2; // 0x2

public static final int ROTATION_FREEZE_0 = 0; // 0x0

public static final int ROTATION_FREEZE_180 = 2; // 0x2

public static final int ROTATION_FREEZE_270 = 3; // 0x3

public static final int ROTATION_FREEZE_90 = 1; // 0x1

public static final int ROTATION_FREEZE_CURRENT = -1; // 0xffffffff

public static final int ROTATION_UNFREEZE = -2; // 0xfffffffe
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface AccessibilityEventFilter {

public boolean accept(android.view.accessibility.AccessibilityEvent event);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnAccessibilityEventListener {

public void onAccessibilityEvent(android.view.accessibility.AccessibilityEvent event);
}

}

