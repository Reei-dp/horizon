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


package android.telephony.ims;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class SipDetails implements android.os.Parcelable {

SipDetails() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int getCSeq() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getCallId() { throw new RuntimeException("Stub!"); }

public int getMethod() { throw new RuntimeException("Stub!"); }

public int getReasonHeaderCause() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getReasonHeaderText() { throw new RuntimeException("Stub!"); }

public int getResponseCode() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getResponsePhrase() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.ims.SipDetails> CREATOR;
static { CREATOR = null; }

public static final int METHOD_PUBLISH = 2; // 0x2

public static final int METHOD_REGISTER = 1; // 0x1

public static final int METHOD_SUBSCRIBE = 3; // 0x3

public static final int METHOD_UNKNOWN = 0; // 0x0
}

