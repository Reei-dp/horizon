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
public interface LineBackgroundSpan extends android.text.style.ParagraphStyle {

public void drawBackground(@android.annotation.NonNull android.graphics.Canvas canvas, @android.annotation.NonNull android.graphics.Paint paint, int left, int right, int top, int baseline, int bottom, @android.annotation.NonNull java.lang.CharSequence text, int start, int end, int lineNumber);
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Standard implements android.text.style.LineBackgroundSpan, android.text.ParcelableSpan {

public Standard(@android.annotation.NonNull android.os.Parcel src) { throw new RuntimeException("Stub!"); }

public Standard(int color) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public void drawBackground(@android.annotation.NonNull android.graphics.Canvas canvas, @android.annotation.NonNull android.graphics.Paint paint, int left, int right, int top, int baseline, int bottom, @android.annotation.NonNull java.lang.CharSequence text, int start, int end, int lineNumber) { throw new RuntimeException("Stub!"); }

public final int getColor() { throw new RuntimeException("Stub!"); }

public int getSpanTypeId() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }
}

}

