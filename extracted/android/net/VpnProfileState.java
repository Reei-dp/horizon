/*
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


package android.net;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class VpnProfileState implements android.os.Parcelable {

public VpnProfileState(int state, @android.annotation.Nullable java.lang.String sessionKey, boolean alwaysOn, boolean lockdown) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getSessionId() { throw new RuntimeException("Stub!"); }

public int getState() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isAlwaysOn() { throw new RuntimeException("Stub!"); }

public boolean isLockdownEnabled() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.net.VpnProfileState> CREATOR;
static { CREATOR = null; }

public static final int STATE_CONNECTED = 2; // 0x2

public static final int STATE_CONNECTING = 1; // 0x1

public static final int STATE_DISCONNECTED = 0; // 0x0

public static final int STATE_FAILED = 3; // 0x3
}

