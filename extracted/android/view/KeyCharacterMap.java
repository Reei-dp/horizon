/*
 * Copyright (C) 2007 The Android Open Source Project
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
public class KeyCharacterMap implements android.os.Parcelable {

KeyCharacterMap() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public static boolean deviceHasKey(int keyCode) { throw new RuntimeException("Stub!"); }

public static boolean[] deviceHasKeys(int[] keyCodes) { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

public int get(int keyCode, int metaState) { throw new RuntimeException("Stub!"); }

public static int getDeadChar(int accent, int c) { throw new RuntimeException("Stub!"); }

public char getDisplayLabel(int keyCode) { throw new RuntimeException("Stub!"); }

public android.view.KeyEvent[] getEvents(char[] chars) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getKeyData(int keyCode, android.view.KeyCharacterMap.KeyData results) { throw new RuntimeException("Stub!"); }

public int getKeyboardType() { throw new RuntimeException("Stub!"); }

public char getMatch(int keyCode, char[] chars) { throw new RuntimeException("Stub!"); }

public char getMatch(int keyCode, char[] chars, int metaState) { throw new RuntimeException("Stub!"); }

public int getModifierBehavior() { throw new RuntimeException("Stub!"); }

public char getNumber(int keyCode) { throw new RuntimeException("Stub!"); }

public boolean isPrintingKey(int keyCode) { throw new RuntimeException("Stub!"); }

public static android.view.KeyCharacterMap load(int deviceId) { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

public static final int ALPHA = 3; // 0x3

@Deprecated public static final int BUILT_IN_KEYBOARD = 0; // 0x0

public static final int COMBINING_ACCENT = -2147483648; // 0x80000000

public static final int COMBINING_ACCENT_MASK = 2147483647; // 0x7fffffff

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.view.KeyCharacterMap> CREATOR;
static { CREATOR = null; }

public static final int FULL = 4; // 0x4

public static final char HEX_INPUT = 61184; // 0xef00 '\uef00'

public static final int MODIFIER_BEHAVIOR_CHORDED = 0; // 0x0

public static final int MODIFIER_BEHAVIOR_CHORDED_OR_TOGGLED = 1; // 0x1

public static final int NUMERIC = 1; // 0x1

public static final char PICKER_DIALOG_INPUT = 61185; // 0xef01 '\uef01'

public static final int PREDICTIVE = 2; // 0x2

public static final int SPECIAL_FUNCTION = 5; // 0x5

public static final int VIRTUAL_KEYBOARD = -1; // 0xffffffff
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class KeyData {

@Deprecated
public KeyData() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int META_LENGTH = 4; // 0x4

@Deprecated public char displayLabel;

@Deprecated public char[] meta;

@Deprecated public char number;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class UnavailableException extends android.util.AndroidRuntimeException {

public UnavailableException(java.lang.String msg) { throw new RuntimeException("Stub!"); }
}

}

