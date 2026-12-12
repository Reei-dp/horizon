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


package android.view.displayhash;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class VerifiedDisplayHash implements android.os.Parcelable {

public VerifiedDisplayHash(long timeMillis, @android.annotation.NonNull android.graphics.Rect boundsInWindow, @android.annotation.NonNull java.lang.String hashAlgorithm, @android.annotation.NonNull byte[] imageHash) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Rect getBoundsInWindow() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getHashAlgorithm() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public byte[] getImageHash() { throw new RuntimeException("Stub!"); }

public long getTimeMillis() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.displayhash.VerifiedDisplayHash> CREATOR;
static { CREATOR = null; }
}

