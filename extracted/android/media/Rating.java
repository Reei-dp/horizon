/*
 * Copyright (C) 2013 The Android Open Source Project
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
public final class Rating implements android.os.Parcelable {

Rating() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public float getPercentRating() { throw new RuntimeException("Stub!"); }

public int getRatingStyle() { throw new RuntimeException("Stub!"); }

public float getStarRating() { throw new RuntimeException("Stub!"); }

public boolean hasHeart() { throw new RuntimeException("Stub!"); }

public boolean isRated() { throw new RuntimeException("Stub!"); }

public boolean isThumbUp() { throw new RuntimeException("Stub!"); }

public static android.media.Rating newHeartRating(boolean hasHeart) { throw new RuntimeException("Stub!"); }

public static android.media.Rating newPercentageRating(float percent) { throw new RuntimeException("Stub!"); }

public static android.media.Rating newStarRating(int starRatingStyle, float starRating) { throw new RuntimeException("Stub!"); }

public static android.media.Rating newThumbRating(boolean thumbIsUp) { throw new RuntimeException("Stub!"); }

public static android.media.Rating newUnratedRating(int ratingStyle) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.Rating> CREATOR;
static { CREATOR = null; }

public static final int RATING_3_STARS = 3; // 0x3

public static final int RATING_4_STARS = 4; // 0x4

public static final int RATING_5_STARS = 5; // 0x5

public static final int RATING_HEART = 1; // 0x1

public static final int RATING_NONE = 0; // 0x0

public static final int RATING_PERCENTAGE = 6; // 0x6

public static final int RATING_THUMB_UP_DOWN = 2; // 0x2
}

