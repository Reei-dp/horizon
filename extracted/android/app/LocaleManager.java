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
public class LocaleManager {

LocaleManager() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.LocaleList getApplicationLocales() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.LocaleList getApplicationLocales(@android.annotation.NonNull java.lang.String appPackageName) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.LocaleConfig getOverrideLocaleConfig() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.LocaleList getSystemLocales() { throw new RuntimeException("Stub!"); }

public void setApplicationLocales(@android.annotation.NonNull android.os.LocaleList locales) { throw new RuntimeException("Stub!"); }

public void setOverrideLocaleConfig(@android.annotation.Nullable android.app.LocaleConfig localeConfig) { throw new RuntimeException("Stub!"); }
}

