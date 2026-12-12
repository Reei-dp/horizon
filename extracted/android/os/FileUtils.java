/*
 * Copyright (C) 2006 The Android Open Source Project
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


package android.os;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class FileUtils {

FileUtils() { throw new RuntimeException("Stub!"); }

@Deprecated
public static void closeQuietly(@android.annotation.Nullable java.io.FileDescriptor fd) { throw new RuntimeException("Stub!"); }

@Deprecated
public static void closeQuietly(@android.annotation.Nullable java.lang.AutoCloseable closeable) { throw new RuntimeException("Stub!"); }

public static long copy(@android.annotation.NonNull java.io.FileDescriptor in, @android.annotation.NonNull java.io.FileDescriptor out) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public static long copy(@android.annotation.NonNull java.io.FileDescriptor in, @android.annotation.NonNull java.io.FileDescriptor out, @android.annotation.Nullable android.os.CancellationSignal signal, @android.annotation.Nullable java.util.concurrent.Executor executor, @android.annotation.Nullable android.os.FileUtils.ProgressListener listener) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public static long copy(@android.annotation.NonNull java.io.InputStream in, @android.annotation.NonNull java.io.OutputStream out) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public static long copy(@android.annotation.NonNull java.io.InputStream in, @android.annotation.NonNull java.io.OutputStream out, @android.annotation.Nullable android.os.CancellationSignal signal, @android.annotation.Nullable java.util.concurrent.Executor executor, @android.annotation.Nullable android.os.FileUtils.ProgressListener listener) throws java.io.IOException { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface ProgressListener {

public void onProgress(long progress);
}

}

