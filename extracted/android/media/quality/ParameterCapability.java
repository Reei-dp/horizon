/*
 * Copyright (C) 2024 The Android Open Source Project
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


package android.media.quality;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ParameterCapability implements android.os.Parcelable {

ParameterCapability() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle getCapabilities() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getParameterName() { throw new RuntimeException("Stub!"); }

public int getParameterType() { throw new RuntimeException("Stub!"); }

public boolean isSupported() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final java.lang.String CAPABILITY_DEFAULT = "default";

public static final java.lang.String CAPABILITY_ENUM = "enum";

public static final java.lang.String CAPABILITY_MAX = "max";

public static final java.lang.String CAPABILITY_MIN = "min";

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.quality.ParameterCapability> CREATOR;
static { CREATOR = null; }

public static final int TYPE_DOUBLE = 3; // 0x3

public static final int TYPE_INT = 1; // 0x1

public static final int TYPE_LONG = 2; // 0x2

public static final int TYPE_NONE = 0; // 0x0

public static final int TYPE_STRING = 4; // 0x4
}

