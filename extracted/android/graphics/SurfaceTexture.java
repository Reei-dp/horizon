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


package android.graphics;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class SurfaceTexture {

public SurfaceTexture(boolean singleBufferMode) { throw new RuntimeException("Stub!"); }

public SurfaceTexture(int texName) { throw new RuntimeException("Stub!"); }

public SurfaceTexture(int texName, boolean singleBufferMode) { throw new RuntimeException("Stub!"); }

public void attachToGLContext(int texName) { throw new RuntimeException("Stub!"); }

public void detachFromGLContext() { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

public int getDataSpace() { throw new RuntimeException("Stub!"); }

public long getTimestamp() { throw new RuntimeException("Stub!"); }

public void getTransformMatrix(float[] mtx) { throw new RuntimeException("Stub!"); }

public boolean isReleased() { throw new RuntimeException("Stub!"); }

public void release() { throw new RuntimeException("Stub!"); }

public void releaseTexImage() { throw new RuntimeException("Stub!"); }

public void setDefaultBufferSize(int width, int height) { throw new RuntimeException("Stub!"); }

public void setOnFrameAvailableListener(@android.annotation.Nullable android.graphics.SurfaceTexture.OnFrameAvailableListener listener) { throw new RuntimeException("Stub!"); }

public void setOnFrameAvailableListener(@android.annotation.Nullable android.graphics.SurfaceTexture.OnFrameAvailableListener listener, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void updateTexImage() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnFrameAvailableListener {

public void onFrameAvailable(android.graphics.SurfaceTexture surfaceTexture);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class OutOfResourcesException extends java.lang.Exception {

@Deprecated
public OutOfResourcesException() { throw new RuntimeException("Stub!"); }

@Deprecated
public OutOfResourcesException(java.lang.String name) { throw new RuntimeException("Stub!"); }
}

}

