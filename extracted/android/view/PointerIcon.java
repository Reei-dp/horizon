/*
 * Copyright (C) 2011 The Android Open Source Project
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


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PointerIcon implements android.os.Parcelable {

PointerIcon() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.view.PointerIcon create(@android.annotation.NonNull android.graphics.Bitmap bitmap, float hotSpotX, float hotSpotY) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object other) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.view.PointerIcon getSystemIcon(@android.annotation.NonNull android.content.Context context, int type) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.view.PointerIcon load(@android.annotation.NonNull android.content.res.Resources resources, int resourceId) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.PointerIcon> CREATOR;
static { CREATOR = null; }

public static final int TYPE_ALIAS = 1010; // 0x3f2

public static final int TYPE_ALL_SCROLL = 1013; // 0x3f5

public static final int TYPE_ARROW = 1000; // 0x3e8

public static final int TYPE_CELL = 1006; // 0x3ee

public static final int TYPE_CONTEXT_MENU = 1001; // 0x3e9

public static final int TYPE_COPY = 1011; // 0x3f3

public static final int TYPE_CROSSHAIR = 1007; // 0x3ef

@Deprecated public static final int TYPE_DEFAULT = 1000; // 0x3e8

public static final int TYPE_GRAB = 1020; // 0x3fc

public static final int TYPE_GRABBING = 1021; // 0x3fd

public static final int TYPE_HAND = 1002; // 0x3ea

public static final int TYPE_HANDWRITING = 1022; // 0x3fe

public static final int TYPE_HELP = 1003; // 0x3eb

public static final int TYPE_HORIZONTAL_DOUBLE_ARROW = 1014; // 0x3f6

public static final int TYPE_NO_DROP = 1012; // 0x3f4

public static final int TYPE_NULL = 0; // 0x0

public static final int TYPE_TEXT = 1008; // 0x3f0

public static final int TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW = 1017; // 0x3f9

public static final int TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW = 1016; // 0x3f8

public static final int TYPE_VERTICAL_DOUBLE_ARROW = 1015; // 0x3f7

public static final int TYPE_VERTICAL_TEXT = 1009; // 0x3f1

public static final int TYPE_WAIT = 1004; // 0x3ec

public static final int TYPE_ZOOM_IN = 1018; // 0x3fa

public static final int TYPE_ZOOM_OUT = 1019; // 0x3fb
}

