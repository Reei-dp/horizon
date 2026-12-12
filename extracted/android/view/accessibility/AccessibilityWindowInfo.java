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


package android.view.accessibility;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AccessibilityWindowInfo implements android.os.Parcelable {

public AccessibilityWindowInfo() { throw new RuntimeException("Stub!"); }

public AccessibilityWindowInfo(@android.annotation.NonNull android.view.accessibility.AccessibilityWindowInfo info) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

public android.view.accessibility.AccessibilityNodeInfo getAnchor() { throw new RuntimeException("Stub!"); }

public void getBoundsInScreen(android.graphics.Rect outBounds) { throw new RuntimeException("Stub!"); }

public android.view.accessibility.AccessibilityWindowInfo getChild(int index) { throw new RuntimeException("Stub!"); }

public int getChildCount() { throw new RuntimeException("Stub!"); }

public int getDisplayId() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

public int getLayer() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.LocaleList getLocales() { throw new RuntimeException("Stub!"); }

public android.view.accessibility.AccessibilityWindowInfo getParent() { throw new RuntimeException("Stub!"); }

public void getRegionInScreen(@android.annotation.NonNull android.graphics.Region outRegion) { throw new RuntimeException("Stub!"); }

public android.view.accessibility.AccessibilityNodeInfo getRoot() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.accessibility.AccessibilityNodeInfo getRoot(int prefetchingStrategy) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getTitle() { throw new RuntimeException("Stub!"); }

public long getTransitionTimeMillis() { throw new RuntimeException("Stub!"); }

public int getType() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isAccessibilityFocused() { throw new RuntimeException("Stub!"); }

public boolean isActive() { throw new RuntimeException("Stub!"); }

public boolean isFocused() { throw new RuntimeException("Stub!"); }

public boolean isInPictureInPictureMode() { throw new RuntimeException("Stub!"); }

public static android.view.accessibility.AccessibilityWindowInfo obtain() { throw new RuntimeException("Stub!"); }

public static android.view.accessibility.AccessibilityWindowInfo obtain(android.view.accessibility.AccessibilityWindowInfo info) { throw new RuntimeException("Stub!"); }

public void recycle() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel parcel, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.accessibility.AccessibilityWindowInfo> CREATOR;
static { CREATOR = null; }

public static final int TYPE_ACCESSIBILITY_OVERLAY = 4; // 0x4

public static final int TYPE_APPLICATION = 1; // 0x1

public static final int TYPE_INPUT_METHOD = 2; // 0x2

public static final int TYPE_MAGNIFICATION_OVERLAY = 6; // 0x6

public static final int TYPE_SPLIT_SCREEN_DIVIDER = 5; // 0x5

public static final int TYPE_SYSTEM = 3; // 0x3

public static final int TYPE_WINDOW_CONTROL = 7; // 0x7
}

