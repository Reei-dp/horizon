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
public abstract class SegmentFinder {

public SegmentFinder() { throw new RuntimeException("Stub!"); }

public abstract int nextEndBoundary(int offset);

public abstract int nextStartBoundary(int offset);

public abstract int previousEndBoundary(int offset);

public abstract int previousStartBoundary(int offset);

public static final int DONE = -1; // 0xffffffff
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class PrescribedSegmentFinder extends android.text.SegmentFinder {

public PrescribedSegmentFinder(@android.annotation.NonNull int[] segments) { throw new RuntimeException("Stub!"); }

public int nextEndBoundary(int offset) { throw new RuntimeException("Stub!"); }

public int nextStartBoundary(int offset) { throw new RuntimeException("Stub!"); }

public int previousEndBoundary(int offset) { throw new RuntimeException("Stub!"); }

public int previousStartBoundary(int offset) { throw new RuntimeException("Stub!"); }
}

}

