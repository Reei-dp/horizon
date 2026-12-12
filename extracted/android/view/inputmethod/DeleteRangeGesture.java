/*
 * Copyright (C) 2022 The Android Open Source Project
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
public final class DeleteRangeGesture extends android.view.inputmethod.PreviewableHandwritingGesture implements android.os.Parcelable {

DeleteRangeGesture() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.RectF getDeletionEndArea() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.RectF getDeletionStartArea() { throw new RuntimeException("Stub!"); }

public int getGranularity() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.inputmethod.DeleteRangeGesture> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.DeleteRangeGesture build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.DeleteRangeGesture.Builder setDeletionEndArea(@android.annotation.NonNull android.graphics.RectF endArea) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.DeleteRangeGesture.Builder setDeletionStartArea(@android.annotation.NonNull android.graphics.RectF startArea) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.DeleteRangeGesture.Builder setFallbackText(@android.annotation.Nullable java.lang.String fallbackText) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.DeleteRangeGesture.Builder setGranularity(int granularity) { throw new RuntimeException("Stub!"); }
}

}

