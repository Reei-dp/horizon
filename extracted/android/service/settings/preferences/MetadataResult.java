/*
 * Copyright (C) 2024 The Android Open Source Project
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

package android.service.settings.preferences;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class MetadataResult implements android.os.Parcelable {

MetadataResult() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.service.settings.preferences.SettingsPreferenceMetadata> getMetadataList() { throw new RuntimeException("Stub!"); }

public int getResultCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.settings.preferences.MetadataResult> CREATOR;
static { CREATOR = null; }

public static final int RESULT_INTERNAL_ERROR = 2; // 0x2

public static final int RESULT_OK = 0; // 0x0

public static final int RESULT_UNSUPPORTED = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(int resultCode) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.settings.preferences.MetadataResult build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.settings.preferences.MetadataResult.Builder setMetadataList(@android.annotation.NonNull java.util.List<android.service.settings.preferences.SettingsPreferenceMetadata> metadataList) { throw new RuntimeException("Stub!"); }
}

}

