/*
 * Copyright (C) 2020 The Android Open Source Project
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


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class VerifiedMotionEvent extends android.view.VerifiedInputEvent implements android.os.Parcelable {

VerifiedMotionEvent() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int getActionMasked() { throw new RuntimeException("Stub!"); }

public int getButtonState() { throw new RuntimeException("Stub!"); }

public long getDownTimeNanos() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.Boolean getFlag(int flag) { throw new RuntimeException("Stub!"); }

public int getMetaState() { throw new RuntimeException("Stub!"); }

public float getRawX() { throw new RuntimeException("Stub!"); }

public float getRawY() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.VerifiedMotionEvent> CREATOR;
static { CREATOR = null; }
}

