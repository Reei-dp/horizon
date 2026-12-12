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


package android.speech;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class RecognitionSupport implements android.os.Parcelable {

RecognitionSupport() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getInstalledOnDeviceLanguages() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getOnlineLanguages() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getPendingOnDeviceLanguages() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getSupportedOnDeviceLanguages() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.speech.RecognitionSupport> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport.Builder addInstalledOnDeviceLanguage(@android.annotation.NonNull java.lang.String value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport.Builder addOnlineLanguage(@android.annotation.NonNull java.lang.String value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport.Builder addPendingOnDeviceLanguage(@android.annotation.NonNull java.lang.String value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport.Builder addSupportedOnDeviceLanguage(@android.annotation.NonNull java.lang.String value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport.Builder setInstalledOnDeviceLanguages(@android.annotation.NonNull java.util.List<java.lang.String> value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport.Builder setOnlineLanguages(@android.annotation.NonNull java.util.List<java.lang.String> value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport.Builder setPendingOnDeviceLanguages(@android.annotation.NonNull java.util.List<java.lang.String> value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.speech.RecognitionSupport.Builder setSupportedOnDeviceLanguages(@android.annotation.NonNull java.util.List<java.lang.String> value) { throw new RuntimeException("Stub!"); }
}

}

