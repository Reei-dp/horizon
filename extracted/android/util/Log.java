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


package android.util;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Log {

Log() { throw new RuntimeException("Stub!"); }

public static int d(@android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull java.lang.String msg) { throw new RuntimeException("Stub!"); }

public static int d(@android.annotation.Nullable java.lang.String tag, @android.annotation.Nullable java.lang.String msg, @android.annotation.Nullable java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

public static int e(@android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull java.lang.String msg) { throw new RuntimeException("Stub!"); }

public static int e(@android.annotation.Nullable java.lang.String tag, @android.annotation.Nullable java.lang.String msg, @android.annotation.Nullable java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static java.lang.String getStackTraceString(@android.annotation.Nullable java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

public static int i(@android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull java.lang.String msg) { throw new RuntimeException("Stub!"); }

public static int i(@android.annotation.Nullable java.lang.String tag, @android.annotation.Nullable java.lang.String msg, @android.annotation.Nullable java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

public static native boolean isLoggable(@android.annotation.Nullable java.lang.String tag, int level);

public static int println(int priority, @android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull java.lang.String msg) { throw new RuntimeException("Stub!"); }

public static int v(@android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull java.lang.String msg) { throw new RuntimeException("Stub!"); }

public static int v(@android.annotation.Nullable java.lang.String tag, @android.annotation.Nullable java.lang.String msg, @android.annotation.Nullable java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

public static int w(@android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull java.lang.String msg) { throw new RuntimeException("Stub!"); }

public static int w(@android.annotation.Nullable java.lang.String tag, @android.annotation.Nullable java.lang.String msg, @android.annotation.Nullable java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

public static int w(@android.annotation.Nullable java.lang.String tag, @android.annotation.Nullable java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

public static int wtf(@android.annotation.Nullable java.lang.String tag, @android.annotation.Nullable java.lang.String msg) { throw new RuntimeException("Stub!"); }

public static int wtf(@android.annotation.Nullable java.lang.String tag, @android.annotation.Nullable java.lang.String msg, @android.annotation.Nullable java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

public static int wtf(@android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull java.lang.Throwable tr) { throw new RuntimeException("Stub!"); }

public static final int ASSERT = 7; // 0x7

public static final int DEBUG = 3; // 0x3

public static final int ERROR = 6; // 0x6

public static final int INFO = 4; // 0x4

public static final int VERBOSE = 2; // 0x2

public static final int WARN = 5; // 0x5
}

