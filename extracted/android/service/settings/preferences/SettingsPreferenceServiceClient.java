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
public class SettingsPreferenceServiceClient implements java.lang.AutoCloseable {

public SettingsPreferenceServiceClient(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull java.util.concurrent.Executor callbackExecutor, @android.annotation.NonNull android.os.OutcomeReceiver<android.service.settings.preferences.SettingsPreferenceServiceClient,java.lang.Exception> clientReadyCallback) { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

public void getAllPreferenceMetadata(@android.annotation.NonNull android.service.settings.preferences.MetadataRequest request, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.service.settings.preferences.MetadataResult,java.lang.Exception> receiver) { throw new RuntimeException("Stub!"); }

public void getPreferenceValue(@android.annotation.NonNull android.service.settings.preferences.GetValueRequest request, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.service.settings.preferences.GetValueResult,java.lang.Exception> receiver) { throw new RuntimeException("Stub!"); }

public void setPreferenceValue(@android.annotation.NonNull android.service.settings.preferences.SetValueRequest request, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.service.settings.preferences.SetValueResult,java.lang.Exception> receiver) { throw new RuntimeException("Stub!"); }
}

