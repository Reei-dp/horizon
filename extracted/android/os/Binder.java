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
public class Binder implements android.os.IBinder {

public Binder() { throw new RuntimeException("Stub!"); }

public Binder(@android.annotation.Nullable java.lang.String descriptor) { throw new RuntimeException("Stub!"); }

public void attachInterface(@android.annotation.Nullable android.os.IInterface owner, @android.annotation.Nullable java.lang.String descriptor) { throw new RuntimeException("Stub!"); }

public static final native long clearCallingIdentity();

public static final native long clearCallingWorkSource();

protected void dump(@android.annotation.NonNull java.io.FileDescriptor fd, @android.annotation.NonNull java.io.PrintWriter fout, @android.annotation.Nullable java.lang.String[] args) { throw new RuntimeException("Stub!"); }

public void dump(@android.annotation.NonNull java.io.FileDescriptor fd, @android.annotation.Nullable java.lang.String[] args) { throw new RuntimeException("Stub!"); }

public void dumpAsync(@android.annotation.NonNull java.io.FileDescriptor fd, @android.annotation.Nullable java.lang.String[] args) { throw new RuntimeException("Stub!"); }

public static final native void flushPendingCommands();

public static final native int getCallingPid();

public static final native int getCallingUid();

public static final int getCallingUidOrThrow() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static final android.os.UserHandle getCallingUserHandle() { throw new RuntimeException("Stub!"); }

public static final native int getCallingWorkSourceUid();

@android.annotation.Nullable
public java.lang.String getInterfaceDescriptor() { throw new RuntimeException("Stub!"); }

public boolean isBinderAlive() { throw new RuntimeException("Stub!"); }

public static final void joinThreadPool() { throw new RuntimeException("Stub!"); }

public void linkToDeath(@android.annotation.NonNull android.os.IBinder.DeathRecipient recipient, int flags) { throw new RuntimeException("Stub!"); }

protected boolean onTransact(int code, @android.annotation.NonNull android.os.Parcel data, @android.annotation.Nullable android.os.Parcel reply, int flags) throws android.os.RemoteException { throw new RuntimeException("Stub!"); }

public boolean pingBinder() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.IInterface queryLocalInterface(@android.annotation.NonNull java.lang.String descriptor) { throw new RuntimeException("Stub!"); }

public static final native void restoreCallingIdentity(long token);

public static final native void restoreCallingWorkSource(long token);

public static final native long setCallingWorkSourceUid(int workSource);

public final boolean transact(int code, @android.annotation.NonNull android.os.Parcel data, @android.annotation.Nullable android.os.Parcel reply, int flags) throws android.os.RemoteException { throw new RuntimeException("Stub!"); }

public boolean unlinkToDeath(@android.annotation.NonNull android.os.IBinder.DeathRecipient recipient, int flags) { throw new RuntimeException("Stub!"); }
}

