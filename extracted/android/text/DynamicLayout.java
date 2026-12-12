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


package android.text;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class DynamicLayout extends android.text.Layout {

@Deprecated
public DynamicLayout(@android.annotation.NonNull java.lang.CharSequence base, @android.annotation.NonNull android.text.TextPaint paint, int width, @android.annotation.NonNull android.text.Layout.Alignment align, float spacingmult, float spacingadd, boolean includepad) { super((java.lang.CharSequence)null, (android.text.TextPaint)null, 0, (android.text.Layout.Alignment)null, (float)0, (float)0); throw new RuntimeException("Stub!"); }

@Deprecated
public DynamicLayout(@android.annotation.NonNull java.lang.CharSequence base, @android.annotation.NonNull java.lang.CharSequence display, @android.annotation.NonNull android.text.TextPaint paint, int width, @android.annotation.NonNull android.text.Layout.Alignment align, float spacingmult, float spacingadd, boolean includepad) { super((java.lang.CharSequence)null, (android.text.TextPaint)null, 0, (android.text.Layout.Alignment)null, (float)0, (float)0); throw new RuntimeException("Stub!"); }

@Deprecated
public DynamicLayout(@android.annotation.NonNull java.lang.CharSequence base, @android.annotation.NonNull java.lang.CharSequence display, @android.annotation.NonNull android.text.TextPaint paint, int width, @android.annotation.NonNull android.text.Layout.Alignment align, float spacingmult, float spacingadd, boolean includepad, @android.annotation.Nullable android.text.TextUtils.TruncateAt ellipsize, int ellipsizedWidth) { super((java.lang.CharSequence)null, (android.text.TextPaint)null, 0, (android.text.Layout.Alignment)null, (float)0, (float)0); throw new RuntimeException("Stub!"); }

public int getBottomPadding() { throw new RuntimeException("Stub!"); }

public int getEllipsisCount(int line) { throw new RuntimeException("Stub!"); }

public int getEllipsisStart(int line) { throw new RuntimeException("Stub!"); }

public int getEllipsizedWidth() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.text.LineBreakConfig getLineBreakConfig() { throw new RuntimeException("Stub!"); }

public boolean getLineContainsTab(int line) { throw new RuntimeException("Stub!"); }

public int getLineCount() { throw new RuntimeException("Stub!"); }

public int getLineDescent(int line) { throw new RuntimeException("Stub!"); }

public final android.text.Layout.Directions getLineDirections(int line) { throw new RuntimeException("Stub!"); }

public int getLineStart(int line) { throw new RuntimeException("Stub!"); }

public int getLineTop(int line) { throw new RuntimeException("Stub!"); }

public int getParagraphDirection(int line) { throw new RuntimeException("Stub!"); }

public int getTopPadding() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.text.DynamicLayout.Builder obtain(@android.annotation.NonNull java.lang.CharSequence base, @android.annotation.NonNull android.text.TextPaint paint, int width) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setAlignment(@android.annotation.NonNull android.text.Layout.Alignment alignment) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setBreakStrategy(int breakStrategy) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setDisplayText(@android.annotation.NonNull java.lang.CharSequence display) { throw new RuntimeException("Stub!"); }

public android.text.DynamicLayout.Builder setEllipsize(@android.annotation.Nullable android.text.TextUtils.TruncateAt ellipsize) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setEllipsizedWidth(int ellipsizedWidth) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setHyphenationFrequency(int hyphenationFrequency) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setIncludePad(boolean includePad) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setJustificationMode(int justificationMode) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setLineBreakConfig(@android.annotation.NonNull android.graphics.text.LineBreakConfig lineBreakConfig) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setLineSpacing(float spacingAdd, float spacingMult) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setMinimumFontMetrics(@android.annotation.Nullable android.graphics.Paint.FontMetrics minimumFontMetrics) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setShiftDrawingOffsetForStartOverhang(boolean shiftDrawingOffsetForStartOverhang) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setTextDirection(@android.annotation.NonNull android.text.TextDirectionHeuristic textDir) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setUseBoundsForWidth(boolean useBoundsForWidth) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.DynamicLayout.Builder setUseLineSpacingFromFallbacks(boolean useLineSpacingFromFallbacks) { throw new RuntimeException("Stub!"); }
}

}

