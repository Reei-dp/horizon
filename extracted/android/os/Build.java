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


package android.os;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class Build {

public Build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static java.util.List<android.os.Build.Partition> getFingerprintedPartitions() { throw new RuntimeException("Stub!"); }

public static int getMajorSdkVersion(int sdkIntFull) { throw new RuntimeException("Stub!"); }

public static int getMinorSdkVersion(int sdkIntFull) { throw new RuntimeException("Stub!"); }

public static java.lang.String getRadioVersion() { throw new RuntimeException("Stub!"); }

public static java.lang.String getSerial() { throw new RuntimeException("Stub!"); }

public static final java.lang.String BOARD;
static { BOARD = null; }

public static final java.lang.String BOOTLOADER;
static { BOOTLOADER = null; }

public static final java.lang.String BRAND;
static { BRAND = null; }

@Deprecated public static final java.lang.String CPU_ABI;
static { CPU_ABI = null; }

@Deprecated public static final java.lang.String CPU_ABI2;
static { CPU_ABI2 = null; }

public static final java.lang.String DEVICE;
static { DEVICE = null; }

public static final java.lang.String DISPLAY;
static { DISPLAY = null; }

public static final java.lang.String FINGERPRINT;
static { FINGERPRINT = null; }

public static final java.lang.String HARDWARE;
static { HARDWARE = null; }

public static final java.lang.String HOST;
static { HOST = null; }

public static final java.lang.String ID;
static { ID = null; }

public static final java.lang.String MANUFACTURER;
static { MANUFACTURER = null; }

public static final java.lang.String MODEL;
static { MODEL = null; }

@android.annotation.NonNull public static final java.lang.String ODM_SKU;
static { ODM_SKU = null; }

public static final java.lang.String PRODUCT;
static { PRODUCT = null; }

@Deprecated public static final java.lang.String RADIO;
static { RADIO = null; }

@Deprecated public static final java.lang.String SERIAL;
static { SERIAL = null; }

@android.annotation.NonNull public static final java.lang.String SKU;
static { SKU = null; }

@android.annotation.NonNull public static final java.lang.String SOC_MANUFACTURER;
static { SOC_MANUFACTURER = null; }

@android.annotation.NonNull public static final java.lang.String SOC_MODEL;
static { SOC_MODEL = null; }

public static final java.lang.String[] SUPPORTED_32_BIT_ABIS;
static { SUPPORTED_32_BIT_ABIS = null; }

public static final java.lang.String[] SUPPORTED_64_BIT_ABIS;
static { SUPPORTED_64_BIT_ABIS = null; }

public static final java.lang.String[] SUPPORTED_ABIS;
static { SUPPORTED_ABIS = null; }

public static final java.lang.String TAGS;
static { TAGS = null; }

public static final long TIME;
static { TIME = 0; }

public static final java.lang.String TYPE;
static { TYPE = null; }

public static final java.lang.String UNKNOWN = "unknown";

public static final java.lang.String USER;
static { USER = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Partition {

Partition() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public long getBuildTimeMillis() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getFingerprint() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getName() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public static final java.lang.String PARTITION_NAME_SYSTEM = "system";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class VERSION {

public VERSION() { throw new RuntimeException("Stub!"); }

public static final java.lang.String BASE_OS;
static { BASE_OS = null; }

public static final java.lang.String CODENAME;
static { CODENAME = null; }

public static final java.lang.String INCREMENTAL;
static { INCREMENTAL = null; }

public static final int MEDIA_PERFORMANCE_CLASS;
static { MEDIA_PERFORMANCE_CLASS = 0; }

public static final int PREVIEW_SDK_INT;
static { PREVIEW_SDK_INT = 0; }

public static final java.lang.String RELEASE;
static { RELEASE = null; }

@android.annotation.NonNull public static final java.lang.String RELEASE_OR_CODENAME;
static { RELEASE_OR_CODENAME = null; }

@android.annotation.NonNull public static final java.lang.String RELEASE_OR_PREVIEW_DISPLAY;
static { RELEASE_OR_PREVIEW_DISPLAY = null; }

@Deprecated public static final java.lang.String SDK;
static { SDK = null; }

public static final int SDK_INT;
static { SDK_INT = 0; }

public static final int SDK_INT_FULL;
static { SDK_INT_FULL = 0; }

public static final java.lang.String SECURITY_PATCH;
static { SECURITY_PATCH = null; }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class VERSION_CODES {

public VERSION_CODES() { throw new RuntimeException("Stub!"); }

public static final int BAKLAVA = 36; // 0x24

public static final int BASE = 1; // 0x1

public static final int BASE_1_1 = 2; // 0x2

public static final int CUPCAKE = 3; // 0x3

public static final int CUR_DEVELOPMENT = 10000; // 0x2710

public static final int DONUT = 4; // 0x4

public static final int ECLAIR = 5; // 0x5

public static final int ECLAIR_0_1 = 6; // 0x6

public static final int ECLAIR_MR1 = 7; // 0x7

public static final int FROYO = 8; // 0x8

public static final int GINGERBREAD = 9; // 0x9

public static final int GINGERBREAD_MR1 = 10; // 0xa

public static final int HONEYCOMB = 11; // 0xb

public static final int HONEYCOMB_MR1 = 12; // 0xc

public static final int HONEYCOMB_MR2 = 13; // 0xd

public static final int ICE_CREAM_SANDWICH = 14; // 0xe

public static final int ICE_CREAM_SANDWICH_MR1 = 15; // 0xf

public static final int JELLY_BEAN = 16; // 0x10

public static final int JELLY_BEAN_MR1 = 17; // 0x11

public static final int JELLY_BEAN_MR2 = 18; // 0x12

public static final int KITKAT = 19; // 0x13

public static final int KITKAT_WATCH = 20; // 0x14

public static final int LOLLIPOP = 21; // 0x15

public static final int LOLLIPOP_MR1 = 22; // 0x16

public static final int M = 23; // 0x17

public static final int N = 24; // 0x18

public static final int N_MR1 = 25; // 0x19

public static final int O = 26; // 0x1a

public static final int O_MR1 = 27; // 0x1b

public static final int P = 28; // 0x1c

public static final int Q = 29; // 0x1d

public static final int R = 30; // 0x1e

public static final int S = 31; // 0x1f

public static final int S_V2 = 32; // 0x20

public static final int TIRAMISU = 33; // 0x21

public static final int UPSIDE_DOWN_CAKE = 34; // 0x22

public static final int VANILLA_ICE_CREAM = 35; // 0x23
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class VERSION_CODES_FULL {

VERSION_CODES_FULL() { throw new RuntimeException("Stub!"); }

public static final int BAKLAVA = 3600000; // 0x36ee80

public static final int BASE = 100000; // 0x186a0

public static final int BASE_1_1 = 200000; // 0x30d40

public static final int CUPCAKE = 300000; // 0x493e0

public static final int DONUT = 400000; // 0x61a80

public static final int ECLAIR = 500000; // 0x7a120

public static final int ECLAIR_0_1 = 600000; // 0x927c0

public static final int ECLAIR_MR1 = 700000; // 0xaae60

public static final int FROYO = 800000; // 0xc3500

public static final int GINGERBREAD = 900000; // 0xdbba0

public static final int GINGERBREAD_MR1 = 1000000; // 0xf4240

public static final int HONEYCOMB = 1100000; // 0x10c8e0

public static final int HONEYCOMB_MR1 = 1200000; // 0x124f80

public static final int HONEYCOMB_MR2 = 1300000; // 0x13d620

public static final int ICE_CREAM_SANDWICH = 1400000; // 0x155cc0

public static final int ICE_CREAM_SANDWICH_MR1 = 1500000; // 0x16e360

public static final int JELLY_BEAN = 1600000; // 0x186a00

public static final int JELLY_BEAN_MR1 = 1700000; // 0x19f0a0

public static final int JELLY_BEAN_MR2 = 1800000; // 0x1b7740

public static final int KITKAT = 1900000; // 0x1cfde0

public static final int KITKAT_WATCH = 2000000; // 0x1e8480

public static final int LOLLIPOP = 2100000; // 0x200b20

public static final int LOLLIPOP_MR1 = 2200000; // 0x2191c0

public static final int M = 2300000; // 0x231860

public static final int N = 2400000; // 0x249f00

public static final int N_MR1 = 2500000; // 0x2625a0

public static final int O = 2600000; // 0x27ac40

public static final int O_MR1 = 2700000; // 0x2932e0

public static final int P = 2800000; // 0x2ab980

public static final int Q = 2900000; // 0x2c4020

public static final int R = 3000000; // 0x2dc6c0

public static final int S = 3100000; // 0x2f4d60

public static final int S_V2 = 3200000; // 0x30d400

public static final int TIRAMISU = 3300000; // 0x325aa0

public static final int UPSIDE_DOWN_CAKE = 3400000; // 0x33e140

public static final int VANILLA_ICE_CREAM = 3500000; // 0x3567e0
}

}

