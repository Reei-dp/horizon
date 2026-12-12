/*
 * Copyright (C) 2020 The Android Open Source Project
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
public class TextShaper {

TextShaper() { throw new RuntimeException("Stub!"); }

public static void shapeText(@android.annotation.NonNull java.lang.CharSequence text, int start, int count, @android.annotation.NonNull android.text.TextDirectionHeuristic dir, @android.annotation.NonNull android.text.TextPaint paint, @android.annotation.NonNull android.text.TextShaper.GlyphsConsumer consumer) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface GlyphsConsumer {

public void accept(int start, int count, @android.annotation.NonNull android.graphics.text.PositionedGlyphs glyphs, @android.annotation.NonNull android.text.TextPaint paint);
}

}

