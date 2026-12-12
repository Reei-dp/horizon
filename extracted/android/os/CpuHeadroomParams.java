/*
 * Copyright (C) 2024 The Android Open Source Project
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
public final class CpuHeadroomParams {

CpuHeadroomParams() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int getCalculationType() { throw new RuntimeException("Stub!"); }

public long getCalculationWindowMillis() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getTids() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.CpuHeadroomParams.Builder toBuilder() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public static final int CPU_HEADROOM_CALCULATION_TYPE_AVERAGE = 1; // 0x1

public static final int CPU_HEADROOM_CALCULATION_TYPE_MIN = 0; // 0x0
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull android.os.CpuHeadroomParams params) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.CpuHeadroomParams build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.CpuHeadroomParams.Builder setCalculationType(int calculationType) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.CpuHeadroomParams.Builder setCalculationWindowMillis(int windowMillis) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.CpuHeadroomParams.Builder setTids(@android.annotation.NonNull int... tids) { throw new RuntimeException("Stub!"); }
}

}

