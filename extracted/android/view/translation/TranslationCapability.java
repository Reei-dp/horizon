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


package android.view.translation;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TranslationCapability implements android.os.Parcelable {

TranslationCapability() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationSpec getSourceSpec() { throw new RuntimeException("Stub!"); }

public int getState() { throw new RuntimeException("Stub!"); }

public int getSupportedTranslationFlags() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.translation.TranslationSpec getTargetSpec() { throw new RuntimeException("Stub!"); }

public boolean isUiTranslationEnabled() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.translation.TranslationCapability> CREATOR;
static { CREATOR = null; }

public static final int STATE_AVAILABLE_TO_DOWNLOAD = 1; // 0x1

public static final int STATE_DOWNLOADING = 2; // 0x2

public static final int STATE_NOT_AVAILABLE = 4; // 0x4

public static final int STATE_ON_DEVICE = 3; // 0x3
}

