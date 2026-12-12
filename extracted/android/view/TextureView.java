/*
 * Copyright (C) 2011 The Android Open Source Project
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
public class TextureView extends android.view.View {

public TextureView(@android.annotation.NonNull android.content.Context context) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public TextureView(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public TextureView(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs, int defStyleAttr) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public TextureView(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs, int defStyleAttr, int defStyleRes) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public void buildLayer() { throw new RuntimeException("Stub!"); }

public final void draw(android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getAccessibilityClassName() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Bitmap getBitmap() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Bitmap getBitmap(@android.annotation.NonNull android.graphics.Bitmap bitmap) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Bitmap getBitmap(int width, int height) { throw new RuntimeException("Stub!"); }

public int getLayerType() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.SurfaceTexture getSurfaceTexture() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.TextureView.SurfaceTextureListener getSurfaceTextureListener() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Matrix getTransform(@android.annotation.Nullable android.graphics.Matrix transform) { throw new RuntimeException("Stub!"); }

public boolean isAvailable() { throw new RuntimeException("Stub!"); }

public boolean isOpaque() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Canvas lockCanvas() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Canvas lockCanvas(@android.annotation.Nullable android.graphics.Rect dirty) { throw new RuntimeException("Stub!"); }

protected void onAttachedToWindow() { throw new RuntimeException("Stub!"); }

protected final void onDraw(android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

protected void onSizeChanged(int w, int h, int oldw, int oldh) { throw new RuntimeException("Stub!"); }

protected void onVisibilityChanged(android.view.View changedView, int visibility) { throw new RuntimeException("Stub!"); }

public void setBackgroundDrawable(android.graphics.drawable.Drawable background) { throw new RuntimeException("Stub!"); }

public void setForeground(android.graphics.drawable.Drawable foreground) { throw new RuntimeException("Stub!"); }

public void setLayerPaint(@android.annotation.Nullable android.graphics.Paint paint) { throw new RuntimeException("Stub!"); }

public void setLayerType(int layerType, @android.annotation.Nullable android.graphics.Paint paint) { throw new RuntimeException("Stub!"); }

public void setOpaque(boolean opaque) { throw new RuntimeException("Stub!"); }

public void setSurfaceTexture(@android.annotation.NonNull android.graphics.SurfaceTexture surfaceTexture) { throw new RuntimeException("Stub!"); }

public void setSurfaceTextureListener(@android.annotation.Nullable android.view.TextureView.SurfaceTextureListener listener) { throw new RuntimeException("Stub!"); }

public void setTransform(@android.annotation.Nullable android.graphics.Matrix transform) { throw new RuntimeException("Stub!"); }

public void unlockCanvasAndPost(@android.annotation.NonNull android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface SurfaceTextureListener {

public void onSurfaceTextureAvailable(@android.annotation.NonNull android.graphics.SurfaceTexture surface, int width, int height);

public boolean onSurfaceTextureDestroyed(@android.annotation.NonNull android.graphics.SurfaceTexture surface);

public void onSurfaceTextureSizeChanged(@android.annotation.NonNull android.graphics.SurfaceTexture surface, int width, int height);

public void onSurfaceTextureUpdated(@android.annotation.NonNull android.graphics.SurfaceTexture surface);
}

}

