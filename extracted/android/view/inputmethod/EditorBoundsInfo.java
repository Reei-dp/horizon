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


package android.view.inputmethod;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class EditorBoundsInfo implements android.os.Parcelable {

EditorBoundsInfo() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.RectF getEditorBounds() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.RectF getHandwritingBounds() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.inputmethod.EditorBoundsInfo> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.EditorBoundsInfo build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.EditorBoundsInfo.Builder setEditorBounds(@android.annotation.Nullable android.graphics.RectF bounds) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.EditorBoundsInfo.Builder setHandwritingBounds(@android.annotation.Nullable android.graphics.RectF bounds) { throw new RuntimeException("Stub!"); }
}

}

