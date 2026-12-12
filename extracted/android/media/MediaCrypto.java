/*
 * Copyright (C) 2012 The Android Open Source Project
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
public final class MediaCrypto {

public MediaCrypto(@android.annotation.NonNull java.util.UUID uuid, @android.annotation.NonNull byte[] sessionId) throws android.media.MediaCryptoException { throw new RuntimeException("Stub!"); }

protected void finalize() { throw new RuntimeException("Stub!"); }

public static boolean isCryptoSchemeSupported(@android.annotation.NonNull java.util.UUID uuid) { throw new RuntimeException("Stub!"); }

public native void release();

public native boolean requiresSecureDecoderComponent(@android.annotation.NonNull java.lang.String mime);

public native void setMediaDrmSession(@android.annotation.NonNull byte[] sessionId) throws android.media.MediaCryptoException;
}

