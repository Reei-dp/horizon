/*
 * Copyright (C) 2017 The Android Open Source Project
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


package android.widget;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Magnifier {

@Deprecated
public Magnifier(@android.annotation.NonNull android.view.View view) { throw new RuntimeException("Stub!"); }

public void dismiss() { throw new RuntimeException("Stub!"); }

public float getCornerRadius() { throw new RuntimeException("Stub!"); }

public int getDefaultHorizontalSourceToMagnifierOffset() { throw new RuntimeException("Stub!"); }

public int getDefaultVerticalSourceToMagnifierOffset() { throw new RuntimeException("Stub!"); }

public float getElevation() { throw new RuntimeException("Stub!"); }

public int getHeight() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.drawable.Drawable getOverlay() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Point getPosition() { throw new RuntimeException("Stub!"); }

public int getSourceHeight() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Point getSourcePosition() { throw new RuntimeException("Stub!"); }

public int getSourceWidth() { throw new RuntimeException("Stub!"); }

public int getWidth() { throw new RuntimeException("Stub!"); }

public float getZoom() { throw new RuntimeException("Stub!"); }

public boolean isClippingEnabled() { throw new RuntimeException("Stub!"); }

public void setZoom(float zoom) { throw new RuntimeException("Stub!"); }

public void show(float sourceCenterX, float sourceCenterY) { throw new RuntimeException("Stub!"); }

public void show(float sourceCenterX, float sourceCenterY, float magnifierCenterX, float magnifierCenterY) { throw new RuntimeException("Stub!"); }

public void update() { throw new RuntimeException("Stub!"); }

public static final int SOURCE_BOUND_MAX_IN_SURFACE = 0; // 0x0

public static final int SOURCE_BOUND_MAX_VISIBLE = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.view.View view) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier.Builder setClippingEnabled(boolean clip) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier.Builder setCornerRadius(float cornerRadius) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier.Builder setDefaultSourceToMagnifierOffset(int horizontalOffset, int verticalOffset) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier.Builder setElevation(float elevation) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier.Builder setInitialZoom(float zoom) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier.Builder setOverlay(@android.annotation.Nullable android.graphics.drawable.Drawable overlay) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier.Builder setSize(int width, int height) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Magnifier.Builder setSourceBounds(int left, int top, int right, int bottom) { throw new RuntimeException("Stub!"); }
}

}

