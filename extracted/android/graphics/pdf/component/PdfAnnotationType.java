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
 * This class holds the set of constants representing the types of a PDF annotation.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PdfAnnotationType {

PdfAnnotationType() { throw new RuntimeException("Stub!"); }

/**
 * Represents a freetext annotation
 */

public static final int FREETEXT = 1;

/**
 * Represents a highlight annotation
 */

public static final int HIGHLIGHT = 2;

/**
 * Represents a stamp annotation
 */

public static final int STAMP = 3;

/**
 * Represents the type of annotation that cannot be determined
 */

public static final int UNKNOWN = 0;
}

