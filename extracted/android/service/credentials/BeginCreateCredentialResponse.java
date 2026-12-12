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
public final class BeginCreateCredentialResponse implements android.os.Parcelable {

public BeginCreateCredentialResponse() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.service.credentials.CreateEntry> getCreateEntries() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.service.credentials.RemoteEntry getRemoteCreateEntry() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.credentials.BeginCreateCredentialResponse> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.credentials.BeginCreateCredentialResponse.Builder addCreateEntry(@android.annotation.NonNull android.service.credentials.CreateEntry createEntry) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.credentials.BeginCreateCredentialResponse build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.credentials.BeginCreateCredentialResponse.Builder setCreateEntries(@android.annotation.NonNull java.util.List<android.service.credentials.CreateEntry> createEntries) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.credentials.BeginCreateCredentialResponse.Builder setRemoteCreateEntry(@android.annotation.Nullable android.service.credentials.RemoteEntry remoteCreateEntry) { throw new RuntimeException("Stub!"); }
}

}

