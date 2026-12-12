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
public final class QueryLocationException extends java.lang.RuntimeException implements android.os.Parcelable {

public QueryLocationException(@android.annotation.Nullable java.lang.String message) { throw new RuntimeException("Stub!"); }

public QueryLocationException(@android.annotation.Nullable java.lang.String message, int code) { throw new RuntimeException("Stub!"); }

public QueryLocationException(@android.annotation.Nullable java.lang.String message, int code, @android.annotation.Nullable java.lang.Throwable cause) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telecom.QueryLocationException> CREATOR;
static { CREATOR = null; }

public static final int ERROR_NOT_ALLOWED_FOR_NON_EMERGENCY_CONNECTIONS = 4; // 0x4

public static final int ERROR_NOT_PERMITTED = 3; // 0x3

public static final int ERROR_PREVIOUS_REQUEST_EXISTS = 2; // 0x2

public static final int ERROR_REQUEST_TIME_OUT = 1; // 0x1

public static final int ERROR_SERVICE_UNAVAILABLE = 5; // 0x5

public static final int ERROR_UNSPECIFIED = 6; // 0x6
}

