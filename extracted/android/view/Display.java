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


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Display {

Display() { throw new RuntimeException("Stub!"); }

public long getAppVsyncOffsetNanos() { throw new RuntimeException("Stub!"); }

public void getCurrentSizeRange(android.graphics.Point outSmallestSize, android.graphics.Point outLargestSize) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.DisplayCutout getCutout() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.hardware.display.DeviceProductInfo getDeviceProductInfo() { throw new RuntimeException("Stub!"); }

public int getDisplayId() { throw new RuntimeException("Stub!"); }

public int getFlags() { throw new RuntimeException("Stub!"); }

public android.view.Display.HdrCapabilities getHdrCapabilities() { throw new RuntimeException("Stub!"); }

public float getHdrSdrRatio() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getHeight() { throw new RuntimeException("Stub!"); }

public float getHighestHdrSdrRatio() { throw new RuntimeException("Stub!"); }

@Deprecated
public void getMetrics(android.util.DisplayMetrics outMetrics) { throw new RuntimeException("Stub!"); }

public android.view.Display.Mode getMode() { throw new RuntimeException("Stub!"); }

public java.lang.String getName() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getOrientation() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.OverlayProperties getOverlaySupport() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getPixelFormat() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.ColorSpace getPreferredWideGamutColorSpace() { throw new RuntimeException("Stub!"); }

public long getPresentationDeadlineNanos() { throw new RuntimeException("Stub!"); }

@Deprecated
public void getRealMetrics(android.util.DisplayMetrics outMetrics) { throw new RuntimeException("Stub!"); }

@Deprecated
public void getRealSize(android.graphics.Point outSize) { throw new RuntimeException("Stub!"); }

@Deprecated
public void getRectSize(android.graphics.Rect outSize) { throw new RuntimeException("Stub!"); }

public float getRefreshRate() { throw new RuntimeException("Stub!"); }

public int getRotation() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.RoundedCorner getRoundedCorner(int position) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.DisplayShape getShape() { throw new RuntimeException("Stub!"); }

@Deprecated
public void getSize(android.graphics.Point outSize) { throw new RuntimeException("Stub!"); }

public int getState() { throw new RuntimeException("Stub!"); }

public float getSuggestedFrameRate(int category) { throw new RuntimeException("Stub!"); }

public android.view.Display.Mode[] getSupportedModes() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] getSupportedRefreshRates() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getWidth() { throw new RuntimeException("Stub!"); }

public boolean hasArrSupport() { throw new RuntimeException("Stub!"); }

public boolean isHdr() { throw new RuntimeException("Stub!"); }

public boolean isHdrSdrRatioAvailable() { throw new RuntimeException("Stub!"); }

public boolean isMinimalPostProcessingSupported() { throw new RuntimeException("Stub!"); }

public boolean isValid() { throw new RuntimeException("Stub!"); }

public boolean isWideColorGamut() { throw new RuntimeException("Stub!"); }

public void registerHdrSdrRatioChangedListener(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<android.view.Display> listener) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void unregisterHdrSdrRatioChangedListener(@android.annotation.NonNull java.util.function.Consumer<android.view.Display> listener) { throw new RuntimeException("Stub!"); }

public static final int DEFAULT_DISPLAY = 0; // 0x0

public static final int FLAG_PRESENTATION = 8; // 0x8

public static final int FLAG_PRIVATE = 4; // 0x4

public static final int FLAG_ROUND = 16; // 0x10

public static final int FLAG_SECURE = 2; // 0x2

public static final int FLAG_SUPPORTS_PROTECTED_BUFFERS = 1; // 0x1

public static final int FRAME_RATE_CATEGORY_HIGH = 1; // 0x1

public static final int FRAME_RATE_CATEGORY_NORMAL = 0; // 0x0

public static final int INVALID_DISPLAY = -1; // 0xffffffff

public static final int STATE_DOZE = 3; // 0x3

public static final int STATE_DOZE_SUSPEND = 4; // 0x4

public static final int STATE_OFF = 1; // 0x1

public static final int STATE_ON = 2; // 0x2

public static final int STATE_ON_SUSPEND = 6; // 0x6

public static final int STATE_UNKNOWN = 0; // 0x0

public static final int STATE_VR = 5; // 0x5
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class HdrCapabilities implements android.os.Parcelable {

HdrCapabilities() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object other) { throw new RuntimeException("Stub!"); }

public float getDesiredMaxAverageLuminance() { throw new RuntimeException("Stub!"); }

public float getDesiredMaxLuminance() { throw new RuntimeException("Stub!"); }

public float getDesiredMinLuminance() { throw new RuntimeException("Stub!"); }

@Deprecated
public int[] getSupportedHdrTypes() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.Display.HdrCapabilities> CREATOR;
static { CREATOR = null; }

public static final int HDR_TYPE_DOLBY_VISION = 1; // 0x1

public static final int HDR_TYPE_HDR10 = 2; // 0x2

public static final int HDR_TYPE_HDR10_PLUS = 4; // 0x4

public static final int HDR_TYPE_HLG = 3; // 0x3

public static final int HDR_TYPE_INVALID = -1; // 0xffffffff

public static final float INVALID_LUMINANCE = -1.0f;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Mode implements android.os.Parcelable {

Mode() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object other) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] getAlternativeRefreshRates() { throw new RuntimeException("Stub!"); }

public int getModeId() { throw new RuntimeException("Stub!"); }

public int getPhysicalHeight() { throw new RuntimeException("Stub!"); }

public int getPhysicalWidth() { throw new RuntimeException("Stub!"); }

public float getRefreshRate() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getSupportedHdrTypes() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int parcelableFlags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.Display.Mode> CREATOR;
static { CREATOR = null; }
}

}

