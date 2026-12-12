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
 * Represents a page object on a page of a pdf document.
 * This abstract class provides a base implementation for
 * different types of PDF page objects.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class PdfPageObject {

PdfPageObject() { throw new RuntimeException("Stub!"); }

/**
 * Returns the transformation matrix of the object.
 *
 * @return The transformation matrix of the object.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public float[] getMatrix() { throw new RuntimeException("Stub!"); }

/**
 * Returns the type of the page object.
 *
 * @return The type of the page object.
 */

public int getPdfObjectType() { throw new RuntimeException("Stub!"); }

/**
 * Sets the transformation matrix of the object.
 *
 * @param matrix The transformation matrix of the object.

 * This value cannot be {@code null}.
 */

public void setMatrix(@android.annotation.NonNull android.graphics.Matrix matrix) { throw new RuntimeException("Stub!"); }

/**
 * Transform the page object
 * The matrix is composed as:
 * |a c e|
 * |b d f|
 * and can be used to scale, rotate, shear and translate the |page_object|.
 */

public void transform(float a, float b, float c, float d, float e, float f) { throw new RuntimeException("Stub!"); }
}

