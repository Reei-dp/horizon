/*
 * Copyright 2015 The Android Open Source Project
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
public class ImageWriter implements java.lang.AutoCloseable {

ImageWriter() { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

public android.media.Image dequeueInputImage() { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

public int getDataSpace() { throw new RuntimeException("Stub!"); }

public int getFormat() { throw new RuntimeException("Stub!"); }

public int getHardwareBufferFormat() { throw new RuntimeException("Stub!"); }

public int getHeight() { throw new RuntimeException("Stub!"); }

public int getMaxImages() { throw new RuntimeException("Stub!"); }

public long getUsage() { throw new RuntimeException("Stub!"); }

public int getWidth() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.media.ImageWriter newInstance(@android.annotation.NonNull android.view.Surface surface, int maxImages) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.media.ImageWriter newInstance(@android.annotation.NonNull android.view.Surface surface, int maxImages, int format) { throw new RuntimeException("Stub!"); }

public void queueInputImage(android.media.Image image) { throw new RuntimeException("Stub!"); }

public void setOnImageReleasedListener(android.media.ImageWriter.OnImageReleasedListener listener, android.os.Handler handler) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.view.Surface surface) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageWriter build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageWriter.Builder setDataSpace(int dataSpace) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageWriter.Builder setHardwareBufferFormat(int hardwareBufferFormat) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageWriter.Builder setImageFormat(int imageFormat) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageWriter.Builder setMaxImages(int maxImages) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageWriter.Builder setUsage(long usage) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.ImageWriter.Builder setWidthAndHeight(int width, int height) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnImageReleasedListener {

public void onImageReleased(android.media.ImageWriter writer);
}

}

