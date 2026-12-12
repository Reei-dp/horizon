/*
 * Copyright (C) 2022 The Android Open Source Project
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
public final class AdBuffer implements android.os.Parcelable {

public AdBuffer(int id, @android.annotation.NonNull java.lang.String mimeType, @android.annotation.NonNull android.os.SharedMemory buffer, int offset, int length, long presentationTimeUs, int flags) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getFlags() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

public int getLength() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getMimeType() { throw new RuntimeException("Stub!"); }

public int getOffset() { throw new RuntimeException("Stub!"); }

public long getPresentationTimeUs() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.SharedMemory getSharedMemory() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.tv.AdBuffer> CREATOR;
static { CREATOR = null; }
}

