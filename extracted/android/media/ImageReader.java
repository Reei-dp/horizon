/*
 * Copyright (C) 2013 The Android Open Source Project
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
public class ImageReader implements java.lang.AutoCloseable {

ImageReader() { throw new RuntimeException("Stub!"); }

public android.media.Image acquireLatestImage() { throw new RuntimeException("Stub!"); }

public android.media.Image acquireNextImage() { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

public void discardFreeBuffers() { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

public int getDataSpace() { throw new RuntimeException("Stub!"); }

public int getHardwareBufferFormat() { throw new RuntimeException("Stub!"); }

public int getHeight() { throw new RuntimeException("Stub!"); }

public int getImageFormat() { throw new RuntimeException("Stub!"); }

public int getMaxImages() { throw new RuntimeException("Stub!"); }

public android.view.Surface getSurface() { throw new RuntimeException("Stub!"); }

public long getUsage() { throw new RuntimeException("Stub!"); }

public int getWidth() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.media.ImageReader newInstance(int width, int height, int format, int maxImages) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.media.ImageReader newInstance(int width, int height, int format, int maxImages, long usage) { throw new RuntimeException("Stub!"); }

public void setOnImageAvailableListener(android.media.ImageReader.OnImageAvailableListener listener, android.os.Handler handler) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(int width, int height) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageReader build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageReader.Builder setDefaultDataSpace(int dataSpace) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageReader.Builder setDefaultHardwareBufferFormat(int hardwareBufferFormat) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageReader.Builder setImageFormat(int imageFormat) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageReader.Builder setMaxImages(int maxImages) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageReader.Builder setUsage(long usage) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnImageAvailableListener {

public void onImageAvailable(android.media.ImageReader reader);
}

}

