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
public final class InsertModeGesture extends android.view.inputmethod.HandwritingGesture implements android.os.Parcelable {

InsertModeGesture() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.CancellationSignal getCancellationSignal() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.PointF getInsertionPoint() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.inputmethod.InsertModeGesture> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.InsertModeGesture build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.InsertModeGesture.Builder setCancellationSignal(@android.annotation.NonNull android.os.CancellationSignal cancellationSignal) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.InsertModeGesture.Builder setFallbackText(@android.annotation.Nullable java.lang.String fallbackText) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.inputmethod.InsertModeGesture.Builder setInsertionPoint(@android.annotation.NonNull android.graphics.PointF point) { throw new RuntimeException("Stub!"); }
}

}

