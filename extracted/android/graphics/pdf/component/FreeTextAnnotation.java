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


/**
 * Represents a free text annotation in a PDF document.
 * <p>
 * This class allows creating and manipulating free text
 * annotations. A free text annotation in a PDF is a type of
 * annotation that allows you to add text directly onto the page.
 * <p>
 * If text color is not set using
 * {@link #setTextColor(int)}, the default text color is
 * black and if the background color is not set using
 * {@link #setBackgroundColor(int)}, the default background color is
 * white.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class FreeTextAnnotation extends android.graphics.pdf.component.PdfAnnotation {

/**
 * Creates a new free text annotation with the specified bounds and text content.
 * <p>
 * The default text color and background color will be black and white respectively.
 * Also, transparency of the text color can't be modified i.e. alpha value of the text color
 * will always be 1
 *
 * @param bounds The bounding rectangle of the annotation.
 * This value cannot be {@code null}.
 * @param textContent The text content of the annotation

 * This value cannot be {@code null}.
 */

public FreeTextAnnotation(@android.annotation.NonNull android.graphics.RectF bounds, @android.annotation.NonNull java.lang.String textContent) { throw new RuntimeException("Stub!"); }

/**
 * Returns the background color of the freetext annotation.
 *
 * @return The background color.
 */

public int getBackgroundColor() { throw new RuntimeException("Stub!"); }

/**
 * Returns the bounding rectangle of the freetext annotation.
 *
 * @return The bounding rectangle.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.graphics.RectF getBounds() { throw new RuntimeException("Stub!"); }

/**
 * Returns the text color of the freetext annotation.
 *
 * @return The text color.
 */

public int getTextColor() { throw new RuntimeException("Stub!"); }

/**
 * Returns the text content of the freetext annotation.
 *
 * @return The text content.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.lang.String getTextContent() { throw new RuntimeException("Stub!"); }

/**
 * Sets the background color of the freetext annotation.
 *
 * @param color The new background color.
 */

public void setBackgroundColor(int color) { throw new RuntimeException("Stub!"); }

/**
 * Sets the bounding rectangle of the freetext annotation.
 *
 * @param bounds The new bounding rectangle.

 * This value cannot be {@code null}.
 */

public void setBounds(@android.annotation.NonNull android.graphics.RectF bounds) { throw new RuntimeException("Stub!"); }

/**
 * Sets the text color of the annotation.
 * <p>
 * Please note that the transparency of the color can't be modified. Alpha value of the text
 * color will always be 1 (i.e. fully opaque) even if a color with different alpha value is
 * set using this method
 * @param color The new text color.
 */

public void setTextColor(int color) { throw new RuntimeException("Stub!"); }

/**
 * Sets the text content of the annotation.
 *
 * @param text The new text content.

 * This value cannot be {@code null}.
 */

public void setTextContent(@android.annotation.NonNull java.lang.String text) { throw new RuntimeException("Stub!"); }
}

