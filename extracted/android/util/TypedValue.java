/*
 * Copyright (C) 2007 The Android Open Source Project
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


package android.util;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class TypedValue {

public TypedValue() { throw new RuntimeException("Stub!"); }

public static float applyDimension(int unit, float value, android.util.DisplayMetrics metrics) { throw new RuntimeException("Stub!"); }

public final java.lang.CharSequence coerceToString() { throw new RuntimeException("Stub!"); }

public static final java.lang.String coerceToString(int type, int data) { throw new RuntimeException("Stub!"); }

public static float complexToDimension(int data, android.util.DisplayMetrics metrics) { throw new RuntimeException("Stub!"); }

public static int complexToDimensionPixelOffset(int data, android.util.DisplayMetrics metrics) { throw new RuntimeException("Stub!"); }

public static int complexToDimensionPixelSize(int data, android.util.DisplayMetrics metrics) { throw new RuntimeException("Stub!"); }

public static float complexToFloat(int complex) { throw new RuntimeException("Stub!"); }

public static float complexToFraction(int data, float base, float pbase) { throw new RuntimeException("Stub!"); }

public static float convertDimensionToPixels(int unitToConvertFrom, float value, @android.annotation.NonNull android.util.DisplayMetrics metrics) { throw new RuntimeException("Stub!"); }

public static float convertPixelsToDimension(int unitToConvertTo, float pixelValue, @android.annotation.NonNull android.util.DisplayMetrics metrics) { throw new RuntimeException("Stub!"); }

public static float deriveDimension(int unitToConvertTo, float pixelValue, @android.annotation.NonNull android.util.DisplayMetrics metrics) { throw new RuntimeException("Stub!"); }

public int getComplexUnit() { throw new RuntimeException("Stub!"); }

public float getDimension(android.util.DisplayMetrics metrics) { throw new RuntimeException("Stub!"); }

public final float getFloat() { throw new RuntimeException("Stub!"); }

public float getFraction(float base, float pbase) { throw new RuntimeException("Stub!"); }

public boolean isColorType() { throw new RuntimeException("Stub!"); }

public void setTo(android.util.TypedValue other) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public static final int COMPLEX_MANTISSA_MASK = 16777215; // 0xffffff

public static final int COMPLEX_MANTISSA_SHIFT = 8; // 0x8

public static final int COMPLEX_RADIX_0p23 = 3; // 0x3

public static final int COMPLEX_RADIX_16p7 = 1; // 0x1

public static final int COMPLEX_RADIX_23p0 = 0; // 0x0

public static final int COMPLEX_RADIX_8p15 = 2; // 0x2

public static final int COMPLEX_RADIX_MASK = 3; // 0x3

public static final int COMPLEX_RADIX_SHIFT = 4; // 0x4

public static final int COMPLEX_UNIT_DIP = 1; // 0x1

public static final int COMPLEX_UNIT_FRACTION = 0; // 0x0

public static final int COMPLEX_UNIT_FRACTION_PARENT = 1; // 0x1

public static final int COMPLEX_UNIT_IN = 4; // 0x4

public static final int COMPLEX_UNIT_MASK = 15; // 0xf

public static final int COMPLEX_UNIT_MM = 5; // 0x5

public static final int COMPLEX_UNIT_PT = 3; // 0x3

public static final int COMPLEX_UNIT_PX = 0; // 0x0

public static final int COMPLEX_UNIT_SHIFT = 0; // 0x0

public static final int COMPLEX_UNIT_SP = 2; // 0x2

public static final int DATA_NULL_EMPTY = 1; // 0x1

public static final int DATA_NULL_UNDEFINED = 0; // 0x0

public static final int DENSITY_DEFAULT = 0; // 0x0

public static final int DENSITY_NONE = 65535; // 0xffff

public static final int TYPE_ATTRIBUTE = 2; // 0x2

public static final int TYPE_DIMENSION = 5; // 0x5

public static final int TYPE_FIRST_COLOR_INT = 28; // 0x1c

public static final int TYPE_FIRST_INT = 16; // 0x10

public static final int TYPE_FLOAT = 4; // 0x4

public static final int TYPE_FRACTION = 6; // 0x6

public static final int TYPE_INT_BOOLEAN = 18; // 0x12

public static final int TYPE_INT_COLOR_ARGB4 = 30; // 0x1e

public static final int TYPE_INT_COLOR_ARGB8 = 28; // 0x1c

public static final int TYPE_INT_COLOR_RGB4 = 31; // 0x1f

public static final int TYPE_INT_COLOR_RGB8 = 29; // 0x1d

public static final int TYPE_INT_DEC = 16; // 0x10

public static final int TYPE_INT_HEX = 17; // 0x11

public static final int TYPE_LAST_COLOR_INT = 31; // 0x1f

public static final int TYPE_LAST_INT = 31; // 0x1f

public static final int TYPE_NULL = 0; // 0x0

public static final int TYPE_REFERENCE = 1; // 0x1

public static final int TYPE_STRING = 3; // 0x3

public int assetCookie;

public int changingConfigurations = -1; // 0xffffffff

public int data;

public int density;

public int resourceId;

public int sourceResourceId;

public java.lang.CharSequence string;

public int type;
}

