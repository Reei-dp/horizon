/*
 * Copyright (C) 2023 The Android Open Source Project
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


package android.text.style;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class LineBreakConfigSpan implements android.text.ParcelableSpan {

public LineBreakConfigSpan(@android.annotation.NonNull android.graphics.text.LineBreakConfig lineBreakConfig) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.text.style.LineBreakConfigSpan createNoBreakSpan() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.text.style.LineBreakConfigSpan createNoHyphenationSpan() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.text.LineBreakConfig getLineBreakConfig() { throw new RuntimeException("Stub!"); }

public int getSpanTypeId() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.text.style.LineBreakConfigSpan> CREATOR;
static { CREATOR = null; }
}

