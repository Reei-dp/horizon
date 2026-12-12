/*
 * Copyright (C) 2020 The Android Open Source Project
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


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ScrollCaptureTarget {

public ScrollCaptureTarget(@android.annotation.NonNull android.view.View scrollTarget, @android.annotation.NonNull android.graphics.Rect localVisibleRect, @android.annotation.NonNull android.graphics.Point positionInWindow, @android.annotation.NonNull android.view.ScrollCaptureCallback callback) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.ScrollCaptureCallback getCallback() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.View getContainingView() { throw new RuntimeException("Stub!"); }

public int getHint() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Rect getLocalVisibleRect() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Point getPositionInWindow() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Rect getScrollBounds() { throw new RuntimeException("Stub!"); }

public void setScrollBounds(@android.annotation.Nullable android.graphics.Rect scrollBounds) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void updatePositionInWindow() { throw new RuntimeException("Stub!"); }
}

