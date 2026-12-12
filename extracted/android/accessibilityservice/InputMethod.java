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


package android.accessibilityservice;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class InputMethod {

public InputMethod(@android.annotation.NonNull android.accessibilityservice.AccessibilityService service) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.accessibilityservice.InputMethod.AccessibilityInputConnection getCurrentInputConnection() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.view.inputmethod.EditorInfo getCurrentInputEditorInfo() { throw new RuntimeException("Stub!"); }

public final boolean getCurrentInputStarted() { throw new RuntimeException("Stub!"); }

public void onFinishInput() { throw new RuntimeException("Stub!"); }

public void onStartInput(@android.annotation.NonNull android.view.inputmethod.EditorInfo attribute, boolean restarting) { throw new RuntimeException("Stub!"); }

public void onUpdateSelection(int oldSelStart, int oldSelEnd, int newSelStart, int newSelEnd, int candidatesStart, int candidatesEnd) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class AccessibilityInputConnection {

AccessibilityInputConnection() { throw new RuntimeException("Stub!"); }

public void clearMetaKeyStates(int states) { throw new RuntimeException("Stub!"); }

public void commitText(@android.annotation.NonNull java.lang.CharSequence text, int newCursorPosition, @android.annotation.Nullable android.view.inputmethod.TextAttribute textAttribute) { throw new RuntimeException("Stub!"); }

public void deleteSurroundingText(int beforeLength, int afterLength) { throw new RuntimeException("Stub!"); }

public int getCursorCapsMode(int reqModes) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.inputmethod.SurroundingText getSurroundingText(int beforeLength, int afterLength, int flags) { throw new RuntimeException("Stub!"); }

public void performContextMenuAction(int id) { throw new RuntimeException("Stub!"); }

public void performEditorAction(int editorAction) { throw new RuntimeException("Stub!"); }

public void sendKeyEvent(@android.annotation.NonNull android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public void setSelection(int start, int end) { throw new RuntimeException("Stub!"); }
}

}

