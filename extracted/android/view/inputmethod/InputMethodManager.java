/*
 * Copyright (C) 2007-2008 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 */


package android.view.inputmethod;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class InputMethodManager {

InputMethodManager() { throw new RuntimeException("Stub!"); }

public boolean acceptStylusHandwritingDelegation(@android.annotation.NonNull android.view.View delegateView) { throw new RuntimeException("Stub!"); }

public boolean acceptStylusHandwritingDelegation(@android.annotation.NonNull android.view.View delegateView, @android.annotation.NonNull java.lang.String delegatorPackageName) { throw new RuntimeException("Stub!"); }

public void acceptStylusHandwritingDelegation(@android.annotation.NonNull android.view.View delegateView, @android.annotation.NonNull java.lang.String delegatorPackageName, int flags, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<java.lang.Boolean> callback) { throw new RuntimeException("Stub!"); }

public void acceptStylusHandwritingDelegation(@android.annotation.NonNull android.view.View delegateView, @android.annotation.NonNull java.lang.String delegatorPackageName, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<java.lang.Boolean> callback) { throw new RuntimeException("Stub!"); }

public void dispatchKeyEventFromInputMethod(@android.annotation.Nullable android.view.View targetView, @android.annotation.NonNull android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public void displayCompletions(android.view.View view, android.view.inputmethod.CompletionInfo[] completions) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.inputmethod.InputMethodInfo getCurrentInputMethodInfo() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.inputmethod.InputMethodSubtype getCurrentInputMethodSubtype() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.view.inputmethod.InputMethodInfo> getEnabledInputMethodList() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.view.inputmethod.InputMethodSubtype> getEnabledInputMethodSubtypeList(@android.annotation.Nullable android.view.inputmethod.InputMethodInfo imi, boolean allowsImplicitlyEnabledSubtypes) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.view.inputmethod.InputMethodInfo> getInputMethodList() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.inputmethod.InputMethodSubtype getLastInputMethodSubtype() { throw new RuntimeException("Stub!"); }

public java.util.Map<android.view.inputmethod.InputMethodInfo,java.util.List<android.view.inputmethod.InputMethodSubtype>> getShortcutInputMethodsAndSubtypes() { throw new RuntimeException("Stub!"); }

@Deprecated
public void hideSoftInputFromInputMethod(android.os.IBinder token, int flags) { throw new RuntimeException("Stub!"); }

public boolean hideSoftInputFromWindow(android.os.IBinder windowToken, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean hideSoftInputFromWindow(android.os.IBinder windowToken, int flags, android.os.ResultReceiver resultReceiver) { throw new RuntimeException("Stub!"); }

@Deprecated
public void hideStatusIcon(android.os.IBinder imeToken) { throw new RuntimeException("Stub!"); }

public void invalidateInput(@android.annotation.NonNull android.view.View view) { throw new RuntimeException("Stub!"); }

public boolean isAcceptingText() { throw new RuntimeException("Stub!"); }

public boolean isActive() { throw new RuntimeException("Stub!"); }

public boolean isActive(android.view.View view) { throw new RuntimeException("Stub!"); }

public boolean isConnectionlessStylusHandwritingAvailable() { throw new RuntimeException("Stub!"); }

public boolean isFullscreenMode() { throw new RuntimeException("Stub!"); }

public boolean isInputMethodSuppressingSpellChecker() { throw new RuntimeException("Stub!"); }

public boolean isStylusHandwritingAvailable() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isWatchingCursor(android.view.View view) { throw new RuntimeException("Stub!"); }

public void prepareStylusHandwritingDelegation(@android.annotation.NonNull android.view.View delegatorView) { throw new RuntimeException("Stub!"); }

public void prepareStylusHandwritingDelegation(@android.annotation.NonNull android.view.View delegatorView, @android.annotation.NonNull java.lang.String delegatePackageName) { throw new RuntimeException("Stub!"); }

public void restartInput(android.view.View view) { throw new RuntimeException("Stub!"); }

public void sendAppPrivateCommand(android.view.View view, java.lang.String action, android.os.Bundle data) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setAdditionalInputMethodSubtypes(@android.annotation.NonNull java.lang.String imiId, @android.annotation.NonNull android.view.inputmethod.InputMethodSubtype[] subtypes) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean setCurrentInputMethodSubtype(android.view.inputmethod.InputMethodSubtype subtype) { throw new RuntimeException("Stub!"); }

public void setExplicitlyEnabledInputMethodSubtypes(@android.annotation.NonNull java.lang.String imiId, @android.annotation.NonNull int[] subtypeHashCodes) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setInputMethod(android.os.IBinder token, java.lang.String id) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setInputMethodAndSubtype(@android.annotation.NonNull android.os.IBinder token, java.lang.String id, android.view.inputmethod.InputMethodSubtype subtype) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean shouldOfferSwitchingToNextInputMethod(android.os.IBinder imeToken) { throw new RuntimeException("Stub!"); }

public void showInputMethodAndSubtypeEnabler(@android.annotation.Nullable java.lang.String imiId) { throw new RuntimeException("Stub!"); }

public void showInputMethodPicker() { throw new RuntimeException("Stub!"); }

public boolean showSoftInput(android.view.View view, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean showSoftInput(android.view.View view, int flags, android.os.ResultReceiver resultReceiver) { throw new RuntimeException("Stub!"); }

@Deprecated
public void showSoftInputFromInputMethod(android.os.IBinder token, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated
public void showStatusIcon(android.os.IBinder imeToken, java.lang.String packageName, int iconId) { throw new RuntimeException("Stub!"); }

public void startConnectionlessStylusHandwriting(@android.annotation.NonNull android.view.View view, @android.annotation.Nullable android.view.inputmethod.CursorAnchorInfo cursorAnchorInfo, @android.annotation.NonNull java.util.concurrent.Executor callbackExecutor, @android.annotation.NonNull android.view.inputmethod.ConnectionlessHandwritingCallback callback) { throw new RuntimeException("Stub!"); }

public void startConnectionlessStylusHandwritingForDelegation(@android.annotation.NonNull android.view.View delegatorView, @android.annotation.Nullable android.view.inputmethod.CursorAnchorInfo cursorAnchorInfo, @android.annotation.NonNull java.lang.String delegatePackageName, @android.annotation.NonNull java.util.concurrent.Executor callbackExecutor, @android.annotation.NonNull android.view.inputmethod.ConnectionlessHandwritingCallback callback) { throw new RuntimeException("Stub!"); }

public void startConnectionlessStylusHandwritingForDelegation(@android.annotation.NonNull android.view.View delegatorView, @android.annotation.Nullable android.view.inputmethod.CursorAnchorInfo cursorAnchorInfo, @android.annotation.NonNull java.util.concurrent.Executor callbackExecutor, @android.annotation.NonNull android.view.inputmethod.ConnectionlessHandwritingCallback callback) { throw new RuntimeException("Stub!"); }

public void startStylusHandwriting(@android.annotation.NonNull android.view.View view) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean switchToLastInputMethod(android.os.IBinder imeToken) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean switchToNextInputMethod(android.os.IBinder imeToken, boolean onlyCurrentIme) { throw new RuntimeException("Stub!"); }

@Deprecated
public void toggleSoftInput(int showFlags, int hideFlags) { throw new RuntimeException("Stub!"); }

@Deprecated
public void toggleSoftInputFromWindow(android.os.IBinder windowToken, int showFlags, int hideFlags) { throw new RuntimeException("Stub!"); }

@Deprecated
public void updateCursor(android.view.View view, int left, int top, int right, int bottom) { throw new RuntimeException("Stub!"); }

public void updateCursorAnchorInfo(android.view.View view, android.view.inputmethod.CursorAnchorInfo cursorAnchorInfo) { throw new RuntimeException("Stub!"); }

public void updateExtractedText(android.view.View view, int token, android.view.inputmethod.ExtractedText text) { throw new RuntimeException("Stub!"); }

public void updateSelection(android.view.View view, int selStart, int selEnd, int candidatesStart, int candidatesEnd) { throw new RuntimeException("Stub!"); }

@Deprecated
public void viewClicked(android.view.View view) { throw new RuntimeException("Stub!"); }

public static final int HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED = 1; // 0x1

public static final int HIDE_IMPLICIT_ONLY = 1; // 0x1

public static final int HIDE_NOT_ALWAYS = 2; // 0x2

public static final int RESULT_HIDDEN = 3; // 0x3

public static final int RESULT_SHOWN = 2; // 0x2

public static final int RESULT_UNCHANGED_HIDDEN = 1; // 0x1

public static final int RESULT_UNCHANGED_SHOWN = 0; // 0x0

@Deprecated public static final int SHOW_FORCED = 2; // 0x2

public static final int SHOW_IMPLICIT = 1; // 0x1
}

