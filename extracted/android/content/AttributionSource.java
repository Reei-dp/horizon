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


package android.content;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AttributionSource implements android.os.Parcelable {

AttributionSource() { throw new RuntimeException("Stub!"); }

public boolean checkCallingUid() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public void enforceCallingUid() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getAttributionTag() { throw new RuntimeException("Stub!"); }

public int getDeviceId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.AttributionSource getNext() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getPackageName() { throw new RuntimeException("Stub!"); }

public int getPid() { throw new RuntimeException("Stub!"); }

public int getUid() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isTrusted(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.AttributionSource myAttributionSource() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.AttributionSource> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.content.AttributionSource current) { throw new RuntimeException("Stub!"); }

public Builder(int uid) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.AttributionSource build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.AttributionSource.Builder setAttributionTag(@android.annotation.Nullable java.lang.String value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.AttributionSource.Builder setDeviceId(int deviceId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.AttributionSource.Builder setNext(@android.annotation.Nullable android.content.AttributionSource value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.AttributionSource.Builder setPackageName(@android.annotation.Nullable java.lang.String value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.AttributionSource.Builder setPid(int value) { throw new RuntimeException("Stub!"); }
}

}

