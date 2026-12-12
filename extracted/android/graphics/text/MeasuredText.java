/*
 * Copyright (C) 2010 The Android Open Source Project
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


package android.graphics.text;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class MeasuredText {

MeasuredText() { throw new RuntimeException("Stub!"); }

public void getBounds(int start, int end, @android.annotation.NonNull android.graphics.Rect rect) { throw new RuntimeException("Stub!"); }

public float getCharWidthAt(int offset) { throw new RuntimeException("Stub!"); }

public void getFontMetricsInt(int start, int end, @android.annotation.NonNull android.graphics.Paint.FontMetricsInt outMetrics) { throw new RuntimeException("Stub!"); }

public float getWidth(int start, int end) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.graphics.text.MeasuredText text) { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull char[] text) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.text.MeasuredText.Builder appendReplacementRun(@android.annotation.NonNull android.graphics.Paint paint, int length, float width) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.text.MeasuredText.Builder appendStyleRun(@android.annotation.NonNull android.graphics.Paint paint, @android.annotation.Nullable android.graphics.text.LineBreakConfig lineBreakConfig, int length, boolean isRtl) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.text.MeasuredText.Builder appendStyleRun(@android.annotation.NonNull android.graphics.Paint paint, int length, boolean isRtl) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.text.MeasuredText build() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.graphics.text.MeasuredText.Builder setComputeHyphenation(boolean computeHyphenation) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.text.MeasuredText.Builder setComputeHyphenation(int mode) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.text.MeasuredText.Builder setComputeLayout(boolean computeLayout) { throw new RuntimeException("Stub!"); }

public static final int HYPHENATION_MODE_FAST = 2; // 0x2

public static final int HYPHENATION_MODE_NONE = 0; // 0x0

public static final int HYPHENATION_MODE_NORMAL = 1; // 0x1
}

}

