/*
 * Copyright (C) 2023 The Android Open Source Project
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
public final class Gainmap implements android.os.Parcelable {

public Gainmap(@android.annotation.NonNull android.graphics.Bitmap gainmapContents) { throw new RuntimeException("Stub!"); }

public Gainmap(@android.annotation.NonNull android.graphics.Gainmap gainmap, @android.annotation.NonNull android.graphics.Bitmap gainmapContents) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.ColorSpace getAlternativeImagePrimaries() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float getDisplayRatioForFullHdr() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] getEpsilonHdr() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] getEpsilonSdr() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Bitmap getGainmapContents() { throw new RuntimeException("Stub!"); }

public int getGainmapDirection() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] getGamma() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float getMinDisplayRatioForHdrTransition() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] getRatioMax() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] getRatioMin() { throw new RuntimeException("Stub!"); }

public void setAlternativeImagePrimaries(@android.annotation.Nullable android.graphics.ColorSpace colorSpace) { throw new RuntimeException("Stub!"); }

public void setDisplayRatioForFullHdr(float max) { throw new RuntimeException("Stub!"); }

public void setEpsilonHdr(float r, float g, float b) { throw new RuntimeException("Stub!"); }

public void setEpsilonSdr(float r, float g, float b) { throw new RuntimeException("Stub!"); }

public void setGainmapContents(@android.annotation.NonNull android.graphics.Bitmap bitmap) { throw new RuntimeException("Stub!"); }

public void setGainmapDirection(int direction) { throw new RuntimeException("Stub!"); }

public void setGamma(float r, float g, float b) { throw new RuntimeException("Stub!"); }

public void setMinDisplayRatioForHdrTransition(float min) { throw new RuntimeException("Stub!"); }

public void setRatioMax(float r, float g, float b) { throw new RuntimeException("Stub!"); }

public void setRatioMin(float r, float g, float b) { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.graphics.Gainmap> CREATOR;
static { CREATOR = null; }

public static final int GAINMAP_DIRECTION_HDR_TO_SDR = 1; // 0x1

public static final int GAINMAP_DIRECTION_SDR_TO_HDR = 0; // 0x0
}

