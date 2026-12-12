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
public class StaticLayout extends android.text.Layout {

@Deprecated
public StaticLayout(java.lang.CharSequence source, android.text.TextPaint paint, int width, android.text.Layout.Alignment align, float spacingmult, float spacingadd, boolean includepad) { super((java.lang.CharSequence)null, (android.text.TextPaint)null, 0, (android.text.Layout.Alignment)null, (float)0, (float)0); throw new RuntimeException("Stub!"); }

@Deprecated
public StaticLayout(java.lang.CharSequence source, int bufstart, int bufend, android.text.TextPaint paint, int outerwidth, android.text.Layout.Alignment align, float spacingmult, float spacingadd, boolean includepad) { super((java.lang.CharSequence)null, (android.text.TextPaint)null, 0, (android.text.Layout.Alignment)null, (float)0, (float)0); throw new RuntimeException("Stub!"); }

@Deprecated
public StaticLayout(java.lang.CharSequence source, int bufstart, int bufend, android.text.TextPaint paint, int outerwidth, android.text.Layout.Alignment align, float spacingmult, float spacingadd, boolean includepad, android.text.TextUtils.TruncateAt ellipsize, int ellipsizedWidth) { super((java.lang.CharSequence)null, (android.text.TextPaint)null, 0, (android.text.Layout.Alignment)null, (float)0, (float)0); throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.RectF computeDrawingBoundingBox() { throw new RuntimeException("Stub!"); }

public int getBottomPadding() { throw new RuntimeException("Stub!"); }

public int getEllipsisCount(int line) { throw new RuntimeException("Stub!"); }

public int getEllipsisStart(int line) { throw new RuntimeException("Stub!"); }

public boolean getLineContainsTab(int line) { throw new RuntimeException("Stub!"); }

public int getLineCount() { throw new RuntimeException("Stub!"); }

public int getLineDescent(int line) { throw new RuntimeException("Stub!"); }

public final android.text.Layout.Directions getLineDirections(int line) { throw new RuntimeException("Stub!"); }

public int getLineForVertical(int vertical) { throw new RuntimeException("Stub!"); }

public int getLineStart(int line) { throw new RuntimeException("Stub!"); }

public int getLineTop(int line) { throw new RuntimeException("Stub!"); }

public int getParagraphDirection(int line) { throw new RuntimeException("Stub!"); }

public int getTopPadding() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.text.StaticLayout.Builder obtain(@android.annotation.NonNull java.lang.CharSequence source, int start, int end, @android.annotation.NonNull android.text.TextPaint paint, int width) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setAlignment(@android.annotation.NonNull android.text.Layout.Alignment alignment) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setBreakStrategy(int breakStrategy) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setEllipsize(@android.annotation.Nullable android.text.TextUtils.TruncateAt ellipsize) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setEllipsizedWidth(int ellipsizedWidth) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setHyphenationFrequency(int hyphenationFrequency) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setIncludePad(boolean includePad) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setIndents(@android.annotation.Nullable int[] leftIndents, @android.annotation.Nullable int[] rightIndents) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setJustificationMode(int justificationMode) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setLineBreakConfig(@android.annotation.NonNull android.graphics.text.LineBreakConfig lineBreakConfig) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setLineSpacing(float spacingAdd, float spacingMult) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setMaxLines(int maxLines) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setMinimumFontMetrics(@android.annotation.Nullable android.graphics.Paint.FontMetrics minimumFontMetrics) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setShiftDrawingOffsetForStartOverhang(boolean shiftDrawingOffsetForStartOverhang) { throw new RuntimeException("Stub!"); }

public android.text.StaticLayout.Builder setText(java.lang.CharSequence source) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setTextDirection(@android.annotation.NonNull android.text.TextDirectionHeuristic textDir) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setUseBoundsForWidth(boolean useBoundsForWidth) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.StaticLayout.Builder setUseLineSpacingFromFallbacks(boolean useLineSpacingFromFallbacks) { throw new RuntimeException("Stub!"); }
}

}

