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
public class RectF implements android.os.Parcelable {

public RectF() { throw new RuntimeException("Stub!"); }

public RectF(@android.annotation.Nullable android.graphics.Rect r) { throw new RuntimeException("Stub!"); }

public RectF(@android.annotation.Nullable android.graphics.RectF r) { throw new RuntimeException("Stub!"); }

public RectF(float left, float top, float right, float bottom) { throw new RuntimeException("Stub!"); }

public final float centerX() { throw new RuntimeException("Stub!"); }

public final float centerY() { throw new RuntimeException("Stub!"); }

public boolean contains(@android.annotation.NonNull android.graphics.RectF r) { throw new RuntimeException("Stub!"); }

public boolean contains(float x, float y) { throw new RuntimeException("Stub!"); }

public boolean contains(float left, float top, float right, float bottom) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public final float height() { throw new RuntimeException("Stub!"); }

public void inset(float dx, float dy) { throw new RuntimeException("Stub!"); }

public boolean intersect(@android.annotation.NonNull android.graphics.RectF r) { throw new RuntimeException("Stub!"); }

public boolean intersect(float left, float top, float right, float bottom) { throw new RuntimeException("Stub!"); }

public static boolean intersects(@android.annotation.NonNull android.graphics.RectF a, @android.annotation.NonNull android.graphics.RectF b) { throw new RuntimeException("Stub!"); }

public boolean intersects(float left, float top, float right, float bottom) { throw new RuntimeException("Stub!"); }

public final boolean isEmpty() { throw new RuntimeException("Stub!"); }

public void offset(float dx, float dy) { throw new RuntimeException("Stub!"); }

public void offsetTo(float newLeft, float newTop) { throw new RuntimeException("Stub!"); }

public void readFromParcel(@android.annotation.NonNull android.os.Parcel in) { throw new RuntimeException("Stub!"); }

public void round(@android.annotation.NonNull android.graphics.Rect dst) { throw new RuntimeException("Stub!"); }

public void roundOut(@android.annotation.NonNull android.graphics.Rect dst) { throw new RuntimeException("Stub!"); }

public void set(@android.annotation.NonNull android.graphics.Rect src) { throw new RuntimeException("Stub!"); }

public void set(@android.annotation.NonNull android.graphics.RectF src) { throw new RuntimeException("Stub!"); }

public void set(float left, float top, float right, float bottom) { throw new RuntimeException("Stub!"); }

public void setEmpty() { throw new RuntimeException("Stub!"); }

public boolean setIntersect(@android.annotation.NonNull android.graphics.RectF a, @android.annotation.NonNull android.graphics.RectF b) { throw new RuntimeException("Stub!"); }

public void sort() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String toShortString() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void union(@android.annotation.NonNull android.graphics.RectF r) { throw new RuntimeException("Stub!"); }

public void union(float x, float y) { throw new RuntimeException("Stub!"); }

public void union(float left, float top, float right, float bottom) { throw new RuntimeException("Stub!"); }

public final float width() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.graphics.RectF> CREATOR;
static { CREATOR = null; }

public float bottom;

public float left;

public float right;

public float top;
}

