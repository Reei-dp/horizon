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
 * Represents a path object on a PDF page. This class extends
 * {@link android.graphics.pdf.component.PdfPageObject PdfPageObject} and provides methods to access and modify the
 * path's content, such as its shape, fill color, stroke color and line width.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PdfPagePathObject extends android.graphics.pdf.component.PdfPageObject {

/**
 * Constructor for the PdfPagePathObject. Sets the object type
 * to {@link android.graphics.pdf.component.PdfPageObjectType#PATH PdfPageObjectType.PATH}.

 * @param path This value cannot be {@code null}.
 */

public PdfPagePathObject(@android.annotation.NonNull android.graphics.Path path) { throw new RuntimeException("Stub!"); }

/**
 * Returns the fill color of the object.
 * Returns {@link android.graphics.Color#BLACK Color.BLACK} if {@link #mFillColor} is not set.
 *
 * @return The fill color of the object.
 */

public int getFillColor() { throw new RuntimeException("Stub!"); }

/**
 * Returns the {@link android.graphics.pdf.component.PdfPagePathObject.RenderMode RenderMode} of the object.
 * Returns {@link android.graphics.pdf.component.PdfPagePathObject.RenderMode#RENDER_MODE_FILL RenderMode.RENDER_MODE_FILL} by default
 * if {@link android.graphics.pdf.component.PdfPagePathObject#mRenderMode PdfPagePathObject.mRenderMode} is not set.
 *
 * @return The {@link android.graphics.pdf.component.PdfPagePathObject.RenderMode RenderMode} of the object.

 * Value is {@link android.graphics.pdf.component.PdfPagePathObject#RENDER_MODE_UNKNOWN}, {@link android.graphics.pdf.component.PdfPagePathObject#RENDER_MODE_FILL}, {@link android.graphics.pdf.component.PdfPagePathObject#RENDER_MODE_STROKE}, or {@link android.graphics.pdf.component.PdfPagePathObject#RENDER_MODE_FILL_STROKE}
 */

public int getRenderMode() { throw new RuntimeException("Stub!"); }

/**
 * Returns the stroke color of the object.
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
 * Sets the fill color of the object.
 * <p>
 * Note: The fillColor cannot be transparent and
 * setting the fillColor will have no effect if {@link android.graphics.pdf.component.PdfPagePathObject.RenderMode RenderMode} is not
 * {@link #RENDER_MODE_FILL} or {@link #RENDER_MODE_FILL_STROKE}.
 *
 * @param fillColor The fill color of the object.
 */

public void setFillColor(int fillColor) { throw new RuntimeException("Stub!"); }

/**
 * Sets the {@link android.graphics.pdf.component.PdfPagePathObject.RenderMode PdfPagePathObject.RenderMode} of the object.
 *
 * @param renderMode The {@link android.graphics.pdf.component.PdfPagePathObject.RenderMode PdfPagePathObject.RenderMode} to be set.
 * Value is {@link android.graphics.pdf.component.PdfPagePathObject#RENDER_MODE_UNKNOWN}, {@link android.graphics.pdf.component.PdfPagePathObject#RENDER_MODE_FILL}, {@link android.graphics.pdf.component.PdfPagePathObject#RENDER_MODE_STROKE}, or {@link android.graphics.pdf.component.PdfPagePathObject#RENDER_MODE_FILL_STROKE}
 * @throws java.lang.IllegalArgumentException if the provided renderMode is invalid.
 */

public void setRenderMode(int renderMode) { throw new RuntimeException("Stub!"); }

/**
 * Sets the stroke color of the object.
 * <p>
 * Note: The strokeColor cannot be transparent and
 * setting the strokeColor will have no effect if {@link android.graphics.pdf.component.PdfPagePathObject.RenderMode RenderMode} is not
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
 * Returns the path of the object.
 * The returned path object might be an approximation of the one used to
 * create the original one if the original object has elements with curvature.
 * <p>
 * Note: The path is immutable because the underlying library does
 * not allow modifying the path once it is created.
 *
 * @return The path.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.graphics.Path toPath() { throw new RuntimeException("Stub!"); }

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

