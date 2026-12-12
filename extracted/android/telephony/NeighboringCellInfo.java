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


package android.telephony;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class NeighboringCellInfo implements android.os.Parcelable {

@Deprecated
public NeighboringCellInfo() { throw new RuntimeException("Stub!"); }

@Deprecated
public NeighboringCellInfo(android.os.Parcel in) { throw new RuntimeException("Stub!"); }

@Deprecated
public NeighboringCellInfo(int rssi, int cid) { throw new RuntimeException("Stub!"); }

@Deprecated
public NeighboringCellInfo(int rssi, java.lang.String location, int radioType) { throw new RuntimeException("Stub!"); }

@Deprecated
public int describeContents() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getCid() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getLac() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getNetworkType() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getPsc() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getRssi() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setCid(int cid) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setRssi(int rssi) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated
public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated @android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.NeighboringCellInfo> CREATOR;
static { CREATOR = null; }

@Deprecated public static final int UNKNOWN_CID = -1; // 0xffffffff

@Deprecated public static final int UNKNOWN_RSSI = 99; // 0x63
}

