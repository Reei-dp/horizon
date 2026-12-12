/*
 * Copyright (C) 2024 The Android Open Source Project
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
public final class SignalingDataInfo implements android.os.Parcelable {

public SignalingDataInfo(@android.annotation.NonNull java.lang.String table, @android.annotation.NonNull java.lang.String signalingDataType, int version, int group) { throw new RuntimeException("Stub!"); }

public SignalingDataInfo(@android.annotation.NonNull java.lang.String table, @android.annotation.NonNull java.lang.String signalingDataType, int version, int group, @android.annotation.NonNull java.lang.String encoding) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getEncoding() { throw new RuntimeException("Stub!"); }

public int getGroup() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getSignalingDataType() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getTable() { throw new RuntimeException("Stub!"); }

public int getVersion() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final java.lang.String CONTENT_ENCODING_BASE64 = "Base64";

public static final java.lang.String CONTENT_ENCODING_UTF_8 = "UTF-8";

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.tv.SignalingDataInfo> CREATOR;
static { CREATOR = null; }

public static final int LLS_NO_GROUP_ID = -1; // 0xffffffff
}

