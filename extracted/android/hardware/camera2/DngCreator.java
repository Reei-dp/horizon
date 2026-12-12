/*
 * Copyright 2014 The Android Open Source Project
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


package android.hardware.camera2;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class DngCreator implements java.lang.AutoCloseable {

public DngCreator(@android.annotation.NonNull android.hardware.camera2.CameraCharacteristics characteristics, @android.annotation.NonNull android.hardware.camera2.CaptureResult metadata) { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.DngCreator setDescription(@android.annotation.NonNull java.lang.String description) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.DngCreator setLocation(@android.annotation.NonNull android.location.Location location) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.DngCreator setOrientation(int orientation) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.DngCreator setThumbnail(@android.annotation.NonNull android.graphics.Bitmap pixels) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.DngCreator setThumbnail(@android.annotation.NonNull android.media.Image pixels) { throw new RuntimeException("Stub!"); }

public void writeByteBuffer(@android.annotation.NonNull java.io.OutputStream dngOutput, @android.annotation.NonNull android.util.Size size, @android.annotation.NonNull java.nio.ByteBuffer pixels, long offset) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void writeImage(@android.annotation.NonNull java.io.OutputStream dngOutput, @android.annotation.NonNull android.media.Image pixels) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void writeInputStream(@android.annotation.NonNull java.io.OutputStream dngOutput, @android.annotation.NonNull android.util.Size size, @android.annotation.NonNull java.io.InputStream pixels, long offset) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public static final int MAX_THUMBNAIL_DIMENSION = 256; // 0x100
}

