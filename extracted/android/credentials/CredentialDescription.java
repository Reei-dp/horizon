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
public final class CredentialDescription implements android.os.Parcelable {

public CredentialDescription(@android.annotation.NonNull java.lang.String type, @android.annotation.NonNull java.util.Set<java.lang.String> supportedElementKeys, @android.annotation.NonNull java.util.List<android.service.credentials.CredentialEntry> credentialEntries) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.service.credentials.CredentialEntry> getCredentialEntries() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> getSupportedElementKeys() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getType() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.credentials.CredentialDescription> CREATOR;
static { CREATOR = null; }
}

