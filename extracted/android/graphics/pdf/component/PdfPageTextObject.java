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


package android.graphics.pdf.component;

import android.graphics.Color;

/**
 * Represents a text object on a PDF page.
 * This class extends PageObject and provides methods to access and modify the text content.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PdfPageTextObject extends android.graphics.pdf.component.PdfPageObject {

/**
 * Constructor for the PdfPageTextObject.
 * Sets the object type to TEXT and initializes the text color to black.
 *
 * @param font     The font of the text.
 * This value cannot be {@code null}.
 * @param fontSize The font size of the text.
 
 * @param text This value cannot be {@code null}.
 */

public PdfPageTextObject(@android.annotation.NonNull java.lang.String text, @android.annotation.NonNull android.graphics.pdf.component.PdfPageTextObjectFont font, float fontSize) { throw new RuntimeException("Stub!"); }

/**
 * Returns the fill color of the object.
 * Returns {@link android.graphics.Color#BLACK} by default if not set.
 *
 * @return The fill color of the object.
 */

public int getFillColor() { throw new RuntimeException("Stub!"); }

/**
 * Returns the font of the text.
 *
 * @return A copy of the font object.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.graphics.pdf.component.PdfPageTextObjectFont getFont() { throw new RuntimeException("Stub!"); }

/**
 * Returns the font size of the object.
 *
 * @return The font size.
 */

public float getFontSize() { throw new RuntimeException("Stub!"); }

/**
 * Returns the render mode of the object.
 *
 * @return The render mode of the object.

 * Value is {@link android.graphics.pdf.component.PdfPageTextObject#RENDER_MODE_UNKNOWN}, {@link android.graphics.pdf.component.PdfPageTextObject#RENDER_MODE_FILL}, {@link android.graphics.pdf.component.PdfPageTextObject#RENDER_MODE_STROKE}, or {@link android.graphics.pdf.component.PdfPageTextObject#RENDER_MODE_FILL_STROKE}
 */

public int getRenderMode() { throw new RuntimeException("Stub!"); }

/**
 * Returns the stroke color of the object.
 * Returns {@link android.graphics.Color#BLACK} by default if not set.
 *
 * @return The stroke color of the object.
 */

public int getStrokeColor() { throw new RuntimeException("Stub!"); }

/**
 * Returns the stroke width of the object.
 *
 * @return The stroke width of the object.
 */

public float getStrokeWidth() { throw new RuntimeException("Stub!"); }

/**
 * Returns the text content of the object.
 *
 * @return The text content.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.lang.String getText() { throw new RuntimeException("Stub!"); }

/**
 * Sets the fill color of the object.
 * Setting the fillColor will have no effect if {@link android.graphics.pdf.component.PdfPageTextObject.RenderMode RenderMode} is not
 * {@link #RENDER_MODE_FILL} or {@link #RENDER_MODE_FILL_STROKE}.
 *
 * @param fillColor The fill color of the object.
 */

public void setFillColor(int fillColor) { throw new RuntimeException("Stub!"); }

/**
 * Sets the {@link android.graphics.pdf.component.PdfPageTextObject.RenderMode PdfPageTextObject.RenderMode} of the object.
 *
 * @param renderMode The {@link android.graphics.pdf.component.PdfPageTextObject.RenderMode PdfPageTextObject.RenderMode} to be set.
 * Value is {@link android.graphics.pdf.component.PdfPageTextObject#RENDER_MODE_UNKNOWN}, {@link android.graphics.pdf.component.PdfPageTextObject#RENDER_MODE_FILL}, {@link android.graphics.pdf.component.PdfPageTextObject#RENDER_MODE_STROKE}, or {@link android.graphics.pdf.component.PdfPageTextObject#RENDER_MODE_FILL_STROKE}
 * @throws java.lang.IllegalArgumentException if the provided renderMode is invalid.
 */

public void setRenderMode(int renderMode) { throw new RuntimeException("Stub!"); }

/**
 * Sets the stroke color of the object.
 * Setting the strokeColor will have no effect if {@link android.graphics.pdf.component.PdfPageTextObject.RenderMode RenderMode} is not
 * {@link #RENDER_MODE_STROKE} or {@link #RENDER_MODE_FILL_STROKE}.
 *
 * @param strokeColor The stroke color of the object.
 */

public void setStrokeColor(int strokeColor) { throw new RuntimeException("Stub!"); }

/**
 * Sets the stroke width of the object.
 *
 * @param strokeWidth The stroke width of the object.
 */

public void setStrokeWidth(float strokeWidth) { throw new RuntimeException("Stub!"); }

/**
 * Sets the text content of the object.
 *
 * @param text The text content to set.

 * This value cannot be {@code null}.
 */

public void setText(@android.annotation.NonNull java.lang.String text) { throw new RuntimeException("Stub!"); }

/**
 * Fill Mode : Only the interior of the glyphs is filled with the fill color.
 */

public static final int RENDER_MODE_FILL = 0;

/**
 * FillStroke Mode : Both the interior and outline of the glyphs are rendered
 * using the fill abd stroke colors respectively.
 */

public static final int RENDER_MODE_FILL_STROKE = 2;

/**
 * Stroke Mode : Only the outline of the glyphs is stroked with the stroke color.
 */

public static final int RENDER_MODE_STROKE = 1;

/**
 * Unknown Render Mode.
 */

public static final int RENDER_MODE_UNKNOWN = -1;
}

