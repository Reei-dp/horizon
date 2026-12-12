/*
 * Copyright (C) 2007 The Android Open Source Project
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
public class Surface implements android.os.Parcelable {

public Surface(android.graphics.SurfaceTexture surfaceTexture) { throw new RuntimeException("Stub!"); }

public Surface(@android.annotation.NonNull android.view.SurfaceControl from) { throw new RuntimeException("Stub!"); }

public void clearFrameRate() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

public boolean isValid() { throw new RuntimeException("Stub!"); }

public android.graphics.Canvas lockCanvas(android.graphics.Rect inOutDirty) throws java.lang.IllegalArgumentException, android.view.Surface.OutOfResourcesException { throw new RuntimeException("Stub!"); }

public android.graphics.Canvas lockHardwareCanvas() { throw new RuntimeException("Stub!"); }

public void readFromParcel(android.os.Parcel source) { throw new RuntimeException("Stub!"); }

public void release() { throw new RuntimeException("Stub!"); }

public void setFrameRate(float frameRate, int compatibility) { throw new RuntimeException("Stub!"); }

public void setFrameRate(float frameRate, int compatibility, int changeFrameRateStrategy) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated
public void unlockCanvas(android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

public void unlockCanvasAndPost(android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final int CHANGE_FRAME_RATE_ALWAYS = 1; // 0x1

public static final int CHANGE_FRAME_RATE_ONLY_IF_SEAMLESS = 0; // 0x0

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.Surface> CREATOR;
static { CREATOR = null; }

public static final int FRAME_RATE_COMPATIBILITY_AT_LEAST = 2; // 0x2

public static final int FRAME_RATE_COMPATIBILITY_DEFAULT = 0; // 0x0

public static final int FRAME_RATE_COMPATIBILITY_FIXED_SOURCE = 1; // 0x1

public static final int ROTATION_0 = 0; // 0x0

public static final int ROTATION_180 = 2; // 0x2

public static final int ROTATION_270 = 3; // 0x3

public static final int ROTATION_90 = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class OutOfResourcesException extends java.lang.RuntimeException {

public OutOfResourcesException() { throw new RuntimeException("Stub!"); }

public OutOfResourcesException(java.lang.String name) { throw new RuntimeException("Stub!"); }
}

}

