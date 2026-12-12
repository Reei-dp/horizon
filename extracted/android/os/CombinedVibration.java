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


package android.os;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class CombinedVibration implements android.os.Parcelable {

CombinedVibration() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.os.CombinedVibration createParallel(@android.annotation.NonNull android.os.VibrationEffect effect) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.os.CombinedVibration.ParallelCombination startParallel() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.os.CombinedVibration> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class ParallelCombination {

ParallelCombination() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.CombinedVibration.ParallelCombination addVibrator(int vibratorId, @android.annotation.NonNull android.os.VibrationEffect effect) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.CombinedVibration combine() { throw new RuntimeException("Stub!"); }
}

}

