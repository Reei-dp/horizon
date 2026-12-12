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
public final class CellIdentityNr extends android.telephony.CellIdentity {

CellIdentityNr() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object other) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> getAdditionalPlmns() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getBands() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getMccString() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getMncString() { throw new RuntimeException("Stub!"); }

public long getNci() { throw new RuntimeException("Stub!"); }

public int getNrarfcn() { throw new RuntimeException("Stub!"); }

public int getPci() { throw new RuntimeException("Stub!"); }

public int getTac() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int type) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.CellIdentityNr> CREATOR;
static { CREATOR = null; }
}

