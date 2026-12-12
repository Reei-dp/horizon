/**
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
public final class LightState implements android.os.Parcelable {

LightState() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getColor() { throw new RuntimeException("Stub!"); }

public int getPlayerId() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.hardware.lights.LightState> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.lights.LightState build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.lights.LightState.Builder setColor(int color) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.lights.LightState.Builder setPlayerId(int playerId) { throw new RuntimeException("Stub!"); }
}

}

