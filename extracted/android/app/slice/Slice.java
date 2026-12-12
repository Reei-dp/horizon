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


package android.app.slice;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public final class Slice implements android.os.Parcelable {

@Deprecated
protected Slice(android.os.Parcel in) { throw new RuntimeException("Stub!"); }

@Deprecated
public int describeContents() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.String> getHints() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.app.slice.SliceItem> getItems() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public android.app.slice.SliceSpec getSpec() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.Uri getUri() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isCallerNeeded() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated
public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated @android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.slice.Slice> CREATOR;
static { CREATOR = null; }

@Deprecated public static final java.lang.String EXTRA_RANGE_VALUE = "android.app.slice.extra.RANGE_VALUE";

@Deprecated public static final java.lang.String EXTRA_TOGGLE_STATE = "android.app.slice.extra.TOGGLE_STATE";

@Deprecated public static final java.lang.String HINT_ACTIONS = "actions";

@Deprecated public static final java.lang.String HINT_ERROR = "error";

@Deprecated public static final java.lang.String HINT_HORIZONTAL = "horizontal";

@Deprecated public static final java.lang.String HINT_KEYWORDS = "keywords";

@Deprecated public static final java.lang.String HINT_LARGE = "large";

@Deprecated public static final java.lang.String HINT_LAST_UPDATED = "last_updated";

@Deprecated public static final java.lang.String HINT_LIST = "list";

@Deprecated public static final java.lang.String HINT_LIST_ITEM = "list_item";

@Deprecated public static final java.lang.String HINT_NO_TINT = "no_tint";

@Deprecated public static final java.lang.String HINT_PARTIAL = "partial";

@Deprecated public static final java.lang.String HINT_PERMISSION_REQUEST = "permission_request";

@Deprecated public static final java.lang.String HINT_SEE_MORE = "see_more";

@Deprecated public static final java.lang.String HINT_SELECTED = "selected";

@Deprecated public static final java.lang.String HINT_SHORTCUT = "shortcut";

@Deprecated public static final java.lang.String HINT_SUMMARY = "summary";

@Deprecated public static final java.lang.String HINT_TITLE = "title";

@Deprecated public static final java.lang.String HINT_TTL = "ttl";

@Deprecated public static final java.lang.String SUBTYPE_COLOR = "color";

@Deprecated public static final java.lang.String SUBTYPE_CONTENT_DESCRIPTION = "content_description";

@Deprecated public static final java.lang.String SUBTYPE_LAYOUT_DIRECTION = "layout_direction";

@Deprecated public static final java.lang.String SUBTYPE_MAX = "max";

@Deprecated public static final java.lang.String SUBTYPE_MESSAGE = "message";

@Deprecated public static final java.lang.String SUBTYPE_MILLIS = "millis";

@Deprecated public static final java.lang.String SUBTYPE_PRIORITY = "priority";

@Deprecated public static final java.lang.String SUBTYPE_RANGE = "range";

@Deprecated public static final java.lang.String SUBTYPE_SOURCE = "source";

@Deprecated public static final java.lang.String SUBTYPE_TOGGLE = "toggle";

@Deprecated public static final java.lang.String SUBTYPE_VALUE = "value";
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Builder {

@Deprecated
public Builder(@android.annotation.NonNull android.app.slice.Slice.Builder parent) { throw new RuntimeException("Stub!"); }

@Deprecated
public Builder(@android.annotation.NonNull android.net.Uri uri, android.app.slice.SliceSpec spec) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addAction(@android.annotation.NonNull android.app.PendingIntent action, @android.annotation.NonNull android.app.slice.Slice s, @android.annotation.Nullable java.lang.String subType) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addBundle(android.os.Bundle bundle, @android.annotation.Nullable java.lang.String subType, java.util.List<java.lang.String> hints) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addHints(java.util.List<java.lang.String> hints) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addIcon(android.graphics.drawable.Icon icon, @android.annotation.Nullable java.lang.String subType, java.util.List<java.lang.String> hints) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addInt(int value, @android.annotation.Nullable java.lang.String subType, java.util.List<java.lang.String> hints) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addLong(long value, @android.annotation.Nullable java.lang.String subType, java.util.List<java.lang.String> hints) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addRemoteInput(android.app.RemoteInput remoteInput, @android.annotation.Nullable java.lang.String subType, java.util.List<java.lang.String> hints) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addSubSlice(@android.annotation.NonNull android.app.slice.Slice slice, @android.annotation.Nullable java.lang.String subType) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder addText(java.lang.CharSequence text, @android.annotation.Nullable java.lang.String subType, java.util.List<java.lang.String> hints) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice build() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.slice.Slice.Builder setCallerNeeded(boolean callerNeeded) { throw new RuntimeException("Stub!"); }
}

}

