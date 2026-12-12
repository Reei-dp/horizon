/*
 * Copyright 2020 The Android Open Source Project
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


package android.media;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class RouteDiscoveryPreference implements android.os.Parcelable {

RouteDiscoveryPreference() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getPreferredFeatures() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean shouldPerformActiveScan() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.RouteDiscoveryPreference> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.media.RouteDiscoveryPreference preference) { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull java.util.List<java.lang.String> preferredFeatures, boolean activeScan) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.RouteDiscoveryPreference build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.RouteDiscoveryPreference.Builder setPreferredFeatures(@android.annotation.NonNull java.util.List<java.lang.String> preferredFeatures) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.RouteDiscoveryPreference.Builder setShouldPerformActiveScan(boolean activeScan) { throw new RuntimeException("Stub!"); }
}

}

