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


package android.service.autofill;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class FillRequest implements android.os.Parcelable {

FillRequest() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.Bundle getClientState() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.IntentSender getDelayedFillIntentSender() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.service.autofill.FillContext> getFillContexts() { throw new RuntimeException("Stub!"); }

public int getFlags() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getHints() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.inputmethod.InlineSuggestionsRequest getInlineSuggestionsRequest() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.autofill.FillRequest> CREATOR;
static { CREATOR = null; }

public static final int FLAG_COMPATIBILITY_MODE_REQUEST = 2; // 0x2

public static final int FLAG_MANUAL_REQUEST = 1; // 0x1

@Deprecated public static final int FLAG_SUPPORTS_FILL_DIALOG = 64; // 0x40
}

