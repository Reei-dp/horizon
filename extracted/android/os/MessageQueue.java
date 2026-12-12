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
public final class MessageQueue {

MessageQueue() { throw new RuntimeException("Stub!"); }

public void addIdleHandler(@android.annotation.NonNull android.os.MessageQueue.IdleHandler handler) { throw new RuntimeException("Stub!"); }

public void addOnFileDescriptorEventListener(@android.annotation.NonNull java.io.FileDescriptor fd, int events, @android.annotation.NonNull android.os.MessageQueue.OnFileDescriptorEventListener listener) { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

public boolean isIdle() { throw new RuntimeException("Stub!"); }

public void removeIdleHandler(@android.annotation.NonNull android.os.MessageQueue.IdleHandler handler) { throw new RuntimeException("Stub!"); }

public void removeOnFileDescriptorEventListener(@android.annotation.NonNull java.io.FileDescriptor fd) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface IdleHandler {

public boolean queueIdle();
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnFileDescriptorEventListener {

public int onFileDescriptorEvents(@android.annotation.NonNull java.io.FileDescriptor fd, int events);

public static final int EVENT_ERROR = 4; // 0x4

public static final int EVENT_INPUT = 1; // 0x1

public static final int EVENT_OUTPUT = 2; // 0x2
}

}

