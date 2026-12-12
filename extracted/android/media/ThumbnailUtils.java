/*
 * Copyright (C) 2009 The Android Open Source Project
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
public class ThumbnailUtils {

public ThumbnailUtils() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Bitmap createAudioThumbnail(@android.annotation.NonNull java.io.File file, @android.annotation.NonNull android.util.Size size, @android.annotation.Nullable android.os.CancellationSignal signal) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public static android.graphics.Bitmap createAudioThumbnail(@android.annotation.NonNull java.lang.String filePath, int kind) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Bitmap createImageThumbnail(@android.annotation.NonNull java.io.File file, @android.annotation.NonNull android.util.Size size, @android.annotation.Nullable android.os.CancellationSignal signal) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public static android.graphics.Bitmap createImageThumbnail(@android.annotation.NonNull java.lang.String filePath, int kind) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.graphics.Bitmap createVideoThumbnail(@android.annotation.NonNull java.io.File file, @android.annotation.NonNull android.util.Size size, @android.annotation.Nullable android.os.CancellationSignal signal) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public static android.graphics.Bitmap createVideoThumbnail(@android.annotation.NonNull java.lang.String filePath, int kind) { throw new RuntimeException("Stub!"); }

public static android.graphics.Bitmap extractThumbnail(android.graphics.Bitmap source, int width, int height) { throw new RuntimeException("Stub!"); }

public static android.graphics.Bitmap extractThumbnail(android.graphics.Bitmap source, int width, int height, int options) { throw new RuntimeException("Stub!"); }

public static final int OPTIONS_RECYCLE_INPUT = 2; // 0x2
}

