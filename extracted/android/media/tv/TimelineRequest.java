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
public final class TimelineRequest extends android.media.tv.BroadcastInfoRequest implements android.os.Parcelable {

public TimelineRequest(int requestId, int option, int intervalMillis) { throw new RuntimeException("Stub!"); }

public TimelineRequest(int requestId, int option, int intervalMillis, @android.annotation.NonNull java.lang.String selector) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getIntervalMillis() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getSelector() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.tv.TimelineRequest> CREATOR;
static { CREATOR = null; }
}

