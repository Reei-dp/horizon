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
 * Represents a stamp annotation in a PDF document.
 * <p>
 * Only path, image, or text objects created using the {@link android.graphics.pdf.component.PdfPagePathObject PdfPagePathObject},
 * {@link android.graphics.pdf.component.PdfPageImageObject PdfPageImageObject}, or {@link android.graphics.pdf.component.PdfPageTextObject PdfPageTextObject} constructors respectively
 * can be added to a stamp annotation.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class StampAnnotation extends android.graphics.pdf.component.PdfAnnotation {

/**
 * Creates a new stamp annotation with the specified bounds.
 * <p>
 *     The list of page objects inside the stamp annotation will be empty by default
 *
 * @param bounds The bounding rectangle of the annotation.

 * This value cannot be {@code null}.
 */

public StampAnnotation(@android.annotation.NonNull android.graphics.RectF bounds) { throw new RuntimeException("Stub!"); }

/**
 * Adds a PDF page object to the stamp annotation.
 * <p>
 * The page object should be a path, text or an image.
 *
 * @param pageObject The PDF page object to add.
 * This value cannot be {@code null}.
 * @throws java.lang.IllegalArgumentException if the page object is already added to a page or an
 *         annotation.
 */

public void addObject(@android.annotation.NonNull android.graphics.pdf.component.PdfPageObject pageObject) { throw new RuntimeException("Stub!"); }

/**
 * Returns the bounding rectangle of the stamp annotation.
 *
 * @return The bounding rectangle.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.graphics.RectF getBounds() { throw new RuntimeException("Stub!"); }

/**
 * Returns all the known PDF page objects in the stamp annotation.
 *
 * @return The list of page objects in the annotation.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.List<android.graphics.pdf.component.PdfPageObject> getObjects() { throw new RuntimeException("Stub!"); }

/**
 * Remove the page object at the given index inside the stamp annotation. Here index is the
 * index of the page object in the list of page objects returned by {@link #getObjects()}
 *
 * @param index - index of the object to be removed
 * Value is 0 or greater
 * @throws java.lang.IllegalArgumentException if there is no object in the annotation with the given
 *         id
 */

public void removeObject(int index) { throw new RuntimeException("Stub!"); }

/**
 * Sets the bounding rectangle of the stamp annotation.
 *
 * @param bounds The new bounding rectangle.

 * This value cannot be {@code null}.
 */

public void setBounds(@android.annotation.NonNull android.graphics.RectF bounds) { throw new RuntimeException("Stub!"); }
}

