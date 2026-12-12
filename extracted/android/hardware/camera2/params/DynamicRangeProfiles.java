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


package android.hardware.camera2.params;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class DynamicRangeProfiles {

public DynamicRangeProfiles(@android.annotation.NonNull long[] elements) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.Long> getProfileCaptureRequestConstraints(long profile) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.Long> getSupportedProfiles() { throw new RuntimeException("Stub!"); }

public boolean isExtraLatencyPresent(long profile) { throw new RuntimeException("Stub!"); }

public static final long DOLBY_VISION_10B_HDR_OEM = 64L; // 0x40L

public static final long DOLBY_VISION_10B_HDR_OEM_PO = 128L; // 0x80L

public static final long DOLBY_VISION_10B_HDR_REF = 16L; // 0x10L

public static final long DOLBY_VISION_10B_HDR_REF_PO = 32L; // 0x20L

public static final long DOLBY_VISION_8B_HDR_OEM = 1024L; // 0x400L

public static final long DOLBY_VISION_8B_HDR_OEM_PO = 2048L; // 0x800L

public static final long DOLBY_VISION_8B_HDR_REF = 256L; // 0x100L

public static final long DOLBY_VISION_8B_HDR_REF_PO = 512L; // 0x200L

public static final long HDR10 = 4L; // 0x4L

public static final long HDR10_PLUS = 8L; // 0x8L

public static final long HLG10 = 2L; // 0x2L

public static final long PUBLIC_MAX = 4096L; // 0x1000L

public static final long STANDARD = 1L; // 0x1L
}

