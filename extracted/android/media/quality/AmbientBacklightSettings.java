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


package android.media.quality;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AmbientBacklightSettings implements android.os.Parcelable {

public AmbientBacklightSettings(int source, int maxFps, int colorFormat, int horizontalZonesNumber, int verticalZonesNumber, boolean isLetterboxOmitted, int threshold) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getColorFormat() { throw new RuntimeException("Stub!"); }

public int getHorizontalZonesCount() { throw new RuntimeException("Stub!"); }

public int getMaxFps() { throw new RuntimeException("Stub!"); }

public int getSource() { throw new RuntimeException("Stub!"); }

public int getThreshold() { throw new RuntimeException("Stub!"); }

public int getVerticalZonesCount() { throw new RuntimeException("Stub!"); }

public boolean isLetterboxOmitted() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.quality.AmbientBacklightSettings> CREATOR;
static { CREATOR = null; }

public static final int SOURCE_AUDIO = 1; // 0x1

public static final int SOURCE_AUDIO_VIDEO = 3; // 0x3

public static final int SOURCE_NONE = 0; // 0x0

public static final int SOURCE_VIDEO = 2; // 0x2
}

