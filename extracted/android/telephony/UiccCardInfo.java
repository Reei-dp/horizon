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
public final class UiccCardInfo implements android.os.Parcelable {

UiccCardInfo() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

public int getCardId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getEid() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public java.lang.String getIccId() { throw new RuntimeException("Stub!"); }

public int getPhysicalSlotIndex() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Collection<android.telephony.UiccPortInfo> getPorts() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getSlotIndex() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isEuicc() { throw new RuntimeException("Stub!"); }

public boolean isMultipleEnabledProfilesSupported() { throw new RuntimeException("Stub!"); }

public boolean isRemovable() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.UiccCardInfo> CREATOR;
static { CREATOR = null; }
}

