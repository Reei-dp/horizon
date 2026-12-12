/*
 * Copyright (C) 2006 The Android Open Source Project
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
public class SurfaceView extends android.view.View {

public SurfaceView(android.content.Context context) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public SurfaceView(android.content.Context context, android.util.AttributeSet attrs) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public SurfaceView(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public SurfaceView(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr, int defStyleRes) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public void applyTransactionToFrame(@android.annotation.NonNull android.view.SurfaceControl.Transaction transaction) { throw new RuntimeException("Stub!"); }

public void clearChildSurfacePackage() { throw new RuntimeException("Stub!"); }

protected void dispatchDraw(android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

public void draw(android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

public boolean gatherTransparentRegion(android.graphics.Region region) { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getAccessibilityClassName() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.SurfaceControlViewHost.SurfacePackage getChildSurfacePackage() { throw new RuntimeException("Stub!"); }

public int getCompositionOrder() { throw new RuntimeException("Stub!"); }

public android.view.SurfaceHolder getHolder() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public android.os.IBinder getHostToken() { throw new RuntimeException("Stub!"); }

public int getImportantForAccessibility() { throw new RuntimeException("Stub!"); }

public android.view.SurfaceControl getSurfaceControl() { throw new RuntimeException("Stub!"); }

public boolean hasOverlappingRendering() { throw new RuntimeException("Stub!"); }

protected void onAttachedToWindow() { throw new RuntimeException("Stub!"); }

protected void onDetachedFromWindow() { throw new RuntimeException("Stub!"); }

protected void onFocusChanged(boolean gainFocus, int direction, @android.annotation.Nullable android.graphics.Rect previouslyFocusedRect) { throw new RuntimeException("Stub!"); }

protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) { throw new RuntimeException("Stub!"); }

protected boolean onSetAlpha(int alpha) { throw new RuntimeException("Stub!"); }

protected void onWindowVisibilityChanged(int visibility) { throw new RuntimeException("Stub!"); }

public void setAlpha(float alpha) { throw new RuntimeException("Stub!"); }

public void setChildSurfacePackage(@android.annotation.NonNull android.view.SurfaceControlViewHost.SurfacePackage p) { throw new RuntimeException("Stub!"); }

public void setClipBounds(android.graphics.Rect clipBounds) { throw new RuntimeException("Stub!"); }

public void setCompositionOrder(int compositionOrder) { throw new RuntimeException("Stub!"); }

public void setDesiredHdrHeadroom(float desiredHeadroom) { throw new RuntimeException("Stub!"); }

public void setSecure(boolean isSecure) { throw new RuntimeException("Stub!"); }

public void setSurfaceLifecycle(int lifecycleStrategy) { throw new RuntimeException("Stub!"); }

public void setVisibility(int visibility) { throw new RuntimeException("Stub!"); }

public void setZOrderMediaOverlay(boolean isMediaOverlay) { throw new RuntimeException("Stub!"); }

public void setZOrderOnTop(boolean onTop) { throw new RuntimeException("Stub!"); }

public static final int SURFACE_LIFECYCLE_DEFAULT = 0; // 0x0

public static final int SURFACE_LIFECYCLE_FOLLOWS_ATTACHMENT = 2; // 0x2

public static final int SURFACE_LIFECYCLE_FOLLOWS_VISIBILITY = 1; // 0x1
}

