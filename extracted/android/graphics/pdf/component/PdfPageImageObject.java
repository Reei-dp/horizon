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
 * Represents an image object on a PDF page. This class extends
 * {@link android.graphics.pdf.component.PdfPageObject PdfPageObject} and provides methods to access and modify the
 * image content.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PdfPageImageObject extends android.graphics.pdf.component.PdfPageObject {

/**
 * Constructor for the PdfPageImageObject. Sets the object type
 * to IMAGE.
 *
 * @throws java.lang.IllegalArgumentException if bitmap config is not ARGB_8888.

 * @param bitmap This value cannot be {@code null}.
 */

public PdfPageImageObject(@android.annotation.NonNull android.graphics.Bitmap bitmap) { throw new RuntimeException("Stub!"); }

/**
 * Returns the bitmap image of the object.
 *
 * @return The bitmap image of the object.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.graphics.Bitmap getBitmap() { throw new RuntimeException("Stub!"); }

/**
 * Sets the bitmap image of the object.
 *
 * @param bitmap The bitmap image to set.
 * This value cannot be {@code null}.
 * @throws java.lang.IllegalArgumentException if bitmap config is not ARGB_8888.
 */

public void setBitmap(@android.annotation.NonNull android.graphics.Bitmap bitmap) { throw new RuntimeException("Stub!"); }
}

