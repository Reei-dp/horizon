/*
 * Copyright (C) 2018 The Android Open Source Project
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


package android.hardware;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class SensorPrivacyManager {

SensorPrivacyManager() { throw new RuntimeException("Stub!"); }

public boolean supportsSensorToggle(int sensor) { throw new RuntimeException("Stub!"); }

public boolean supportsSensorToggle(int toggleType, int sensor) { throw new RuntimeException("Stub!"); }

public static final int TOGGLE_TYPE_HARDWARE = 2; // 0x2

public static final int TOGGLE_TYPE_SOFTWARE = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Sensors {

Sensors() { throw new RuntimeException("Stub!"); }

public static final int CAMERA = 2; // 0x2

public static final int MICROPHONE = 1; // 0x1
}

}

