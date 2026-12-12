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


package android.window;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class BackEvent {

public BackEvent(float touchX, float touchY, float progress, int swipeEdge) { throw new RuntimeException("Stub!"); }

public BackEvent(float touchX, float touchY, float progress, int swipeEdge, long frameTimeMillis) { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object other) { throw new RuntimeException("Stub!"); }

public long getFrameTimeMillis() { throw new RuntimeException("Stub!"); }

public float getProgress() { throw new RuntimeException("Stub!"); }

public int getSwipeEdge() { throw new RuntimeException("Stub!"); }

public float getTouchX() { throw new RuntimeException("Stub!"); }

public float getTouchY() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public static final int EDGE_LEFT = 0; // 0x0

public static final int EDGE_NONE = 2; // 0x2

public static final int EDGE_RIGHT = 1; // 0x1
}

