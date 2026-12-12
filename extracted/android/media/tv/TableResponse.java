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


package android.media.tv;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TableResponse extends android.media.tv.BroadcastInfoResponse implements android.os.Parcelable {

@Deprecated
public TableResponse(int requestId, int sequence, int responseResult, @android.annotation.Nullable android.net.Uri tableUri, int version, int size) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getSize() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public byte[] getTableByteArray() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.SharedMemory getTableSharedMemory() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.net.Uri getTableUri() { throw new RuntimeException("Stub!"); }

public int getVersion() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.tv.TableResponse> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(int requestId, int sequence, int responseResult, int version, int size) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.tv.TableResponse build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.tv.TableResponse.Builder setTableByteArray(@android.annotation.NonNull byte[] bytes) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.tv.TableResponse.Builder setTableSharedMemory(@android.annotation.NonNull android.os.SharedMemory sharedMemory) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.media.tv.TableResponse.Builder setTableUri(@android.annotation.NonNull android.net.Uri uri) { throw new RuntimeException("Stub!"); }
}

}

