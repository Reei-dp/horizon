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
 * Represents a highlight annotation in a PDF document.
 *
 * <p>If the highlight color is not explicitly set using {@link #setColor(android.graphics.Color)},
 * the default color is yellow.</p>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class HighlightAnnotation extends android.graphics.pdf.component.PdfAnnotation {

/**
 * Creates a new highlight annotation with the specified bounds list.
 * <p>
 * The default highlight color is yellow
 *
 * @param boundsList The bounding rectangle of the annotation.

 * This value cannot be {@code null}.
 */

public HighlightAnnotation(@android.annotation.NonNull java.util.List<android.graphics.RectF> boundsList) { throw new RuntimeException("Stub!"); }

/**
 * Returns the bounding rectangles of the highlight annotation.
 *
 * @return The bounding rectangles.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.List<android.graphics.RectF> getBoundsList() { throw new RuntimeException("Stub!"); }

/**
 * Returns the highlight color of the annotation.
 *
 * @return The highlight color.
 */

public int getColor() { throw new RuntimeException("Stub!"); }

/**
 * Sets the bounding rectangles of the highlight annotation. Each rect in the list mBoundsList
 * represent an absolute position of highlight inside the page of the document
 *
 * @param boundsList The new bounding rectangles.
 * This value cannot be {@code null}.
 * @throws java.lang.IllegalArgumentException if the given bounds list is empty
 */

public void setBoundsList(@android.annotation.NonNull java.util.List<android.graphics.RectF> boundsList) { throw new RuntimeException("Stub!"); }

/**
 * Sets the highlight color of the annotation.
 *
 * @param color The new highlight color.
 */

public void setColor(int color) { throw new RuntimeException("Stub!"); }
}

