/*
 * Copyright (C) 2019 The Android Open Source Project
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
public class SurfaceControlViewHost {

public SurfaceControlViewHost(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.view.Display display, @android.annotation.Nullable android.os.IBinder hostToken) { throw new RuntimeException("Stub!"); }

public SurfaceControlViewHost(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.view.Display display, @android.annotation.Nullable android.window.InputTransferToken hostInputTransferToken) { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.SurfaceControlViewHost.SurfacePackage getSurfacePackage() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.View getView() { throw new RuntimeException("Stub!"); }

public void relayout(int width, int height) { throw new RuntimeException("Stub!"); }

public void release() { throw new RuntimeException("Stub!"); }

public void setView(@android.annotation.NonNull android.view.View view, int width, int height) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean transferTouchGestureToHost() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class SurfacePackage implements android.os.Parcelable {

public SurfacePackage(@android.annotation.NonNull android.view.SurfaceControlViewHost.SurfacePackage other) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.window.InputTransferToken getInputTransferToken() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.SurfaceControl getSurfaceControl() { throw new RuntimeException("Stub!"); }

public void notifyConfigurationChanged(@android.annotation.NonNull android.content.res.Configuration c) { throw new RuntimeException("Stub!"); }

public void notifyDetachedFromWindow() { throw new RuntimeException("Stub!"); }

public void release() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.SurfaceControlViewHost.SurfacePackage> CREATOR;
static { CREATOR = null; }
}

}

