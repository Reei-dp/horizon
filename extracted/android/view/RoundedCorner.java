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


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class RoundedCorner implements android.os.Parcelable {

public RoundedCorner(int position, int radius, int centerX, int centerY) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Point getCenter() { throw new RuntimeException("Stub!"); }

public int getPosition() { throw new RuntimeException("Stub!"); }

public int getRadius() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.RoundedCorner> CREATOR;
static { CREATOR = null; }

public static final int POSITION_BOTTOM_LEFT = 3; // 0x3

public static final int POSITION_BOTTOM_RIGHT = 2; // 0x2

public static final int POSITION_TOP_LEFT = 0; // 0x0

public static final int POSITION_TOP_RIGHT = 1; // 0x1
}

