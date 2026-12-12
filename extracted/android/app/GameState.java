/*
 * Copyright (C) 2021 The Android Open Source Project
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
public final class GameState implements android.os.Parcelable {

public GameState(boolean isLoading, int mode) { throw new RuntimeException("Stub!"); }

public GameState(boolean isLoading, int mode, int label, int quality) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getLabel() { throw new RuntimeException("Stub!"); }

public int getMode() { throw new RuntimeException("Stub!"); }

public int getQuality() { throw new RuntimeException("Stub!"); }

public boolean isLoading() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel parcel, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.GameState> CREATOR;
static { CREATOR = null; }

public static final int MODE_CONTENT = 4; // 0x4

public static final int MODE_GAMEPLAY_INTERRUPTIBLE = 2; // 0x2

public static final int MODE_GAMEPLAY_UNINTERRUPTIBLE = 3; // 0x3

public static final int MODE_NONE = 1; // 0x1

public static final int MODE_UNKNOWN = 0; // 0x0
}

