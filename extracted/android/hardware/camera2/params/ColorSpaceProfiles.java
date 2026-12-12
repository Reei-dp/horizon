/*
 * Copyright (C) 2022 The Android Open Source Project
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


package android.hardware.camera2.params;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ColorSpaceProfiles {

public ColorSpaceProfiles(@android.annotation.NonNull long[] elements) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<android.graphics.ColorSpace.Named> getSupportedColorSpaces(int imageFormat) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<android.graphics.ColorSpace.Named> getSupportedColorSpacesForDynamicRange(int imageFormat, long dynamicRangeProfile) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.Long> getSupportedDynamicRangeProfiles(@android.annotation.NonNull android.graphics.ColorSpace.Named colorSpace, int imageFormat) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.Integer> getSupportedImageFormatsForColorSpace(@android.annotation.NonNull android.graphics.ColorSpace.Named colorSpace) { throw new RuntimeException("Stub!"); }

public static final int UNSPECIFIED = -1; // 0xffffffff
}

