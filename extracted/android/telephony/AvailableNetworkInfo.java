/*
 * Copyright (C) 2018 The Android Open Source Project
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


package android.telephony;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AvailableNetworkInfo implements android.os.Parcelable {

public AvailableNetworkInfo(int subId, int priority, @android.annotation.NonNull java.util.List<java.lang.String> mccMncs, @android.annotation.NonNull java.util.List<java.lang.Integer> bands) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.Integer> getBands() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getMccMncs() { throw new RuntimeException("Stub!"); }

public int getPriority() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.telephony.RadioAccessSpecifier> getRadioAccessSpecifiers() { throw new RuntimeException("Stub!"); }

public int getSubId() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.AvailableNetworkInfo> CREATOR;
static { CREATOR = null; }

public static final int PRIORITY_HIGH = 1; // 0x1

public static final int PRIORITY_LOW = 3; // 0x3

public static final int PRIORITY_MED = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(int subId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.AvailableNetworkInfo build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.AvailableNetworkInfo.Builder setMccMncs(@android.annotation.NonNull java.util.List<java.lang.String> mccMncs) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.AvailableNetworkInfo.Builder setPriority(int priority) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.AvailableNetworkInfo.Builder setRadioAccessSpecifiers(@android.annotation.NonNull java.util.List<android.telephony.RadioAccessSpecifier> radioAccessSpecifiers) { throw new RuntimeException("Stub!"); }
}

}

