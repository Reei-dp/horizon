/*
 * Copyright (C) 2021 The Android Open Source Project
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
public final class DeviceStateSensorOrientationMap {

DeviceStateSensorOrientationMap() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

public int getSensorOrientation(long deviceState) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public static final long FOLDED = 4L; // 0x4L

public static final long NORMAL = 0L; // 0x0L
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.DeviceStateSensorOrientationMap.Builder addOrientationForState(long deviceState, long angle) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.DeviceStateSensorOrientationMap build() { throw new RuntimeException("Stub!"); }
}

}

