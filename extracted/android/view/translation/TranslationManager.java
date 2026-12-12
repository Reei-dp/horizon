/*
 * Copyright (C) 2020 The Android Open Source Project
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


package android.view.translation;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TranslationManager {

TranslationManager() { throw new RuntimeException("Stub!"); }

public void addOnDeviceTranslationCapabilityUpdateListener(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.view.translation.TranslationCapability> capabilityListener) { throw new RuntimeException("Stub!"); }

public void createOnDeviceTranslator(@android.annotation.NonNull android.view.translation.TranslationContext translationContext, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.view.translation.Translator> callback) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<android.view.translation.TranslationCapability> getOnDeviceTranslationCapabilities(int sourceFormat, int targetFormat) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.PendingIntent getOnDeviceTranslationSettingsActivityIntent() { throw new RuntimeException("Stub!"); }

public void removeOnDeviceTranslationCapabilityUpdateListener(@android.annotation.NonNull java.util.function.Consumer<android.view.translation.TranslationCapability> capabilityListener) { throw new RuntimeException("Stub!"); }
}

