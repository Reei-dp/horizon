/*
 * Copyright (C) 2020 The Android Open Source Project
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
public final class TranslationRequest implements android.os.Parcelable {

TranslationRequest() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getFlags() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.view.translation.TranslationRequestValue> getTranslationRequestValues() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.view.translation.ViewTranslationRequest> getViewTranslationRequests() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.translation.TranslationRequest> CREATOR;
static { CREATOR = null; }

public static final int FLAG_DICTIONARY_RESULT = 2; // 0x2

public static final int FLAG_PARTIAL_RESPONSES = 8; // 0x8

public static final int FLAG_TRANSLATION_RESULT = 1; // 0x1

public static final int FLAG_TRANSLITERATION_RESULT = 4; // 0x4
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationRequest build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationRequest.Builder setFlags(int value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationRequest.Builder setTranslationRequestValues(@android.annotation.NonNull java.util.List<android.view.translation.TranslationRequestValue> value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationRequest.Builder setViewTranslationRequests(@android.annotation.NonNull java.util.List<android.view.translation.ViewTranslationRequest> value) { throw new RuntimeException("Stub!"); }
}

}

