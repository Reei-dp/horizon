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


package android.view.inputmethod;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TextBoundsInfoResult {

public TextBoundsInfoResult(int resultCode) { throw new RuntimeException("Stub!"); }

public TextBoundsInfoResult(int resultCode, @android.annotation.Nullable android.view.inputmethod.TextBoundsInfo textBoundsInfo) { throw new RuntimeException("Stub!"); }

public int getResultCode() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.inputmethod.TextBoundsInfo getTextBoundsInfo() { throw new RuntimeException("Stub!"); }

public static final int CODE_CANCELLED = 3; // 0x3

public static final int CODE_FAILED = 2; // 0x2

public static final int CODE_SUCCESS = 1; // 0x1

public static final int CODE_UNSUPPORTED = 0; // 0x0
}

