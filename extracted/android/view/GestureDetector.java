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


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class GestureDetector {

public GestureDetector(@android.annotation.Nullable android.content.Context context, @android.annotation.NonNull android.view.GestureDetector.OnGestureListener listener) { throw new RuntimeException("Stub!"); }

public GestureDetector(@android.annotation.Nullable android.content.Context context, @android.annotation.NonNull android.view.GestureDetector.OnGestureListener listener, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public GestureDetector(@android.annotation.Nullable android.content.Context context, @android.annotation.NonNull android.view.GestureDetector.OnGestureListener listener, @android.annotation.Nullable android.os.Handler handler, boolean unused) { throw new RuntimeException("Stub!"); }

@Deprecated
public GestureDetector(@android.annotation.NonNull android.view.GestureDetector.OnGestureListener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public GestureDetector(@android.annotation.NonNull android.view.GestureDetector.OnGestureListener listener, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public boolean isLongpressEnabled() { throw new RuntimeException("Stub!"); }

public boolean onGenericMotionEvent(@android.annotation.NonNull android.view.MotionEvent ev) { throw new RuntimeException("Stub!"); }

public boolean onTouchEvent(@android.annotation.NonNull android.view.MotionEvent ev) { throw new RuntimeException("Stub!"); }

public void setContextClickListener(@android.annotation.Nullable android.view.GestureDetector.OnContextClickListener onContextClickListener) { throw new RuntimeException("Stub!"); }

public void setIsLongpressEnabled(boolean isLongpressEnabled) { throw new RuntimeException("Stub!"); }

public void setOnDoubleTapListener(@android.annotation.Nullable android.view.GestureDetector.OnDoubleTapListener onDoubleTapListener) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnContextClickListener {

public boolean onContextClick(@android.annotation.NonNull android.view.MotionEvent e);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnDoubleTapListener {

public boolean onDoubleTap(@android.annotation.NonNull android.view.MotionEvent e);

public boolean onDoubleTapEvent(@android.annotation.NonNull android.view.MotionEvent e);

public boolean onSingleTapConfirmed(@android.annotation.NonNull android.view.MotionEvent e);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnGestureListener {

public boolean onDown(@android.annotation.NonNull android.view.MotionEvent e);

public boolean onFling(@android.annotation.Nullable android.view.MotionEvent e1, @android.annotation.NonNull android.view.MotionEvent e2, float velocityX, float velocityY);

public void onLongPress(@android.annotation.NonNull android.view.MotionEvent e);

public boolean onScroll(@android.annotation.Nullable android.view.MotionEvent e1, @android.annotation.NonNull android.view.MotionEvent e2, float distanceX, float distanceY);

public void onShowPress(@android.annotation.NonNull android.view.MotionEvent e);

public boolean onSingleTapUp(@android.annotation.NonNull android.view.MotionEvent e);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class SimpleOnGestureListener implements android.view.GestureDetector.OnContextClickListener, android.view.GestureDetector.OnDoubleTapListener, android.view.GestureDetector.OnGestureListener {

public SimpleOnGestureListener() { throw new RuntimeException("Stub!"); }

public boolean onContextClick(@android.annotation.NonNull android.view.MotionEvent e) { throw new RuntimeException("Stub!"); }

public boolean onDoubleTap(@android.annotation.NonNull android.view.MotionEvent e) { throw new RuntimeException("Stub!"); }

public boolean onDoubleTapEvent(@android.annotation.NonNull android.view.MotionEvent e) { throw new RuntimeException("Stub!"); }

public boolean onDown(@android.annotation.NonNull android.view.MotionEvent e) { throw new RuntimeException("Stub!"); }

public boolean onFling(@android.annotation.Nullable android.view.MotionEvent e1, @android.annotation.NonNull android.view.MotionEvent e2, float velocityX, float velocityY) { throw new RuntimeException("Stub!"); }

public void onLongPress(@android.annotation.NonNull android.view.MotionEvent e) { throw new RuntimeException("Stub!"); }

public boolean onScroll(@android.annotation.Nullable android.view.MotionEvent e1, @android.annotation.NonNull android.view.MotionEvent e2, float distanceX, float distanceY) { throw new RuntimeException("Stub!"); }

public void onShowPress(@android.annotation.NonNull android.view.MotionEvent e) { throw new RuntimeException("Stub!"); }

public boolean onSingleTapConfirmed(@android.annotation.NonNull android.view.MotionEvent e) { throw new RuntimeException("Stub!"); }

public boolean onSingleTapUp(@android.annotation.NonNull android.view.MotionEvent e) { throw new RuntimeException("Stub!"); }
}

}

