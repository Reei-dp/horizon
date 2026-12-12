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

package android.view.contentcapture;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class DataRemovalRequest implements android.os.Parcelable {

DataRemovalRequest() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.view.contentcapture.DataRemovalRequest.LocusIdRequest> getLocusIdRequests() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getPackageName() { throw new RuntimeException("Stub!"); }

public boolean isForEverything() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel parcel, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.contentcapture.DataRemovalRequest> CREATOR;
static { CREATOR = null; }

public static final int FLAG_IS_PREFIX = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.contentcapture.DataRemovalRequest.Builder addLocusId(@android.annotation.NonNull android.content.LocusId locusId, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.contentcapture.DataRemovalRequest build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.contentcapture.DataRemovalRequest.Builder forEverything() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class LocusIdRequest {

LocusIdRequest() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int getFlags() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.LocusId getLocusId() { throw new RuntimeException("Stub!"); }
}

}

