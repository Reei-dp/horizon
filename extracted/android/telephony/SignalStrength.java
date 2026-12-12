/*
 * Copyright (C) 2012 The Android Open Source Project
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
public class SignalStrength implements android.os.Parcelable {

public SignalStrength(@android.annotation.NonNull android.telephony.SignalStrength s) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getCdmaDbm() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getCdmaEcio() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.telephony.CellSignalStrength> getCellSignalStrengths() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public <T extends android.telephony.CellSignalStrength> java.util.List<T> getCellSignalStrengths(@android.annotation.NonNull java.lang.Class<T> clazz) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getEvdoDbm() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getEvdoEcio() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getEvdoSnr() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getGsmBitErrorRate() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getGsmSignalStrength() { throw new RuntimeException("Stub!"); }

public int getLevel() { throw new RuntimeException("Stub!"); }

public long getTimestampMillis() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isGsm() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.SignalStrength> CREATOR;
static { CREATOR = null; }

public static final int INVALID = 2147483647; // 0x7fffffff
}

