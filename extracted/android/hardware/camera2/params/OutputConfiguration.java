/*
 * Copyright (C) 2015 The Android Open Source Project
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
public final class OutputConfiguration implements android.os.Parcelable {

public <T> OutputConfiguration(@android.annotation.NonNull android.util.Size surfaceSize, @android.annotation.NonNull java.lang.Class<T> klass) { throw new RuntimeException("Stub!"); }

public OutputConfiguration(@android.annotation.NonNull android.view.Surface surface) { throw new RuntimeException("Stub!"); }

public OutputConfiguration(int format, @android.annotation.NonNull android.util.Size surfaceSize) { throw new RuntimeException("Stub!"); }

public OutputConfiguration(int format, @android.annotation.NonNull android.util.Size surfaceSize, long usage) { throw new RuntimeException("Stub!"); }

public OutputConfiguration(int surfaceGroupId, @android.annotation.NonNull android.view.Surface surface) { throw new RuntimeException("Stub!"); }

public OutputConfiguration(int surfaceGroupId, int format, @android.annotation.NonNull android.util.Size surfaceSize) { throw new RuntimeException("Stub!"); }

public OutputConfiguration(int surfaceGroupId, int format, @android.annotation.NonNull android.util.Size surfaceSize, long usage) { throw new RuntimeException("Stub!"); }

public void addSensorPixelModeUsed(int sensorPixelModeUsed) { throw new RuntimeException("Stub!"); }

public void addSurface(@android.annotation.NonNull android.view.Surface surface) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static java.util.Collection<android.hardware.camera2.params.OutputConfiguration> createInstancesForMultiResolutionOutput(@android.annotation.NonNull android.hardware.camera2.MultiResolutionImageReader multiResolutionImageReader) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static java.util.List<android.hardware.camera2.params.OutputConfiguration> createInstancesForMultiResolutionOutput(@android.annotation.NonNull java.util.Collection<android.hardware.camera2.params.MultiResolutionStreamInfo> streams, int format) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public void enableSurfaceSharing() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

public long getDynamicRangeProfile() { throw new RuntimeException("Stub!"); }

public int getMaxSharedSurfaceCount() { throw new RuntimeException("Stub!"); }

public int getMirrorMode() { throw new RuntimeException("Stub!"); }

public int getMirrorMode(@android.annotation.NonNull android.view.Surface surface) { throw new RuntimeException("Stub!"); }

public long getStreamUseCase() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.Surface getSurface() { throw new RuntimeException("Stub!"); }

public int getSurfaceGroupId() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.view.Surface> getSurfaces() { throw new RuntimeException("Stub!"); }

public int getTimestampBase() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isReadoutTimestampEnabled() { throw new RuntimeException("Stub!"); }

public void removeSensorPixelModeUsed(int sensorPixelModeUsed) { throw new RuntimeException("Stub!"); }

public void removeSurface(@android.annotation.NonNull android.view.Surface surface) { throw new RuntimeException("Stub!"); }

public void setDynamicRangeProfile(long profile) { throw new RuntimeException("Stub!"); }

public void setMirrorMode(@android.annotation.NonNull android.view.Surface surface, int mirrorMode) { throw new RuntimeException("Stub!"); }

public void setMirrorMode(int mirrorMode) { throw new RuntimeException("Stub!"); }

public void setPhysicalCameraId(@android.annotation.Nullable java.lang.String physicalCameraId) { throw new RuntimeException("Stub!"); }

public void setReadoutTimestampEnabled(boolean on) { throw new RuntimeException("Stub!"); }

public void setStreamUseCase(long streamUseCase) { throw new RuntimeException("Stub!"); }

public static void setSurfacesForMultiResolutionOutput(@android.annotation.NonNull java.util.Collection<android.hardware.camera2.params.OutputConfiguration> outputConfigurations, @android.annotation.NonNull android.hardware.camera2.MultiResolutionImageReader multiResolutionImageReader) { throw new RuntimeException("Stub!"); }

public void setTimestampBase(int timestampBase) { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.hardware.camera2.params.OutputConfiguration> CREATOR;
static { CREATOR = null; }

public static final int MIRROR_MODE_AUTO = 0; // 0x0

public static final int MIRROR_MODE_H = 2; // 0x2

public static final int MIRROR_MODE_NONE = 1; // 0x1

public static final int MIRROR_MODE_V = 3; // 0x3

public static final int SURFACE_GROUP_ID_NONE = -1; // 0xffffffff

public static final int TIMESTAMP_BASE_CHOREOGRAPHER_SYNCED = 4; // 0x4

public static final int TIMESTAMP_BASE_DEFAULT = 0; // 0x0

public static final int TIMESTAMP_BASE_MONOTONIC = 2; // 0x2

public static final int TIMESTAMP_BASE_REALTIME = 3; // 0x3

public static final int TIMESTAMP_BASE_SENSOR = 1; // 0x1
}

