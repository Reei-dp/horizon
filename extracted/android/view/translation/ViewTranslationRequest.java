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


package android.view.translation;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ViewTranslationRequest implements android.os.Parcelable {

ViewTranslationRequest() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.autofill.AutofillId getAutofillId() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> getKeys() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationRequestValue getValue(@android.annotation.NonNull java.lang.String key) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.translation.ViewTranslationRequest> CREATOR;
static { CREATOR = null; }

public static final java.lang.String ID_TEXT = "android:text";
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.view.autofill.AutofillId autofillId) { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull android.view.autofill.AutofillId autofillId, long virtualChildId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.ViewTranslationRequest build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.ViewTranslationRequest.Builder setValue(@android.annotation.NonNull java.lang.String key, @android.annotation.NonNull android.view.translation.TranslationRequestValue value) { throw new RuntimeException("Stub!"); }
}

}

