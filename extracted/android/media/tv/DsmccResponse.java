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
public final class DsmccResponse extends android.media.tv.BroadcastInfoResponse implements android.os.Parcelable {

public DsmccResponse(int requestId, int sequence, int responseResult, @android.annotation.Nullable android.os.ParcelFileDescriptor file) { throw new RuntimeException("Stub!"); }

public DsmccResponse(int requestId, int sequence, int responseResult, boolean isServiceGateway, @android.annotation.Nullable java.util.List<java.lang.String> childList) { throw new RuntimeException("Stub!"); }

public DsmccResponse(int requestId, int sequence, int responseResult, @android.annotation.Nullable int[] eventIds, @android.annotation.Nullable java.lang.String[] eventNames) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getBiopMessageType() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getChildList() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.ParcelFileDescriptor getFile() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getStreamEventIds() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String[] getStreamEventNames() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final java.lang.String BIOP_MESSAGE_TYPE_DIRECTORY = "directory";

public static final java.lang.String BIOP_MESSAGE_TYPE_FILE = "file";

public static final java.lang.String BIOP_MESSAGE_TYPE_SERVICE_GATEWAY = "service_gateway";

public static final java.lang.String BIOP_MESSAGE_TYPE_STREAM = "stream";

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.tv.DsmccResponse> CREATOR;
static { CREATOR = null; }
}

