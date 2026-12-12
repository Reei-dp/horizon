/*
 * Copyright (C) 2010 The Android Open Source Project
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
public class ScaleGestureDetector {

public ScaleGestureDetector(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.view.ScaleGestureDetector.OnScaleGestureListener listener) { throw new RuntimeException("Stub!"); }

public ScaleGestureDetector(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.view.ScaleGestureDetector.OnScaleGestureListener listener, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public float getCurrentSpan() { throw new RuntimeException("Stub!"); }

public float getCurrentSpanX() { throw new RuntimeException("Stub!"); }

public float getCurrentSpanY() { throw new RuntimeException("Stub!"); }

public long getEventTime() { throw new RuntimeException("Stub!"); }

public float getFocusX() { throw new RuntimeException("Stub!"); }

public float getFocusY() { throw new RuntimeException("Stub!"); }

public float getPreviousSpan() { throw new RuntimeException("Stub!"); }

public float getPreviousSpanX() { throw new RuntimeException("Stub!"); }

public float getPreviousSpanY() { throw new RuntimeException("Stub!"); }

public float getScaleFactor() { throw new RuntimeException("Stub!"); }

public long getTimeDelta() { throw new RuntimeException("Stub!"); }

public boolean isInProgress() { throw new RuntimeException("Stub!"); }

public boolean isQuickScaleEnabled() { throw new RuntimeException("Stub!"); }

public boolean isStylusScaleEnabled() { throw new RuntimeException("Stub!"); }

public boolean onTouchEvent(@android.annotation.NonNull android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public void setQuickScaleEnabled(boolean scales) { throw new RuntimeException("Stub!"); }

public void setStylusScaleEnabled(boolean scales) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnScaleGestureListener {

public boolean onScale(@android.annotation.NonNull android.view.ScaleGestureDetector detector);

public boolean onScaleBegin(@android.annotation.NonNull android.view.ScaleGestureDetector detector);

public void onScaleEnd(@android.annotation.NonNull android.view.ScaleGestureDetector detector);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class SimpleOnScaleGestureListener implements android.view.ScaleGestureDetector.OnScaleGestureListener {

public SimpleOnScaleGestureListener() { throw new RuntimeException("Stub!"); }

public boolean onScale(@android.annotation.NonNull android.view.ScaleGestureDetector detector) { throw new RuntimeException("Stub!"); }

public boolean onScaleBegin(@android.annotation.NonNull android.view.ScaleGestureDetector detector) { throw new RuntimeException("Stub!"); }

public void onScaleEnd(@android.annotation.NonNull android.view.ScaleGestureDetector detector) { throw new RuntimeException("Stub!"); }
}

}

