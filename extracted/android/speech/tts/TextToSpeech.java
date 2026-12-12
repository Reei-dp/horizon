/*
 * Copyright (C) 2009 The Android Open Source Project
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

package android.speech.tts;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class TextToSpeech {

public TextToSpeech(android.content.Context context, android.speech.tts.TextToSpeech.OnInitListener listener) { throw new RuntimeException("Stub!"); }

public TextToSpeech(android.content.Context context, android.speech.tts.TextToSpeech.OnInitListener listener, java.lang.String engine) { throw new RuntimeException("Stub!"); }

public int addEarcon(@android.annotation.NonNull java.lang.String earcon, @android.annotation.NonNull android.net.Uri uri) { throw new RuntimeException("Stub!"); }

public int addEarcon(java.lang.String earcon, java.io.File file) { throw new RuntimeException("Stub!"); }

@Deprecated
public int addEarcon(java.lang.String earcon, java.lang.String filename) { throw new RuntimeException("Stub!"); }

public int addEarcon(java.lang.String earcon, java.lang.String packagename, int resourceId) { throw new RuntimeException("Stub!"); }

public int addSpeech(@android.annotation.NonNull java.lang.CharSequence text, @android.annotation.NonNull android.net.Uri uri) { throw new RuntimeException("Stub!"); }

public int addSpeech(java.lang.CharSequence text, java.io.File file) { throw new RuntimeException("Stub!"); }

public int addSpeech(java.lang.CharSequence text, java.lang.String packagename, int resourceId) { throw new RuntimeException("Stub!"); }

public int addSpeech(java.lang.String text, java.lang.String filename) { throw new RuntimeException("Stub!"); }

public int addSpeech(java.lang.String text, java.lang.String packagename, int resourceId) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean areDefaultsEnforced() { throw new RuntimeException("Stub!"); }

public java.util.Set<java.util.Locale> getAvailableLanguages() { throw new RuntimeException("Stub!"); }

public java.lang.String getDefaultEngine() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.Locale getDefaultLanguage() { throw new RuntimeException("Stub!"); }

public android.speech.tts.Voice getDefaultVoice() { throw new RuntimeException("Stub!"); }

public java.util.List<android.speech.tts.TextToSpeech.EngineInfo> getEngines() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.Set<java.lang.String> getFeatures(java.util.Locale locale) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.Locale getLanguage() { throw new RuntimeException("Stub!"); }

public static int getMaxSpeechInputLength() { throw new RuntimeException("Stub!"); }

public android.speech.tts.Voice getVoice() { throw new RuntimeException("Stub!"); }

public java.util.Set<android.speech.tts.Voice> getVoices() { throw new RuntimeException("Stub!"); }

public int isLanguageAvailable(java.util.Locale loc) { throw new RuntimeException("Stub!"); }

public boolean isSpeaking() { throw new RuntimeException("Stub!"); }

public int playEarcon(java.lang.String earcon, int queueMode, android.os.Bundle params, java.lang.String utteranceId) { throw new RuntimeException("Stub!"); }

@Deprecated
public int playEarcon(java.lang.String earcon, int queueMode, java.util.HashMap<java.lang.String,java.lang.String> params) { throw new RuntimeException("Stub!"); }

@Deprecated
public int playSilence(long durationInMs, int queueMode, java.util.HashMap<java.lang.String,java.lang.String> params) { throw new RuntimeException("Stub!"); }

public int playSilentUtterance(long durationInMs, int queueMode, java.lang.String utteranceId) { throw new RuntimeException("Stub!"); }

public int setAudioAttributes(android.media.AudioAttributes audioAttributes) { throw new RuntimeException("Stub!"); }

@Deprecated
public int setEngineByPackageName(java.lang.String enginePackageName) { throw new RuntimeException("Stub!"); }

public int setLanguage(java.util.Locale loc) { throw new RuntimeException("Stub!"); }

@Deprecated
public int setOnUtteranceCompletedListener(android.speech.tts.TextToSpeech.OnUtteranceCompletedListener listener) { throw new RuntimeException("Stub!"); }

public int setOnUtteranceProgressListener(android.speech.tts.UtteranceProgressListener listener) { throw new RuntimeException("Stub!"); }

public int setPitch(float pitch) { throw new RuntimeException("Stub!"); }

public int setSpeechRate(float speechRate) { throw new RuntimeException("Stub!"); }

public int setVoice(android.speech.tts.Voice voice) { throw new RuntimeException("Stub!"); }

public void shutdown() { throw new RuntimeException("Stub!"); }

public int speak(java.lang.CharSequence text, int queueMode, android.os.Bundle params, java.lang.String utteranceId) { throw new RuntimeException("Stub!"); }

@Deprecated
public int speak(java.lang.String text, int queueMode, java.util.HashMap<java.lang.String,java.lang.String> params) { throw new RuntimeException("Stub!"); }

public int stop() { throw new RuntimeException("Stub!"); }

public int synthesizeToFile(@android.annotation.NonNull java.lang.CharSequence text, @android.annotation.NonNull android.os.Bundle params, @android.annotation.NonNull android.os.ParcelFileDescriptor fileDescriptor, @android.annotation.NonNull java.lang.String utteranceId) { throw new RuntimeException("Stub!"); }

public int synthesizeToFile(java.lang.CharSequence text, android.os.Bundle params, java.io.File file, java.lang.String utteranceId) { throw new RuntimeException("Stub!"); }

@Deprecated
public int synthesizeToFile(java.lang.String text, java.util.HashMap<java.lang.String,java.lang.String> params, java.lang.String filename) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_TTS_QUEUE_PROCESSING_COMPLETED = "android.speech.tts.TTS_QUEUE_PROCESSING_COMPLETED";

public static final int ERROR = -1; // 0xffffffff

public static final int ERROR_INVALID_REQUEST = -8; // 0xfffffff8

public static final int ERROR_NETWORK = -6; // 0xfffffffa

public static final int ERROR_NETWORK_TIMEOUT = -7; // 0xfffffff9

public static final int ERROR_NOT_INSTALLED_YET = -9; // 0xfffffff7

public static final int ERROR_OUTPUT = -5; // 0xfffffffb

public static final int ERROR_SERVICE = -4; // 0xfffffffc

public static final int ERROR_SYNTHESIS = -3; // 0xfffffffd

public static final int LANG_AVAILABLE = 0; // 0x0

public static final int LANG_COUNTRY_AVAILABLE = 1; // 0x1

public static final int LANG_COUNTRY_VAR_AVAILABLE = 2; // 0x2

public static final int LANG_MISSING_DATA = -1; // 0xffffffff

public static final int LANG_NOT_SUPPORTED = -2; // 0xfffffffe

public static final int QUEUE_ADD = 1; // 0x1

public static final int QUEUE_FLUSH = 0; // 0x0

public static final int STOPPED = -2; // 0xfffffffe

public static final int SUCCESS = 0; // 0x0
@SuppressWarnings({"unchecked", "deprecation", "all"})
public class Engine {

public Engine() { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_CHECK_TTS_DATA = "android.speech.tts.engine.CHECK_TTS_DATA";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_GET_SAMPLE_TEXT = "android.speech.tts.engine.GET_SAMPLE_TEXT";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_INSTALL_TTS_DATA = "android.speech.tts.engine.INSTALL_TTS_DATA";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_TTS_DATA_INSTALLED = "android.speech.tts.engine.TTS_DATA_INSTALLED";

@Deprecated public static final int CHECK_VOICE_DATA_BAD_DATA = -1; // 0xffffffff

public static final int CHECK_VOICE_DATA_FAIL = 0; // 0x0

@Deprecated public static final int CHECK_VOICE_DATA_MISSING_DATA = -2; // 0xfffffffe

@Deprecated public static final int CHECK_VOICE_DATA_MISSING_VOLUME = -3; // 0xfffffffd

public static final int CHECK_VOICE_DATA_PASS = 1; // 0x1

public static final int DEFAULT_STREAM = 3; // 0x3

public static final java.lang.String EXTRA_AVAILABLE_VOICES = "availableVoices";

@Deprecated public static final java.lang.String EXTRA_CHECK_VOICE_DATA_FOR = "checkVoiceDataFor";

public static final java.lang.String EXTRA_SAMPLE_TEXT = "sampleText";

@Deprecated public static final java.lang.String EXTRA_TTS_DATA_INSTALLED = "dataInstalled";

public static final java.lang.String EXTRA_UNAVAILABLE_VOICES = "unavailableVoices";

@Deprecated public static final java.lang.String EXTRA_VOICE_DATA_FILES = "dataFiles";

@Deprecated public static final java.lang.String EXTRA_VOICE_DATA_FILES_INFO = "dataFilesInfo";

@Deprecated public static final java.lang.String EXTRA_VOICE_DATA_ROOT_DIRECTORY = "dataRoot";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.SERVICE_ACTION) public static final java.lang.String INTENT_ACTION_TTS_SERVICE = "android.intent.action.TTS_SERVICE";

@Deprecated public static final java.lang.String KEY_FEATURE_EMBEDDED_SYNTHESIS = "embeddedTts";

public static final java.lang.String KEY_FEATURE_NETWORK_RETRIES_COUNT = "networkRetriesCount";

@Deprecated public static final java.lang.String KEY_FEATURE_NETWORK_SYNTHESIS = "networkTts";

public static final java.lang.String KEY_FEATURE_NETWORK_TIMEOUT_MS = "networkTimeoutMs";

public static final java.lang.String KEY_FEATURE_NOT_INSTALLED = "notInstalled";

public static final java.lang.String KEY_PARAM_PAN = "pan";

public static final java.lang.String KEY_PARAM_SESSION_ID = "sessionId";

public static final java.lang.String KEY_PARAM_STREAM = "streamType";

public static final java.lang.String KEY_PARAM_UTTERANCE_ID = "utteranceId";

public static final java.lang.String KEY_PARAM_VOLUME = "volume";

public static final java.lang.String SERVICE_META_DATA = "android.speech.tts";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class EngineInfo {

public EngineInfo() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public int icon;

public java.lang.String label;

public java.lang.String name;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnInitListener {

public void onInit(int status);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnUtteranceCompletedListener {

@Deprecated
public void onUtteranceCompleted(java.lang.String utteranceId);
}

}

