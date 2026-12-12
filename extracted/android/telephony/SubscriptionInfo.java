/*
 * Copyright (C) 2014 The Android Open Source Project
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
public class SubscriptionInfo implements android.os.Parcelable {

SubscriptionInfo() { throw new RuntimeException("Stub!"); }

public android.graphics.Bitmap createIconBitmap(android.content.Context context) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int getCardId() { throw new RuntimeException("Stub!"); }

public int getCarrierId() { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getCarrierName() { throw new RuntimeException("Stub!"); }

public java.lang.String getCountryIso() { throw new RuntimeException("Stub!"); }

public int getDataRoaming() { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getDisplayName() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.ParcelUuid getGroupUuid() { throw new RuntimeException("Stub!"); }

public java.lang.String getIccId() { throw new RuntimeException("Stub!"); }

public int getIconTint() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMcc() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getMccString() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMnc() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getMncString() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getNumber() { throw new RuntimeException("Stub!"); }

public int getPortIndex() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.Integer> getServiceCapabilities() { throw new RuntimeException("Stub!"); }

public int getSimSlotIndex() { throw new RuntimeException("Stub!"); }

public int getSubscriptionId() { throw new RuntimeException("Stub!"); }

public int getSubscriptionType() { throw new RuntimeException("Stub!"); }

public int getUsageSetting() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isEmbedded() { throw new RuntimeException("Stub!"); }

public boolean isOnlyNonTerrestrialNetwork() { throw new RuntimeException("Stub!"); }

public boolean isOpportunistic() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.SubscriptionInfo> CREATOR;
static { CREATOR = null; }
}

