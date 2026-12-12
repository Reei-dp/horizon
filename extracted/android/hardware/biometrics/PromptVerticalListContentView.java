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


package android.hardware.biometrics;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PromptVerticalListContentView implements android.os.Parcelable, android.hardware.biometrics.PromptContentView {

PromptVerticalListContentView() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getDescription() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.hardware.biometrics.PromptContentItem> getListItems() { throw new RuntimeException("Stub!"); }

public static int getMaxEachItemCharacterNumber() { throw new RuntimeException("Stub!"); }

public static int getMaxItemCount() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.hardware.biometrics.PromptVerticalListContentView> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.biometrics.PromptVerticalListContentView.Builder addListItem(@android.annotation.NonNull android.hardware.biometrics.PromptContentItem listItem) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.biometrics.PromptVerticalListContentView.Builder addListItem(@android.annotation.NonNull android.hardware.biometrics.PromptContentItem listItem, int index) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.biometrics.PromptVerticalListContentView build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.biometrics.PromptVerticalListContentView.Builder setDescription(@android.annotation.NonNull java.lang.String description) { throw new RuntimeException("Stub!"); }
}

}

