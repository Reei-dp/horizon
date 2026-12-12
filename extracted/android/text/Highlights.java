/*
 * Copyright (C) 2022 The Android Open Source Project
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
public class Highlights {

Highlights() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Paint getPaint(int index) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getRanges(int index) { throw new RuntimeException("Stub!"); }

public int getSize() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.Highlights.Builder addRange(@android.annotation.NonNull android.graphics.Paint paint, int start, int end) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.Highlights.Builder addRanges(@android.annotation.NonNull android.graphics.Paint paint, @android.annotation.NonNull int... ranges) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.text.Highlights build() { throw new RuntimeException("Stub!"); }
}

}

