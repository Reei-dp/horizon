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

package android.hardware.camera2.params;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ExtensionSessionConfiguration {

public ExtensionSessionConfiguration(int extension, @android.annotation.NonNull java.util.List<android.hardware.camera2.params.OutputConfiguration> outputs, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.hardware.camera2.CameraExtensionSession.StateCallback listener) { throw new RuntimeException("Stub!"); }

public void clearColorSpace() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.ColorSpace getColorSpace() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.concurrent.Executor getExecutor() { throw new RuntimeException("Stub!"); }

public int getExtension() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.hardware.camera2.params.OutputConfiguration> getOutputConfigurations() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.hardware.camera2.params.OutputConfiguration getPostviewOutputConfiguration() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.CameraExtensionSession.StateCallback getStateCallback() { throw new RuntimeException("Stub!"); }

public void setColorSpace(@android.annotation.NonNull android.graphics.ColorSpace.Named colorSpace) { throw new RuntimeException("Stub!"); }

public void setPostviewOutputConfiguration(@android.annotation.Nullable android.hardware.camera2.params.OutputConfiguration postviewOutput) { throw new RuntimeException("Stub!"); }
}

