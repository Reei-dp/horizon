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
public final class CredentialEntry implements android.os.Parcelable {

public CredentialEntry(@android.annotation.NonNull android.service.credentials.BeginGetCredentialOption beginGetCredentialOption, @android.annotation.NonNull android.app.slice.Slice slice) { throw new RuntimeException("Stub!"); }

public CredentialEntry(@android.annotation.NonNull java.lang.String type, @android.annotation.NonNull android.app.slice.Slice slice) { throw new RuntimeException("Stub!"); }

public CredentialEntry(@android.annotation.NonNull java.lang.String beginGetCredentialOptionId, @android.annotation.NonNull java.lang.String type, @android.annotation.NonNull android.app.slice.Slice slice) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getBeginGetCredentialOptionId() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.slice.Slice getSlice() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getType() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.credentials.CredentialEntry> CREATOR;
static { CREATOR = null; }
}

