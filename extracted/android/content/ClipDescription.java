/**
 * Copyright (c) 2010, The Android Open Source Project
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


package android.content;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ClipDescription implements android.os.Parcelable {

public ClipDescription(android.content.ClipDescription o) { throw new RuntimeException("Stub!"); }

public ClipDescription(java.lang.CharSequence label, java.lang.String[] mimeTypes) { throw new RuntimeException("Stub!"); }

public static boolean compareMimeTypes(java.lang.String concreteType, java.lang.String desiredType) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public java.lang.String[] filterMimeTypes(java.lang.String mimeType) { throw new RuntimeException("Stub!"); }

public int getClassificationStatus() { throw new RuntimeException("Stub!"); }

public float getConfidenceScore(@android.annotation.NonNull java.lang.String entity) { throw new RuntimeException("Stub!"); }

public android.os.PersistableBundle getExtras() { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getLabel() { throw new RuntimeException("Stub!"); }

public java.lang.String getMimeType(int index) { throw new RuntimeException("Stub!"); }

public int getMimeTypeCount() { throw new RuntimeException("Stub!"); }

public long getTimestamp() { throw new RuntimeException("Stub!"); }

public boolean hasMimeType(java.lang.String mimeType) { throw new RuntimeException("Stub!"); }

public boolean isStyledText() { throw new RuntimeException("Stub!"); }

public void setExtras(android.os.PersistableBundle extras) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final int CLASSIFICATION_COMPLETE = 3; // 0x3

public static final int CLASSIFICATION_NOT_COMPLETE = 1; // 0x1

public static final int CLASSIFICATION_NOT_PERFORMED = 2; // 0x2

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.ClipDescription> CREATOR;
static { CREATOR = null; }

public static final java.lang.String EXTRA_IS_REMOTE_DEVICE = "android.content.extra.IS_REMOTE_DEVICE";

public static final java.lang.String EXTRA_IS_SENSITIVE = "android.content.extra.IS_SENSITIVE";

public static final java.lang.String MIMETYPE_TEXT_HTML = "text/html";

public static final java.lang.String MIMETYPE_TEXT_INTENT = "text/vnd.android.intent";

public static final java.lang.String MIMETYPE_TEXT_PLAIN = "text/plain";

public static final java.lang.String MIMETYPE_TEXT_URILIST = "text/uri-list";

public static final java.lang.String MIMETYPE_UNKNOWN = "application/octet-stream";
}

