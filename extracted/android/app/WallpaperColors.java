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
 * limitations under the License
 */


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class WallpaperColors implements android.os.Parcelable {

public WallpaperColors(@android.annotation.NonNull android.graphics.Color primaryColor, @android.annotation.Nullable android.graphics.Color secondaryColor, @android.annotation.Nullable android.graphics.Color tertiaryColor) { throw new RuntimeException("Stub!"); }

public WallpaperColors(@android.annotation.NonNull android.graphics.Color primaryColor, @android.annotation.Nullable android.graphics.Color secondaryColor, @android.annotation.Nullable android.graphics.Color tertiaryColor, int colorHints) { throw new RuntimeException("Stub!"); }

public WallpaperColors(android.os.Parcel parcel) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public static android.app.WallpaperColors fromBitmap(@android.annotation.NonNull android.graphics.Bitmap bitmap) { throw new RuntimeException("Stub!"); }

public static android.app.WallpaperColors fromDrawable(android.graphics.drawable.Drawable drawable) { throw new RuntimeException("Stub!"); }

public int getColorHints() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Color getPrimaryColor() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Color getSecondaryColor() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Color getTertiaryColor() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.WallpaperColors> CREATOR;
static { CREATOR = null; }

public static final int HINT_SUPPORTS_DARK_TEXT = 1; // 0x1

public static final int HINT_SUPPORTS_DARK_THEME = 2; // 0x2
}

