/*
 * Copyright (C) 2014 The Android Open Source Project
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


package android.media;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AudioDeviceInfo {

AudioDeviceInfo() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getAddress() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.media.AudioDescriptor> getAudioDescriptors() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.media.AudioProfile> getAudioProfiles() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getChannelCounts() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getChannelIndexMasks() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getChannelMasks() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getEncapsulationMetadataTypes() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getEncapsulationModes() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getEncodings() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getProductName() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getSampleRates() { throw new RuntimeException("Stub!"); }

public int getSpeakerLayoutChannelMask() { throw new RuntimeException("Stub!"); }

public int getType() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isSink() { throw new RuntimeException("Stub!"); }

public boolean isSource() { throw new RuntimeException("Stub!"); }

public static final int TYPE_AUX_LINE = 19; // 0x13

public static final int TYPE_BLE_BROADCAST = 30; // 0x1e

public static final int TYPE_BLE_HEADSET = 26; // 0x1a

public static final int TYPE_BLE_SPEAKER = 27; // 0x1b

public static final int TYPE_BLUETOOTH_A2DP = 8; // 0x8

public static final int TYPE_BLUETOOTH_SCO = 7; // 0x7

public static final int TYPE_BUILTIN_EARPIECE = 1; // 0x1

public static final int TYPE_BUILTIN_MIC = 15; // 0xf

public static final int TYPE_BUILTIN_SPEAKER = 2; // 0x2

public static final int TYPE_BUILTIN_SPEAKER_SAFE = 24; // 0x18

public static final int TYPE_BUS = 21; // 0x15

public static final int TYPE_DOCK = 13; // 0xd

public static final int TYPE_DOCK_ANALOG = 31; // 0x1f

public static final int TYPE_FM = 14; // 0xe

public static final int TYPE_FM_TUNER = 16; // 0x10

public static final int TYPE_HDMI = 9; // 0x9

public static final int TYPE_HDMI_ARC = 10; // 0xa

public static final int TYPE_HDMI_EARC = 29; // 0x1d

public static final int TYPE_HEARING_AID = 23; // 0x17

public static final int TYPE_IP = 20; // 0x14

public static final int TYPE_LINE_ANALOG = 5; // 0x5

public static final int TYPE_LINE_DIGITAL = 6; // 0x6

public static final int TYPE_MULTICHANNEL_GROUP = 32; // 0x20

public static final int TYPE_REMOTE_SUBMIX = 25; // 0x19

public static final int TYPE_TELEPHONY = 18; // 0x12

public static final int TYPE_TV_TUNER = 17; // 0x11

public static final int TYPE_UNKNOWN = 0; // 0x0

public static final int TYPE_USB_ACCESSORY = 12; // 0xc

public static final int TYPE_USB_DEVICE = 11; // 0xb

public static final int TYPE_USB_HEADSET = 22; // 0x16

public static final int TYPE_WIRED_HEADPHONES = 4; // 0x4

public static final int TYPE_WIRED_HEADSET = 3; // 0x3
}

