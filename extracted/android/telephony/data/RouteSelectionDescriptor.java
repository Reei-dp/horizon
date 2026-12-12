/**
 * Copyright 2021 The Android Open Source Project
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


package android.telephony.data;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class RouteSelectionDescriptor implements android.os.Parcelable {

RouteSelectionDescriptor() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getDataNetworkName() { throw new RuntimeException("Stub!"); }

public int getPrecedence() { throw new RuntimeException("Stub!"); }

public int getSessionType() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.telephony.data.NetworkSliceInfo> getSliceInfo() { throw new RuntimeException("Stub!"); }

public int getSscMode() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.data.RouteSelectionDescriptor> CREATOR;
static { CREATOR = null; }

public static final int ROUTE_SSC_MODE_1 = 1; // 0x1

public static final int ROUTE_SSC_MODE_2 = 2; // 0x2

public static final int ROUTE_SSC_MODE_3 = 3; // 0x3

public static final int SESSION_TYPE_IPV4 = 0; // 0x0

public static final int SESSION_TYPE_IPV4V6 = 2; // 0x2

public static final int SESSION_TYPE_IPV6 = 1; // 0x1
}

