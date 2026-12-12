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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PictureInPictureParams implements android.os.Parcelable {

PictureInPictureParams() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.app.RemoteAction> getActions() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.util.Rational getAspectRatio() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.RemoteAction getCloseAction() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.util.Rational getExpandedAspectRatio() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Rect getSourceRectHint() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getSubtitle() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getTitle() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isAutoEnterEnabled() { throw new RuntimeException("Stub!"); }

public boolean isSeamlessResizeEnabled() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.PictureInPictureParams> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull android.app.PictureInPictureParams original) { throw new RuntimeException("Stub!"); }

public android.app.PictureInPictureParams build() { throw new RuntimeException("Stub!"); }

public android.app.PictureInPictureParams.Builder setActions(java.util.List<android.app.RemoteAction> actions) { throw new RuntimeException("Stub!"); }

public android.app.PictureInPictureParams.Builder setAspectRatio(android.util.Rational aspectRatio) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.PictureInPictureParams.Builder setAutoEnterEnabled(boolean autoEnterEnabled) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.PictureInPictureParams.Builder setCloseAction(@android.annotation.Nullable android.app.RemoteAction action) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.PictureInPictureParams.Builder setExpandedAspectRatio(@android.annotation.Nullable android.util.Rational expandedAspectRatio) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.PictureInPictureParams.Builder setSeamlessResizeEnabled(boolean seamlessResizeEnabled) { throw new RuntimeException("Stub!"); }

public android.app.PictureInPictureParams.Builder setSourceRectHint(android.graphics.Rect launchBounds) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.PictureInPictureParams.Builder setSubtitle(@android.annotation.Nullable java.lang.CharSequence subtitle) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.PictureInPictureParams.Builder setTitle(@android.annotation.Nullable java.lang.CharSequence title) { throw new RuntimeException("Stub!"); }
}

}

