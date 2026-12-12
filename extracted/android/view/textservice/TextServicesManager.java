/*
 * Copyright (C) 2011 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */


package android.view.textservice;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TextServicesManager {

TextServicesManager() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.textservice.SpellCheckerInfo getCurrentSpellCheckerInfo() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.view.textservice.SpellCheckerInfo> getEnabledSpellCheckerInfos() { throw new RuntimeException("Stub!"); }

public boolean isSpellCheckerEnabled() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.textservice.SpellCheckerSession newSpellCheckerSession(@android.annotation.Nullable android.os.Bundle bundle, @android.annotation.Nullable java.util.Locale locale, @android.annotation.NonNull android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener listener, boolean referToSpellCheckerLanguageSettings) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.textservice.SpellCheckerSession newSpellCheckerSession(@android.annotation.NonNull android.view.textservice.SpellCheckerSession.SpellCheckerSessionParams params, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.view.textservice.SpellCheckerSession.SpellCheckerSessionListener listener) { throw new RuntimeException("Stub!"); }
}

