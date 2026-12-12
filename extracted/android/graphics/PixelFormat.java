/*
 * Copyright (C) 2006 The Android Open Source Project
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


package android.graphics;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class PixelFormat {

public PixelFormat() { throw new RuntimeException("Stub!"); }

public static boolean formatHasAlpha(int format) { throw new RuntimeException("Stub!"); }

public static void getPixelFormatInfo(int format, android.graphics.PixelFormat info) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int A_8 = 8; // 0x8

@Deprecated public static final int JPEG = 256; // 0x100

@Deprecated public static final int LA_88 = 10; // 0xa

@Deprecated public static final int L_8 = 9; // 0x9

public static final int OPAQUE = -1; // 0xffffffff

public static final int RGBA_1010102 = 43; // 0x2b

@Deprecated public static final int RGBA_4444 = 7; // 0x7

@Deprecated public static final int RGBA_5551 = 6; // 0x6

public static final int RGBA_8888 = 1; // 0x1

public static final int RGBA_F16 = 22; // 0x16

public static final int RGBX_8888 = 2; // 0x2

@Deprecated public static final int RGB_332 = 11; // 0xb

public static final int RGB_565 = 4; // 0x4

public static final int RGB_888 = 3; // 0x3

public static final int TRANSLUCENT = -3; // 0xfffffffd

public static final int TRANSPARENT = -2; // 0xfffffffe

public static final int UNKNOWN = 0; // 0x0

@Deprecated public static final int YCbCr_420_SP = 17; // 0x11

@Deprecated public static final int YCbCr_422_I = 20; // 0x14

@Deprecated public static final int YCbCr_422_SP = 16; // 0x10

public int bitsPerPixel;

public int bytesPerPixel;
}

