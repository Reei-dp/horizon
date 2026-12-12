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


package android.app.wallpaper;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class WallpaperDescription implements android.os.Parcelable {

WallpaperDescription() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.ComponentName getComponent() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.PersistableBundle getContent() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getContextDescription() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.net.Uri getContextUri() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.CharSequence> getDescription() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.net.Uri getThumbnail() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getTitle() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription.Builder toBuilder() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.wallpaper.WallpaperDescription> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription.Builder setContent(@android.annotation.NonNull android.os.PersistableBundle content) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription.Builder setContextDescription(@android.annotation.Nullable java.lang.CharSequence contextDescription) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription.Builder setContextUri(@android.annotation.Nullable android.net.Uri contextUri) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription.Builder setDescription(@android.annotation.NonNull java.util.List<java.lang.CharSequence> description) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription.Builder setId(@android.annotation.Nullable java.lang.String id) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription.Builder setThumbnail(@android.annotation.Nullable android.net.Uri thumbnail) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.wallpaper.WallpaperDescription.Builder setTitle(@android.annotation.Nullable java.lang.CharSequence title) { throw new RuntimeException("Stub!"); }
}

}

