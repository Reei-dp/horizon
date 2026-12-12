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
public abstract class FileObserver {

public FileObserver(@android.annotation.NonNull java.io.File file) { throw new RuntimeException("Stub!"); }

public FileObserver(@android.annotation.NonNull java.io.File file, int mask) { throw new RuntimeException("Stub!"); }

@Deprecated
public FileObserver(java.lang.String path) { throw new RuntimeException("Stub!"); }

@Deprecated
public FileObserver(java.lang.String path, int mask) { throw new RuntimeException("Stub!"); }

public FileObserver(@android.annotation.NonNull java.util.List<java.io.File> files) { throw new RuntimeException("Stub!"); }

public FileObserver(@android.annotation.NonNull java.util.List<java.io.File> files, int mask) { throw new RuntimeException("Stub!"); }

protected void finalize() { throw new RuntimeException("Stub!"); }

public abstract void onEvent(int event, @android.annotation.Nullable java.lang.String path);

public void startWatching() { throw new RuntimeException("Stub!"); }

public void stopWatching() { throw new RuntimeException("Stub!"); }

public static final int ACCESS = 1; // 0x1

public static final int ALL_EVENTS = 4095; // 0xfff

public static final int ATTRIB = 4; // 0x4

public static final int CLOSE_NOWRITE = 16; // 0x10

public static final int CLOSE_WRITE = 8; // 0x8

public static final int CREATE = 256; // 0x100

public static final int DELETE = 512; // 0x200

public static final int DELETE_SELF = 1024; // 0x400

public static final int MODIFY = 2; // 0x2

public static final int MOVED_FROM = 64; // 0x40

public static final int MOVED_TO = 128; // 0x80

public static final int MOVE_SELF = 2048; // 0x800

public static final int OPEN = 32; // 0x20
}

