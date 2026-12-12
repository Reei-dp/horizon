/*
 * Copyright 2022 The Android Open Source Project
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


package android.credentials;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class GetCredentialRequest implements android.os.Parcelable {

GetCredentialRequest() { throw new RuntimeException("Stub!"); }

public boolean alwaysSendAppInfoToProvider() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.credentials.CredentialOption> getCredentialOptions() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle getData() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getOrigin() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.credentials.GetCredentialRequest> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.os.Bundle data) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.credentials.GetCredentialRequest.Builder addCredentialOption(@android.annotation.NonNull android.credentials.CredentialOption credentialOption) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.credentials.GetCredentialRequest build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.credentials.GetCredentialRequest.Builder setAlwaysSendAppInfoToProvider(boolean value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.credentials.GetCredentialRequest.Builder setCredentialOptions(@android.annotation.NonNull java.util.List<android.credentials.CredentialOption> credentialOptions) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.credentials.GetCredentialRequest.Builder setOrigin(@android.annotation.NonNull java.lang.String origin) { throw new RuntimeException("Stub!"); }
}

}

