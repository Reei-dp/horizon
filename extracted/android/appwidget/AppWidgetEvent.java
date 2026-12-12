/*
 * Copyright (C) 2025 The Android Open Source Project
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


package android.appwidget;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AppWidgetEvent implements android.os.Parcelable {

AppWidgetEvent() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getAppWidgetId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public int[] getClickedIds() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.time.Instant getEnd() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Rect getPosition() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public int[] getScrolledIds() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.time.Instant getStart() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.time.Duration getVisibleDuration() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.appwidget.AppWidgetEvent> CREATOR;
static { CREATOR = null; }
}

