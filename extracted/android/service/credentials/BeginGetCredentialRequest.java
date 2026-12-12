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


package android.service.credentials;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class BeginGetCredentialRequest implements android.os.Parcelable {

BeginGetCredentialRequest() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.service.credentials.BeginGetCredentialOption> getBeginGetCredentialOptions() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.service.credentials.CallingAppInfo getCallingAppInfo() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.credentials.BeginGetCredentialRequest> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.credentials.BeginGetCredentialRequest.Builder addBeginGetCredentialOption(@android.annotation.NonNull android.service.credentials.BeginGetCredentialOption beginGetCredentialOption) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.credentials.BeginGetCredentialRequest build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.credentials.BeginGetCredentialRequest.Builder setBeginGetCredentialOptions(@android.annotation.NonNull java.util.List<android.service.credentials.BeginGetCredentialOption> getBeginCredentialOptions) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.credentials.BeginGetCredentialRequest.Builder setCallingAppInfo(@android.annotation.Nullable android.service.credentials.CallingAppInfo callingAppInfo) { throw new RuntimeException("Stub!"); }
}

}

