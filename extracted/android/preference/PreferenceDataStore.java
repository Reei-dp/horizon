/*
 * Copyright (C) 2016 The Android Open Source Project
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
 * limitations under the License
 */


package android.preference;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public interface PreferenceDataStore {

@Deprecated
public default boolean getBoolean(java.lang.String key, boolean defValue) { throw new RuntimeException("Stub!"); }

@Deprecated
public default float getFloat(java.lang.String key, float defValue) { throw new RuntimeException("Stub!"); }

@Deprecated
public default int getInt(java.lang.String key, int defValue) { throw new RuntimeException("Stub!"); }

@Deprecated
public default long getLong(java.lang.String key, long defValue) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public default java.lang.String getString(java.lang.String key, @android.annotation.Nullable java.lang.String defValue) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public default java.util.Set<java.lang.String> getStringSet(java.lang.String key, @android.annotation.Nullable java.util.Set<java.lang.String> defValues) { throw new RuntimeException("Stub!"); }

@Deprecated
public default void putBoolean(java.lang.String key, boolean value) { throw new RuntimeException("Stub!"); }

@Deprecated
public default void putFloat(java.lang.String key, float value) { throw new RuntimeException("Stub!"); }

@Deprecated
public default void putInt(java.lang.String key, int value) { throw new RuntimeException("Stub!"); }

@Deprecated
public default void putLong(java.lang.String key, long value) { throw new RuntimeException("Stub!"); }

@Deprecated
public default void putString(java.lang.String key, @android.annotation.Nullable java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public default void putStringSet(java.lang.String key, @android.annotation.Nullable java.util.Set<java.lang.String> values) { throw new RuntimeException("Stub!"); }
}

