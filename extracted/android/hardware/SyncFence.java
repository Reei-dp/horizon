/**
 * Copyright (C) 2022 The Android Open Source Project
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


package android.hardware;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class SyncFence implements java.lang.AutoCloseable, android.os.Parcelable {

public SyncFence(@android.annotation.NonNull android.hardware.SyncFence other) { throw new RuntimeException("Stub!"); }

public boolean await(@android.annotation.NonNull java.time.Duration timeout) { throw new RuntimeException("Stub!"); }

public boolean awaitForever() { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public long getSignalTime() { throw new RuntimeException("Stub!"); }

public boolean isValid() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.hardware.SyncFence> CREATOR;
static { CREATOR = null; }

public static final long SIGNAL_TIME_INVALID = -1L; // 0xffffffffffffffffL

public static final long SIGNAL_TIME_PENDING = 9223372036854775807L; // 0x7fffffffffffffffL
}

