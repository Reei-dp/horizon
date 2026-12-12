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



package android.hardware.camera2.params;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class SessionConfiguration implements android.os.Parcelable {

public SessionConfiguration(int sessionType, @android.annotation.NonNull java.util.List<android.hardware.camera2.params.OutputConfiguration> outputs) { throw new RuntimeException("Stub!"); }

public SessionConfiguration(int sessionType, @android.annotation.NonNull java.util.List<android.hardware.camera2.params.OutputConfiguration> outputs, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.hardware.camera2.CameraCaptureSession.StateCallback cb) { throw new RuntimeException("Stub!"); }

public void clearColorSpace() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.ColorSpace getColorSpace() { throw new RuntimeException("Stub!"); }

public java.util.concurrent.Executor getExecutor() { throw new RuntimeException("Stub!"); }

public android.hardware.camera2.params.InputConfiguration getInputConfiguration() { throw new RuntimeException("Stub!"); }

public java.util.List<android.hardware.camera2.params.OutputConfiguration> getOutputConfigurations() { throw new RuntimeException("Stub!"); }

public android.hardware.camera2.CaptureRequest getSessionParameters() { throw new RuntimeException("Stub!"); }

public int getSessionType() { throw new RuntimeException("Stub!"); }

public android.hardware.camera2.CameraCaptureSession.StateCallback getStateCallback() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public void setColorSpace(@android.annotation.NonNull android.graphics.ColorSpace.Named colorSpace) { throw new RuntimeException("Stub!"); }

public void setInputConfiguration(@android.annotation.NonNull android.hardware.camera2.params.InputConfiguration input) { throw new RuntimeException("Stub!"); }

public void setSessionParameters(android.hardware.camera2.CaptureRequest params) { throw new RuntimeException("Stub!"); }

public void setStateCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.hardware.camera2.CameraCaptureSession.StateCallback cb) { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.hardware.camera2.params.SessionConfiguration> CREATOR;
static { CREATOR = null; }

public static final int SESSION_HIGH_SPEED = 1; // 0x1

public static final int SESSION_REGULAR = 0; // 0x0
}

