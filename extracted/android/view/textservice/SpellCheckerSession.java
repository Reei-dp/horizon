/*
 * Copyright (C) 2011 The Android Open Source Project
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


package android.view.textservice;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class SpellCheckerSession {

SpellCheckerSession() { throw new RuntimeException("Stub!"); }

public void cancel() { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

public void getSentenceSuggestions(android.view.textservice.TextInfo[] textInfos, int suggestionsLimit) { throw new RuntimeException("Stub!"); }

public android.view.textservice.SpellCheckerInfo getSpellChecker() { throw new RuntimeException("Stub!"); }

@Deprecated
public void getSuggestions(android.view.textservice.TextInfo textInfo, int suggestionsLimit) { throw new RuntimeException("Stub!"); }

@Deprecated
public void getSuggestions(android.view.textservice.TextInfo[] textInfos, int suggestionsLimit, boolean sequentialWords) { throw new RuntimeException("Stub!"); }

public boolean isSessionDisconnected() { throw new RuntimeException("Stub!"); }

public static final java.lang.String SERVICE_META_DATA = "android.view.textservice.scs";
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface SpellCheckerSessionListener {

public void onGetSentenceSuggestions(android.view.textservice.SentenceSuggestionsInfo[] results);

public void onGetSuggestions(android.view.textservice.SuggestionsInfo[] results);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class SpellCheckerSessionParams {

SpellCheckerSessionParams() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle getExtras() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.util.Locale getLocale() { throw new RuntimeException("Stub!"); }

public int getSupportedAttributes() { throw new RuntimeException("Stub!"); }

public boolean shouldReferToSpellCheckerLanguageSettings() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.textservice.SpellCheckerSession.SpellCheckerSessionParams build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.textservice.SpellCheckerSession.SpellCheckerSessionParams.Builder setExtras(@android.annotation.NonNull android.os.Bundle extras) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.textservice.SpellCheckerSession.SpellCheckerSessionParams.Builder setLocale(@android.annotation.Nullable java.util.Locale locale) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.textservice.SpellCheckerSession.SpellCheckerSessionParams.Builder setShouldReferToSpellCheckerLanguageSettings(boolean shouldReferToSpellCheckerLanguageSettings) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.textservice.SpellCheckerSession.SpellCheckerSessionParams.Builder setSupportedAttributes(int supportedAttributes) { throw new RuntimeException("Stub!"); }
}

}

}

