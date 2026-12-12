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


package android.graphics;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class PathIterator implements java.util.Iterator<android.graphics.PathIterator.Segment> {

PathIterator() { throw new RuntimeException("Stub!"); }

public boolean hasNext() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.PathIterator.Segment next() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int next(@android.annotation.NonNull float[] points, int offset) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int peek() { throw new RuntimeException("Stub!"); }

public static final int VERB_CLOSE = 5; // 0x5

public static final int VERB_CONIC = 3; // 0x3

public static final int VERB_CUBIC = 4; // 0x4

public static final int VERB_DONE = 6; // 0x6

public static final int VERB_LINE = 1; // 0x1

public static final int VERB_MOVE = 0; // 0x0

public static final int VERB_QUAD = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Segment {

Segment() { throw new RuntimeException("Stub!"); }

public float getConicWeight() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] getPoints() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int getVerb() { throw new RuntimeException("Stub!"); }
}

}

