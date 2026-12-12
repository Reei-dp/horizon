/*
 * Copyright 2021 The Android Open Source Project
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


package android.media.tv.interactive;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TvInteractiveAppServiceInfo implements android.os.Parcelable {

public TvInteractiveAppServiceInfo(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.ComponentName component) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getCustomSupportedTypes() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.pm.ServiceInfo getServiceInfo() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int getSupportedTypes() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.tv.interactive.TvInteractiveAppServiceInfo> CREATOR;
static { CREATOR = null; }

public static final int INTERACTIVE_APP_TYPE_ATSC = 2; // 0x2

public static final int INTERACTIVE_APP_TYPE_GINGA = 4; // 0x4

public static final int INTERACTIVE_APP_TYPE_HBBTV = 1; // 0x1

public static final int INTERACTIVE_APP_TYPE_OTHER = -2147483648; // 0x80000000

public static final int INTERACTIVE_APP_TYPE_TARGETED_AD = 8; // 0x8
}

