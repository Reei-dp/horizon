/*
 * Copyright (C) 2008 The Android Open Source Project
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


package android.text.style;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class TextAppearanceSpan extends android.text.style.MetricAffectingSpan implements android.text.ParcelableSpan {

public TextAppearanceSpan(android.content.Context context, int appearance) { throw new RuntimeException("Stub!"); }

public TextAppearanceSpan(android.content.Context context, int appearance, int colorList) { throw new RuntimeException("Stub!"); }

public TextAppearanceSpan(android.os.Parcel src) { throw new RuntimeException("Stub!"); }

public TextAppearanceSpan(java.lang.String family, int style, int size, android.content.res.ColorStateList color, android.content.res.ColorStateList linkColor) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public java.lang.String getFamily() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getFontFeatureSettings() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getFontVariationSettings() { throw new RuntimeException("Stub!"); }

public float getLetterSpacing() { throw new RuntimeException("Stub!"); }

public android.content.res.ColorStateList getLinkTextColor() { throw new RuntimeException("Stub!"); }

public int getShadowColor() { throw new RuntimeException("Stub!"); }

public float getShadowDx() { throw new RuntimeException("Stub!"); }

public float getShadowDy() { throw new RuntimeException("Stub!"); }

public float getShadowRadius() { throw new RuntimeException("Stub!"); }

public int getSpanTypeId() { throw new RuntimeException("Stub!"); }

public android.content.res.ColorStateList getTextColor() { throw new RuntimeException("Stub!"); }

public int getTextFontWeight() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.LocaleList getTextLocales() { throw new RuntimeException("Stub!"); }

public int getTextSize() { throw new RuntimeException("Stub!"); }

public int getTextStyle() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Typeface getTypeface() { throw new RuntimeException("Stub!"); }

public boolean isElegantTextHeight() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void updateDrawState(android.text.TextPaint ds) { throw new RuntimeException("Stub!"); }

public void updateMeasureState(android.text.TextPaint ds) { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }
}

