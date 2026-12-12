/*
 * Copyright (C) 2021 The Android Open Source Project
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
public final class TrafficDescriptor implements android.os.Parcelable {

TrafficDescriptor() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getDataNetworkName() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public byte[] getOsAppId() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.data.TrafficDescriptor> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.TrafficDescriptor build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.TrafficDescriptor.Builder setDataNetworkName(@android.annotation.NonNull java.lang.String dnn) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.data.TrafficDescriptor.Builder setOsAppId(@android.annotation.NonNull byte[] osAppId) { throw new RuntimeException("Stub!"); }
}

}

