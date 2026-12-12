/*
 * Copyright (C) 2017 The Android Open Source Project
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


package android.app.job;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class JobWorkItem implements android.os.Parcelable {

public JobWorkItem(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public JobWorkItem(android.content.Intent intent, long downloadBytes, long uploadBytes) { throw new RuntimeException("Stub!"); }

public JobWorkItem(@android.annotation.Nullable android.content.Intent intent, long downloadBytes, long uploadBytes, long minimumChunkBytes) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getDeliveryCount() { throw new RuntimeException("Stub!"); }

public long getEstimatedNetworkDownloadBytes() { throw new RuntimeException("Stub!"); }

public long getEstimatedNetworkUploadBytes() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.PersistableBundle getExtras() { throw new RuntimeException("Stub!"); }

public android.content.Intent getIntent() { throw new RuntimeException("Stub!"); }

public long getMinimumNetworkChunkBytes() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.job.JobWorkItem> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.job.JobWorkItem build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.job.JobWorkItem.Builder setEstimatedNetworkBytes(long downloadBytes, long uploadBytes) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.job.JobWorkItem.Builder setExtras(@android.annotation.NonNull android.os.PersistableBundle extras) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.job.JobWorkItem.Builder setIntent(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.job.JobWorkItem.Builder setMinimumNetworkChunkBytes(long chunkSizeBytes) { throw new RuntimeException("Stub!"); }
}

}

