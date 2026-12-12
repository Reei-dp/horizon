/*
 * Copyright (C) 2023 The Android Open Source Project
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


package android.service.notification;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ZenDeviceEffects implements android.os.Parcelable {

ZenDeviceEffects() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean shouldDimWallpaper() { throw new RuntimeException("Stub!"); }

public boolean shouldDisplayGrayscale() { throw new RuntimeException("Stub!"); }

public boolean shouldSuppressAmbientDisplay() { throw new RuntimeException("Stub!"); }

public boolean shouldUseNightMode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.notification.ZenDeviceEffects> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull android.service.notification.ZenDeviceEffects zenDeviceEffects) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.notification.ZenDeviceEffects build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.notification.ZenDeviceEffects.Builder setShouldDimWallpaper(boolean dimWallpaper) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.notification.ZenDeviceEffects.Builder setShouldDisplayGrayscale(boolean grayscale) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.notification.ZenDeviceEffects.Builder setShouldSuppressAmbientDisplay(boolean suppressAmbientDisplay) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.notification.ZenDeviceEffects.Builder setShouldUseNightMode(boolean nightMode) { throw new RuntimeException("Stub!"); }
}

}

