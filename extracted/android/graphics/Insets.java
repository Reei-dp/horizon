/*
 * Copyright (C) 2006 The Android Open Source Project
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


package android.graphics;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Insets implements android.os.Parcelable {

Insets() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Insets add(@android.annotation.NonNull android.graphics.Insets a, @android.annotation.NonNull android.graphics.Insets b) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Insets max(@android.annotation.NonNull android.graphics.Insets a, @android.annotation.NonNull android.graphics.Insets b) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Insets min(@android.annotation.NonNull android.graphics.Insets a, @android.annotation.NonNull android.graphics.Insets b) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Insets of(@android.annotation.Nullable android.graphics.Rect r) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Insets of(int left, int top, int right, int bottom) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Insets subtract(@android.annotation.NonNull android.graphics.Insets a, @android.annotation.NonNull android.graphics.Insets b) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.graphics.Insets> CREATOR;
static { CREATOR = null; }

@android.annotation.NonNull public static final android.graphics.Insets NONE;
static { NONE = null; }

public final int bottom;
{ bottom = 0; }

public final int left;
{ left = 0; }

public final int right;
{ right = 0; }

public final int top;
{ top = 0; }
}

