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
public final class SetValueRequest implements android.os.Parcelable {

SetValueRequest() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getPreferenceKey() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.settings.preferences.SettingsPreferenceValue getPreferenceValue() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getScreenKey() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.settings.preferences.SetValueRequest> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull java.lang.String screenKey, @android.annotation.NonNull java.lang.String preferenceKey, @android.annotation.NonNull android.service.settings.preferences.SettingsPreferenceValue value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.settings.preferences.SetValueRequest build() { throw new RuntimeException("Stub!"); }
}

}

