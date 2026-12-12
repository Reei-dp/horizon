/*
 * Copyright (C) 2006 The Android Open Source Project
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


package android.text;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public interface Spanned extends java.lang.CharSequence {

public int getSpanEnd(java.lang.Object tag);

public int getSpanFlags(java.lang.Object tag);

public int getSpanStart(java.lang.Object tag);

public <T> T[] getSpans(int start, int end, java.lang.Class<T> type);

public int nextSpanTransition(int start, int limit, java.lang.Class type);

public static final int SPAN_COMPOSING = 256; // 0x100

public static final int SPAN_EXCLUSIVE_EXCLUSIVE = 33; // 0x21

public static final int SPAN_EXCLUSIVE_INCLUSIVE = 34; // 0x22

public static final int SPAN_INCLUSIVE_EXCLUSIVE = 17; // 0x11

public static final int SPAN_INCLUSIVE_INCLUSIVE = 18; // 0x12

public static final int SPAN_INTERMEDIATE = 512; // 0x200

public static final int SPAN_MARK_MARK = 17; // 0x11

public static final int SPAN_MARK_POINT = 18; // 0x12

public static final int SPAN_PARAGRAPH = 51; // 0x33

public static final int SPAN_POINT_MARK = 33; // 0x21

public static final int SPAN_POINT_MARK_MASK = 51; // 0x33

public static final int SPAN_POINT_POINT = 34; // 0x22

public static final int SPAN_PRIORITY = 16711680; // 0xff0000

public static final int SPAN_PRIORITY_SHIFT = 16; // 0x10

public static final int SPAN_USER = -16777216; // 0xff000000

public static final int SPAN_USER_SHIFT = 24; // 0x18
}

