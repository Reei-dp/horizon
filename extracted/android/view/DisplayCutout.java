/*
 * Copyright 2017 The Android Open Source Project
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
public final class DisplayCutout {

public DisplayCutout(@android.annotation.NonNull android.graphics.Insets safeInsets, @android.annotation.Nullable android.graphics.Rect boundLeft, @android.annotation.Nullable android.graphics.Rect boundTop, @android.annotation.Nullable android.graphics.Rect boundRight, @android.annotation.Nullable android.graphics.Rect boundBottom) { throw new RuntimeException("Stub!"); }

public DisplayCutout(@android.annotation.NonNull android.graphics.Insets safeInsets, @android.annotation.Nullable android.graphics.Rect boundLeft, @android.annotation.Nullable android.graphics.Rect boundTop, @android.annotation.Nullable android.graphics.Rect boundRight, @android.annotation.Nullable android.graphics.Rect boundBottom, @android.annotation.NonNull android.graphics.Insets waterfallInsets) { throw new RuntimeException("Stub!"); }

@Deprecated
public DisplayCutout(@android.annotation.Nullable android.graphics.Rect safeInsets, @android.annotation.Nullable java.util.List<android.graphics.Rect> boundingRects) { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Rect getBoundingRectBottom() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Rect getBoundingRectLeft() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Rect getBoundingRectRight() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Rect getBoundingRectTop() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.graphics.Rect> getBoundingRects() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Path getCutoutPath() { throw new RuntimeException("Stub!"); }

public int getSafeInsetBottom() { throw new RuntimeException("Stub!"); }

public int getSafeInsetLeft() { throw new RuntimeException("Stub!"); }

public int getSafeInsetRight() { throw new RuntimeException("Stub!"); }

public int getSafeInsetTop() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Insets getWaterfallInsets() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayCutout build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayCutout.Builder setBoundingRectBottom(@android.annotation.NonNull android.graphics.Rect boundingRectBottom) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayCutout.Builder setBoundingRectLeft(@android.annotation.NonNull android.graphics.Rect boundingRectLeft) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayCutout.Builder setBoundingRectRight(@android.annotation.NonNull android.graphics.Rect boundingRectRight) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayCutout.Builder setBoundingRectTop(@android.annotation.NonNull android.graphics.Rect boundingRectTop) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayCutout.Builder setCutoutPath(@android.annotation.NonNull android.graphics.Path cutoutPath) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayCutout.Builder setSafeInsets(@android.annotation.NonNull android.graphics.Insets safeInsets) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayCutout.Builder setWaterfallInsets(@android.annotation.NonNull android.graphics.Insets waterfallInsets) { throw new RuntimeException("Stub!"); }
}

}

