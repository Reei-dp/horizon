/*
 * Copyright (C) 2008 The Android Open Source Project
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
@Deprecated
public class SlidingDrawer extends android.view.ViewGroup {

@Deprecated
public SlidingDrawer(android.content.Context context, android.util.AttributeSet attrs) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public SlidingDrawer(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public SlidingDrawer(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr, int defStyleRes) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public void animateClose() { throw new RuntimeException("Stub!"); }

@Deprecated
public void animateOpen() { throw new RuntimeException("Stub!"); }

@Deprecated
public void animateToggle() { throw new RuntimeException("Stub!"); }

@Deprecated
public void close() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void dispatchDraw(android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getAccessibilityClassName() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.view.View getContent() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.view.View getHandle() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isMoving() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isOpened() { throw new RuntimeException("Stub!"); }

@Deprecated
public void lock() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onFinishInflate() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onInterceptTouchEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onLayout(boolean changed, int l, int t, int r, int b) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onTouchEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

@Deprecated
public void open() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setOnDrawerCloseListener(android.widget.SlidingDrawer.OnDrawerCloseListener onDrawerCloseListener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setOnDrawerOpenListener(android.widget.SlidingDrawer.OnDrawerOpenListener onDrawerOpenListener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setOnDrawerScrollListener(android.widget.SlidingDrawer.OnDrawerScrollListener onDrawerScrollListener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void toggle() { throw new RuntimeException("Stub!"); }

@Deprecated
public void unlock() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int ORIENTATION_HORIZONTAL = 0; // 0x0

@Deprecated public static final int ORIENTATION_VERTICAL = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnDrawerCloseListener {

@Deprecated
public void onDrawerClosed();
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnDrawerOpenListener {

@Deprecated
public void onDrawerOpened();
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnDrawerScrollListener {

@Deprecated
public void onScrollEnded();

@Deprecated
public void onScrollStarted();
}

}

