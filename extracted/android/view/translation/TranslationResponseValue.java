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
public final class TranslationResponseValue implements android.os.Parcelable {

TranslationResponseValue() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.view.translation.TranslationResponseValue forError() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle getExtras() { throw new RuntimeException("Stub!"); }

public int getStatusCode() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getText() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getTransliteration() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.translation.TranslationResponseValue> CREATOR;
static { CREATOR = null; }

public static final java.lang.String EXTRA_DEFINITIONS = "android.view.translation.extra.DEFINITIONS";

public static final int STATUS_ERROR = 1; // 0x1

public static final int STATUS_SUCCESS = 0; // 0x0
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(int statusCode) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationResponseValue build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationResponseValue.Builder setExtras(@android.annotation.NonNull android.os.Bundle value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationResponseValue.Builder setText(@android.annotation.NonNull java.lang.CharSequence value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationResponseValue.Builder setTransliteration(@android.annotation.NonNull java.lang.CharSequence value) { throw new RuntimeException("Stub!"); }
}

}

