/*
 * Copyright (C) 2024 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package android.hardware;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class LutProperties {

LutProperties() { throw new RuntimeException("Stub!"); }

public int getDimension() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getSamplingKeys() { throw new RuntimeException("Stub!"); }

public int getSize() { throw new RuntimeException("Stub!"); }

public static final int ONE_DIMENSION = 1; // 0x1

public static final int SAMPLING_KEY_CIE_Y = 2; // 0x2

public static final int SAMPLING_KEY_MAX_RGB = 1; // 0x1

public static final int SAMPLING_KEY_RGB = 0; // 0x0

public static final int THREE_DIMENSION = 3; // 0x3
}

