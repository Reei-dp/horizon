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


package android.hardware.lights;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class LightsRequest {

LightsRequest() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.hardware.lights.LightState> getLightStates() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.Integer> getLights() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Map<android.hardware.lights.Light,android.hardware.lights.LightState> getLightsAndStates() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.lights.LightsRequest.Builder addLight(@android.annotation.NonNull android.hardware.lights.Light light, @android.annotation.NonNull android.hardware.lights.LightState state) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.lights.LightsRequest build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.lights.LightsRequest.Builder clearLight(@android.annotation.NonNull android.hardware.lights.Light light) { throw new RuntimeException("Stub!"); }
}

}

