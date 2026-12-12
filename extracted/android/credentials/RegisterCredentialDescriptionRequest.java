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


package android.credentials;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class RegisterCredentialDescriptionRequest implements android.os.Parcelable {

public RegisterCredentialDescriptionRequest(@android.annotation.NonNull android.credentials.CredentialDescription credentialDescription) { throw new RuntimeException("Stub!"); }

public RegisterCredentialDescriptionRequest(@android.annotation.NonNull java.util.Set<android.credentials.CredentialDescription> credentialDescriptions) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<android.credentials.CredentialDescription> getCredentialDescriptions() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.credentials.RegisterCredentialDescriptionRequest> CREATOR;
static { CREATOR = null; }
}

