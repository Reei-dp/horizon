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


package android.widget.inline;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class InlineContentView extends android.view.ViewGroup {

InlineContentView() { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.SurfaceControl getSurfaceControl() { throw new RuntimeException("Stub!"); }

public boolean isZOrderedOnTop() { throw new RuntimeException("Stub!"); }

protected void onAttachedToWindow() { throw new RuntimeException("Stub!"); }

protected void onDetachedFromWindow() { throw new RuntimeException("Stub!"); }

public void onLayout(boolean changed, int l, int t, int r, int b) { throw new RuntimeException("Stub!"); }

public void setClipBounds(android.graphics.Rect clipBounds) { throw new RuntimeException("Stub!"); }

public void setSurfaceControlCallback(@android.annotation.Nullable android.widget.inline.InlineContentView.SurfaceControlCallback callback) { throw new RuntimeException("Stub!"); }

public boolean setZOrderedOnTop(boolean onTop) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface SurfaceControlCallback {

public void onCreated(@android.annotation.NonNull android.view.SurfaceControl surfaceControl);

public void onDestroyed(@android.annotation.NonNull android.view.SurfaceControl surfaceControl);
}

}

