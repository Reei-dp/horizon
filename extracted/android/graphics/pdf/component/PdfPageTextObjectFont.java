/*
 * Copyright (C) 2025 The Android Open Source Project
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


package android.graphics.pdf.component;


/**
 * Represents the font attributes of a {@link android.graphics.pdf.component.PdfPageTextObject PdfPageTextObject}.
 * This class encapsulates the attributes font family, boldness and italic styling.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class PdfPageTextObjectFont {

/**
 * Creates a new {@link android.graphics.pdf.component.PdfPageTextObjectFont PdfPageTextObjectFont} by copying attributes from the another
 * {@link android.graphics.pdf.component.PdfPageTextObjectFont PdfPageTextObjectFont} instance.
 *
 * @param font The {@link android.graphics.pdf.component.PdfPageTextObjectFont PdfPageTextObjectFont} instance to copy attributes from.

 * This value cannot be {@code null}.
 */

public PdfPageTextObjectFont(@android.annotation.NonNull android.graphics.pdf.component.PdfPageTextObjectFont font) { throw new RuntimeException("Stub!"); }

/**
 * Constructs a new {@link android.graphics.pdf.component.PdfPageTextObjectFont PdfPageTextObjectFont} with the specified attributes.
 *
 * @param fontFamily The font family, as defined by {@link android.graphics.pdf.component.PdfPageTextObjectFont.FontFamily FontFamily}
 * Value is {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_COURIER}, {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_HELVETICA}, {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_SYMBOL}, or {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_TIMES_NEW_ROMAN}
 * @param isBold true if the text should be bold, false otherwise
 * @param isItalic true if the text should be italic, false otherwise
 */

public PdfPageTextObjectFont(int fontFamily, boolean isBold, boolean isItalic) { throw new RuntimeException("Stub!"); }

/**
 * Returns the font-family which is of type {@link android.graphics.pdf.component.PdfPageTextObjectFont.FontFamily FontFamily}, previously set using
 * {@link android.graphics.pdf.component.PdfPageTextObjectFont#setFontFamily(int) PdfPageTextObjectFont.setFontFamily(int)} or the constructor.
 *
 * @return The font-family.

 * Value is {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_COURIER}, {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_HELVETICA}, {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_SYMBOL}, or {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_TIMES_NEW_ROMAN}
 */

public int getFontFamily() { throw new RuntimeException("Stub!"); }

/**
 * Determines if the text is bold.
 *
 * @return true if the text is bold, false otherwise.
 */

public boolean isBold() { throw new RuntimeException("Stub!"); }

/**
 * Determines if the text is italic.
 *
 * @return true if the text is italic, false otherwise.
 */

public boolean isItalic() { throw new RuntimeException("Stub!"); }

/**
 * Sets whether the text should be bold or not.
 *
 * @param bold true if the text should be bold, false otherwise.
 */

public void setBold(boolean bold) { throw new RuntimeException("Stub!"); }

/**
 * Set the font family of the object.
 *
 * @param fontFamily The font family to be set.

 * Value is {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_COURIER}, {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_HELVETICA}, {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_SYMBOL}, or {@link android.graphics.pdf.component.PdfPageTextObjectFont#FONT_FAMILY_TIMES_NEW_ROMAN}
 */

public void setFontFamily(int fontFamily) { throw new RuntimeException("Stub!"); }

/**
 * Set whether the text should be italic or not.
 *
 * @param italic true if the text should be italic, false otherwise.
 */

public void setItalic(boolean italic) { throw new RuntimeException("Stub!"); }

/**
 * Constant representing the Courier font family.
 */

public static final int FONT_FAMILY_COURIER = 0;

/**
 * Constant representing the Helvetica font family.
 */

public static final int FONT_FAMILY_HELVETICA = 1;

/**
 * Constant representing the Symbol font family.
 * Note: This font family only renders symbols and does not support bold or italic.
 */

public static final int FONT_FAMILY_SYMBOL = 2;

/**
 * Constant representing the Times New Roman font family.
 */

public static final int FONT_FAMILY_TIMES_NEW_ROMAN = 3;
}

