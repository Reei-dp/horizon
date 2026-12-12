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
public final class Light implements android.os.Parcelable {

Light() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getName() { throw new RuntimeException("Stub!"); }

public int getOrdinal() { throw new RuntimeException("Stub!"); }

public int getType() { throw new RuntimeException("Stub!"); }

public boolean hasBrightnessControl() { throw new RuntimeException("Stub!"); }

public boolean hasRgbControl() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.hardware.lights.Light> CREATOR;
static { CREATOR = null; }

public static final int LIGHT_CAPABILITY_BRIGHTNESS = 1; // 0x1

public static final int LIGHT_CAPABILITY_COLOR_RGB = 2; // 0x2

@Deprecated public static final int LIGHT_CAPABILITY_RGB = 0; // 0x0

public static final int LIGHT_TYPE_INPUT = 10001; // 0x2711

public static final int LIGHT_TYPE_KEYBOARD_BACKLIGHT = 10003; // 0x2713

public static final int LIGHT_TYPE_MICROPHONE = 8; // 0x8

public static final int LIGHT_TYPE_PLAYER_ID = 10002; // 0x2712
}

