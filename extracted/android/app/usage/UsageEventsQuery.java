/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package android.app.usage;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class UsageEventsQuery implements android.os.Parcelable {

UsageEventsQuery() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public long getBeginTimeMillis() { throw new RuntimeException("Stub!"); }

public long getEndTimeMillis() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getEventTypes() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> getPackageNames() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.usage.UsageEventsQuery> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(long beginTimeMillis, long endTimeMillis) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.usage.UsageEventsQuery build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.usage.UsageEventsQuery.Builder setEventTypes(@android.annotation.NonNull int... eventTypes) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.usage.UsageEventsQuery.Builder setPackageNames(@android.annotation.NonNull java.lang.String... pkgNames) { throw new RuntimeException("Stub!"); }
}

}

