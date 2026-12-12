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


package android.media;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AudioMetadata {

AudioMetadata() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.media.AudioMetadataMap createMap() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Format {

Format() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Boolean> KEY_ATMOS_PRESENT;
static { KEY_ATMOS_PRESENT = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Integer> KEY_AUDIO_ENCODING;
static { KEY_AUDIO_ENCODING = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Integer> KEY_BIT_RATE;
static { KEY_BIT_RATE = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Integer> KEY_BIT_WIDTH;
static { KEY_BIT_WIDTH = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Integer> KEY_CHANNEL_MASK;
static { KEY_CHANNEL_MASK = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.String> KEY_MIME;
static { KEY_MIME = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Integer> KEY_PRESENTATION_CONTENT_CLASSIFIER;
static { KEY_PRESENTATION_CONTENT_CLASSIFIER = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Integer> KEY_PRESENTATION_ID;
static { KEY_PRESENTATION_ID = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.String> KEY_PRESENTATION_LANGUAGE;
static { KEY_PRESENTATION_LANGUAGE = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Integer> KEY_PROGRAM_ID;
static { KEY_PROGRAM_ID = null; }

@android.annotation.NonNull public static final android.media.AudioMetadata.Key<java.lang.Integer> KEY_SAMPLE_RATE;
static { KEY_SAMPLE_RATE = null; }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface Key<T> {

@android.annotation.NonNull
public java.lang.String getName();

@android.annotation.NonNull
public java.lang.Class<T> getValueClass();
}

}

