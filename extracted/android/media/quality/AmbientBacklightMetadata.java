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
public final class AmbientBacklightMetadata implements android.os.Parcelable {

public AmbientBacklightMetadata(@android.annotation.NonNull java.lang.String packageName, int compressAlgorithm, int source, int colorFormat, int horizontalZonesNumber, int verticalZonesNumber, @android.annotation.NonNull int[] zonesColors) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getColorFormat() { throw new RuntimeException("Stub!"); }

public int getCompressionAlgorithm() { throw new RuntimeException("Stub!"); }

public int getHorizontalZonesCount() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getPackageName() { throw new RuntimeException("Stub!"); }

public int getSource() { throw new RuntimeException("Stub!"); }

public int getVerticalZonesCount() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getZoneColors() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final int ALGORITHM_NONE = 0; // 0x0

public static final int ALGORITHM_RLE = 1; // 0x1

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.quality.AmbientBacklightMetadata> CREATOR;
static { CREATOR = null; }
}

