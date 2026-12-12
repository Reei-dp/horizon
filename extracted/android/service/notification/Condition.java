/*
 * Copyright (c) 2014, The Android Open Source Project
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


package android.service.notification;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Condition implements android.os.Parcelable {

public Condition(android.net.Uri id, java.lang.String summary, int state) { throw new RuntimeException("Stub!"); }

public Condition(@android.annotation.Nullable android.net.Uri id, @android.annotation.Nullable java.lang.String summary, int state, int source) { throw new RuntimeException("Stub!"); }

public Condition(android.net.Uri id, java.lang.String summary, java.lang.String line1, java.lang.String line2, int icon, int state, int flags) { throw new RuntimeException("Stub!"); }

public Condition(@android.annotation.Nullable android.net.Uri id, @android.annotation.Nullable java.lang.String summary, @android.annotation.Nullable java.lang.String line1, @android.annotation.Nullable java.lang.String line2, int icon, int state, int source, int flags) { throw new RuntimeException("Stub!"); }

public Condition(android.os.Parcel source) { throw new RuntimeException("Stub!"); }

public android.service.notification.Condition copy() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public static boolean isValidId(android.net.Uri id, java.lang.String pkg) { throw new RuntimeException("Stub!"); }

public static android.net.Uri.Builder newId(android.content.Context context) { throw new RuntimeException("Stub!"); }

public static java.lang.String relevanceToString(int flags) { throw new RuntimeException("Stub!"); }

public static java.lang.String stateToString(int state) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.notification.Condition> CREATOR;
static { CREATOR = null; }

public static final int FLAG_RELEVANT_ALWAYS = 2; // 0x2

public static final int FLAG_RELEVANT_NOW = 1; // 0x1

public static final java.lang.String SCHEME = "condition";

public static final int SOURCE_CONTEXT = 3; // 0x3

public static final int SOURCE_SCHEDULE = 2; // 0x2

public static final int SOURCE_UNKNOWN = 0; // 0x0

public static final int SOURCE_USER_ACTION = 1; // 0x1

public static final int STATE_ERROR = 3; // 0x3

public static final int STATE_FALSE = 0; // 0x0

public static final int STATE_TRUE = 1; // 0x1

public static final int STATE_UNKNOWN = 2; // 0x2

public final int flags;
{ flags = 0; }

public final int icon;
{ icon = 0; }

public final android.net.Uri id;
{ id = null; }

public final java.lang.String line1;
{ line1 = null; }

public final java.lang.String line2;
{ line2 = null; }

public final int source;
{ source = 0; }

public final int state;
{ state = 0; }

public final java.lang.String summary;
{ summary = null; }
}

