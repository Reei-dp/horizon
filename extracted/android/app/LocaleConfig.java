/*
 * Copyright (C) 2021 The Android Open Source Project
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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class LocaleConfig implements android.os.Parcelable {

public LocaleConfig(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

public LocaleConfig(@android.annotation.NonNull android.os.LocaleList locales) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.app.LocaleConfig fromContextIgnoringOverride(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.util.Locale getDefaultLocale() { throw new RuntimeException("Stub!"); }

public int getStatus() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.LocaleList getSupportedLocales() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.LocaleConfig> CREATOR;
static { CREATOR = null; }

public static final int STATUS_NOT_SPECIFIED = 1; // 0x1

public static final int STATUS_PARSING_FAILED = 2; // 0x2

public static final int STATUS_SUCCESS = 0; // 0x0

public static final java.lang.String TAG_LOCALE = "locale";

public static final java.lang.String TAG_LOCALE_CONFIG = "locale-config";
}

