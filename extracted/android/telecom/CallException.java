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


package android.telecom;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class CallException extends java.lang.RuntimeException implements android.os.Parcelable {

public CallException(@android.annotation.Nullable java.lang.String message, int code) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final int CODE_CALL_CANNOT_BE_SET_TO_ACTIVE = 4; // 0x4

public static final int CODE_CALL_IS_NOT_BEING_TRACKED = 3; // 0x3

public static final int CODE_CALL_NOT_PERMITTED_AT_PRESENT_TIME = 5; // 0x5

public static final int CODE_CANNOT_HOLD_CURRENT_ACTIVE_CALL = 2; // 0x2

public static final int CODE_ERROR_UNKNOWN = 1; // 0x1

public static final int CODE_OPERATION_TIMED_OUT = 6; // 0x6

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telecom.CallException> CREATOR;
static { CREATOR = null; }
}

