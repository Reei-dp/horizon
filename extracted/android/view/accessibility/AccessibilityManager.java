/*
 * Copyright (C) 2009 The Android Open Source Project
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


package android.view.accessibility;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AccessibilityManager {

AccessibilityManager() { throw new RuntimeException("Stub!"); }

public void addAccessibilityRequestPreparer(android.view.accessibility.AccessibilityRequestPreparer preparer) { throw new RuntimeException("Stub!"); }

public void addAccessibilityServicesStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public void addAccessibilityServicesStateChangeListener(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public boolean addAccessibilityStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public void addAccessibilityStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener listener, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void addAudioDescriptionRequestedChangeListener(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.view.accessibility.AccessibilityManager.AudioDescriptionRequestedChangeListener listener) { throw new RuntimeException("Stub!"); }

public void addHighContrastTextStateChangeListener(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.view.accessibility.AccessibilityManager.HighContrastTextStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public boolean addTouchExplorationStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public void addTouchExplorationStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener listener, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public int getAccessibilityFocusColor() { throw new RuntimeException("Stub!"); }

public int getAccessibilityFocusStrokeWidth() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.content.pm.ServiceInfo> getAccessibilityServiceList() { throw new RuntimeException("Stub!"); }

public java.util.List<android.accessibilityservice.AccessibilityServiceInfo> getEnabledAccessibilityServiceList(int feedbackTypeFlags) { throw new RuntimeException("Stub!"); }

public java.util.List<android.accessibilityservice.AccessibilityServiceInfo> getInstalledAccessibilityServiceList() { throw new RuntimeException("Stub!"); }

public int getRecommendedTimeoutMillis(int originalTimeout, int uiContentFlags) { throw new RuntimeException("Stub!"); }

public void interrupt() { throw new RuntimeException("Stub!"); }

public static boolean isAccessibilityButtonSupported() { throw new RuntimeException("Stub!"); }

public boolean isAudioDescriptionRequested() { throw new RuntimeException("Stub!"); }

public boolean isEnabled() { throw new RuntimeException("Stub!"); }

public boolean isHighContrastTextEnabled() { throw new RuntimeException("Stub!"); }

public boolean isRequestFromAccessibilityTool() { throw new RuntimeException("Stub!"); }

public boolean isTouchExplorationEnabled() { throw new RuntimeException("Stub!"); }

public void removeAccessibilityRequestPreparer(android.view.accessibility.AccessibilityRequestPreparer preparer) { throw new RuntimeException("Stub!"); }

public boolean removeAccessibilityServicesStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public boolean removeAccessibilityStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public boolean removeAudioDescriptionRequestedChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.AudioDescriptionRequestedChangeListener listener) { throw new RuntimeException("Stub!"); }

public void removeHighContrastTextStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.HighContrastTextStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public boolean removeTouchExplorationStateChangeListener(@android.annotation.NonNull android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener listener) { throw new RuntimeException("Stub!"); }

public void sendAccessibilityEvent(android.view.accessibility.AccessibilityEvent event) { throw new RuntimeException("Stub!"); }

public static final int FLAG_CONTENT_CONTROLS = 4; // 0x4

public static final int FLAG_CONTENT_ICONS = 1; // 0x1

public static final int FLAG_CONTENT_TEXT = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface AccessibilityServicesStateChangeListener {

public void onAccessibilityServicesStateChanged(@android.annotation.NonNull android.view.accessibility.AccessibilityManager manager);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface AccessibilityStateChangeListener {

public void onAccessibilityStateChanged(boolean enabled);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface AudioDescriptionRequestedChangeListener {

public void onAudioDescriptionRequestedChanged(boolean enabled);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface HighContrastTextStateChangeListener {

public void onHighContrastTextStateChanged(boolean enabled);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface TouchExplorationStateChangeListener {

public void onTouchExplorationStateChanged(boolean enabled);
}

}

