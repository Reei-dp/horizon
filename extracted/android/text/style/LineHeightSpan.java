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


package android.text.style;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public interface LineHeightSpan extends android.text.style.ParagraphStyle, android.text.style.WrapTogetherSpan {

public void chooseHeight(java.lang.CharSequence text, int start, int end, int spanstartv, int lineHeight, android.graphics.Paint.FontMetricsInt fm);
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Standard implements android.text.style.LineHeightSpan, android.text.ParcelableSpan {

public Standard(@android.annotation.NonNull android.os.Parcel src) { throw new RuntimeException("Stub!"); }

public Standard(int height) { throw new RuntimeException("Stub!"); }

public void chooseHeight(@android.annotation.NonNull java.lang.CharSequence text, int start, int end, int spanstartv, int lineHeight, @android.annotation.NonNull android.graphics.Paint.FontMetricsInt fm) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getHeight() { throw new RuntimeException("Stub!"); }

public int getSpanTypeId() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface WithDensity extends android.text.style.LineHeightSpan {

public void chooseHeight(java.lang.CharSequence text, int start, int end, int spanstartv, int lineHeight, android.graphics.Paint.FontMetricsInt fm, android.text.TextPaint paint);
}

}

