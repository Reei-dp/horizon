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
 * Represents a PDF annotation on a page of a PDF document.
 * This abstract class provides a base implementation for different types of PDF annotations
 * such as text ({@link android.graphics.pdf.component.FreeTextAnnotation FreeTextAnnotation}),
 * highlight ({@link android.graphics.pdf.component.HighlightAnnotation HighlightAnnotation}) etc
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class PdfAnnotation {

PdfAnnotation() { throw new RuntimeException("Stub!"); }

/**
 * Returns the type of the annotation.
 *
 * @return The annotation type. See {@link android.graphics.pdf.component.PdfAnnotationType PdfAnnotationType} for possible values.

 * Value is {@link android.graphics.pdf.component.PdfAnnotationType#UNKNOWN}, {@link android.graphics.pdf.component.PdfAnnotationType#FREETEXT}, {@link android.graphics.pdf.component.PdfAnnotationType#HIGHLIGHT}, or {@link android.graphics.pdf.component.PdfAnnotationType#STAMP}
 */

public int getPdfAnnotationType() { throw new RuntimeException("Stub!"); }
}

