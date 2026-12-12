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


package android.text.style;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class ReplacementSpan extends android.text.style.MetricAffectingSpan {

public ReplacementSpan() { throw new RuntimeException("Stub!"); }

public abstract void draw(@android.annotation.NonNull android.graphics.Canvas canvas, java.lang.CharSequence text, int start, int end, float x, int top, int y, int bottom, @android.annotation.NonNull android.graphics.Paint paint);

@android.annotation.Nullable
public java.lang.CharSequence getContentDescription() { throw new RuntimeException("Stub!"); }

public abstract int getSize(@android.annotation.NonNull android.graphics.Paint paint, java.lang.CharSequence text, int start, int end, @android.annotation.Nullable android.graphics.Paint.FontMetricsInt fm);

public void setContentDescription(@android.annotation.Nullable java.lang.CharSequence contentDescription) { throw new RuntimeException("Stub!"); }

public void updateDrawState(android.text.TextPaint ds) { throw new RuntimeException("Stub!"); }

public void updateMeasureState(android.text.TextPaint p) { throw new RuntimeException("Stub!"); }
}

