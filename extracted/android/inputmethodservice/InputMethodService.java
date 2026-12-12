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


package android.inputmethodservice;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class InputMethodService extends android.inputmethodservice.AbstractInputMethodService {

public InputMethodService() { throw new RuntimeException("Stub!"); }

protected void dump(java.io.FileDescriptor fd, java.io.PrintWriter fout, java.lang.String[] args) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean enableHardwareAcceleration() { throw new RuntimeException("Stub!"); }

public final void finishConnectionlessStylusHandwriting(@android.annotation.Nullable java.lang.CharSequence text) { throw new RuntimeException("Stub!"); }

public final void finishStylusHandwriting() { throw new RuntimeException("Stub!"); }

public int getBackDisposition() { throw new RuntimeException("Stub!"); }

public int getCandidatesHiddenVisibility() { throw new RuntimeException("Stub!"); }

public android.view.inputmethod.InputBinding getCurrentInputBinding() { throw new RuntimeException("Stub!"); }

public android.view.inputmethod.InputConnection getCurrentInputConnection() { throw new RuntimeException("Stub!"); }

public android.view.inputmethod.EditorInfo getCurrentInputEditorInfo() { throw new RuntimeException("Stub!"); }

public boolean getCurrentInputStarted() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getInputMethodWindowRecommendedHeight() { throw new RuntimeException("Stub!"); }

public android.view.LayoutInflater getLayoutInflater() { throw new RuntimeException("Stub!"); }

public int getMaxWidth() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static final java.time.Duration getStylusHandwritingIdleTimeoutMax() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final java.time.Duration getStylusHandwritingSessionTimeout() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.view.Window getStylusHandwritingWindow() { throw new RuntimeException("Stub!"); }

@androidx.annotation.RecentlyNullable
public java.lang.Object getSystemService(@androidx.annotation.RecentlyNonNull java.lang.String name) { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getTextForImeAction(int imeOptions) { throw new RuntimeException("Stub!"); }

public android.app.Dialog getWindow() { throw new RuntimeException("Stub!"); }

public void hideStatusIcon() { throw new RuntimeException("Stub!"); }

public void hideWindow() { throw new RuntimeException("Stub!"); }

public boolean isExtractViewShown() { throw new RuntimeException("Stub!"); }

public boolean isFullscreenMode() { throw new RuntimeException("Stub!"); }

public boolean isInputViewShown() { throw new RuntimeException("Stub!"); }

public boolean isShowInputRequested() { throw new RuntimeException("Stub!"); }

public void onAppPrivateCommand(java.lang.String action, android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public void onBindInput() { throw new RuntimeException("Stub!"); }

public void onComputeInsets(android.inputmethodservice.InputMethodService.Insets outInsets) { throw new RuntimeException("Stub!"); }

public void onConfigurationChanged(android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

public void onConfigureWindow(android.view.Window win, boolean isFullscreen, boolean isCandidatesOnly) { throw new RuntimeException("Stub!"); }

public void onCreate() { throw new RuntimeException("Stub!"); }

public android.view.View onCreateCandidatesView() { throw new RuntimeException("Stub!"); }

public android.view.View onCreateExtractTextView() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.inputmethod.InlineSuggestionsRequest onCreateInlineSuggestionsRequest(@android.annotation.NonNull android.os.Bundle uiExtras) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.inputmethodservice.AbstractInputMethodService.AbstractInputMethodImpl onCreateInputMethodInterface() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.inputmethodservice.AbstractInputMethodService.AbstractInputMethodSessionImpl onCreateInputMethodSessionInterface() { throw new RuntimeException("Stub!"); }

public android.view.View onCreateInputView() { throw new RuntimeException("Stub!"); }

protected void onCurrentInputMethodSubtypeChanged(android.view.inputmethod.InputMethodSubtype newSubtype) { throw new RuntimeException("Stub!"); }

public void onCustomImeSwitcherButtonRequestedVisible(boolean visible) { throw new RuntimeException("Stub!"); }

public void onDestroy() { throw new RuntimeException("Stub!"); }

public void onDisplayCompletions(android.view.inputmethod.CompletionInfo[] completions) { throw new RuntimeException("Stub!"); }

public boolean onEvaluateFullscreenMode() { throw new RuntimeException("Stub!"); }

public boolean onEvaluateInputViewShown() { throw new RuntimeException("Stub!"); }

public boolean onExtractTextContextMenuItem(int id) { throw new RuntimeException("Stub!"); }

public void onExtractedCursorMovement(int dx, int dy) { throw new RuntimeException("Stub!"); }

public void onExtractedSelectionChanged(int start, int end) { throw new RuntimeException("Stub!"); }

public void onExtractedTextClicked() { throw new RuntimeException("Stub!"); }

public void onExtractingInputChanged(android.view.inputmethod.EditorInfo ei) { throw new RuntimeException("Stub!"); }

public void onFinishCandidatesView(boolean finishingInput) { throw new RuntimeException("Stub!"); }

public void onFinishInput() { throw new RuntimeException("Stub!"); }

public void onFinishInputView(boolean finishingInput) { throw new RuntimeException("Stub!"); }

public void onFinishStylusHandwriting() { throw new RuntimeException("Stub!"); }

public boolean onGenericMotionEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public void onInitializeInterface() { throw new RuntimeException("Stub!"); }

public boolean onInlineSuggestionsResponse(@android.annotation.NonNull android.view.inputmethod.InlineSuggestionsResponse response) { throw new RuntimeException("Stub!"); }

public boolean onKeyDown(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyLongPress(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyMultiple(int keyCode, int count, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyUp(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public void onPrepareStylusHandwriting() { throw new RuntimeException("Stub!"); }

public boolean onShouldVerifyKeyEvent(@android.annotation.NonNull android.view.KeyEvent keyEvent) { throw new RuntimeException("Stub!"); }

public boolean onShowInputRequested(int flags, boolean configChange) { throw new RuntimeException("Stub!"); }

public void onStartCandidatesView(android.view.inputmethod.EditorInfo editorInfo, boolean restarting) { throw new RuntimeException("Stub!"); }

public boolean onStartConnectionlessStylusHandwriting(int inputType, @android.annotation.Nullable android.view.inputmethod.CursorAnchorInfo cursorAnchorInfo) { throw new RuntimeException("Stub!"); }

public void onStartInput(android.view.inputmethod.EditorInfo attribute, boolean restarting) { throw new RuntimeException("Stub!"); }

public void onStartInputView(android.view.inputmethod.EditorInfo editorInfo, boolean restarting) { throw new RuntimeException("Stub!"); }

public boolean onStartStylusHandwriting() { throw new RuntimeException("Stub!"); }

public void onStylusHandwritingMotionEvent(@android.annotation.NonNull android.view.MotionEvent motionEvent) { throw new RuntimeException("Stub!"); }

public boolean onTrackballEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public void onUnbindInput() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onUpdateCursor(android.graphics.Rect newCursor) { throw new RuntimeException("Stub!"); }

public void onUpdateCursorAnchorInfo(android.view.inputmethod.CursorAnchorInfo cursorAnchorInfo) { throw new RuntimeException("Stub!"); }

public void onUpdateEditorToolType(int toolType) { throw new RuntimeException("Stub!"); }

public void onUpdateExtractedText(int token, android.view.inputmethod.ExtractedText text) { throw new RuntimeException("Stub!"); }

public void onUpdateExtractingViews(android.view.inputmethod.EditorInfo ei) { throw new RuntimeException("Stub!"); }

public void onUpdateExtractingVisibility(android.view.inputmethod.EditorInfo ei) { throw new RuntimeException("Stub!"); }

public void onUpdateSelection(int oldSelStart, int oldSelEnd, int newSelStart, int newSelEnd, int candidatesStart, int candidatesEnd) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onViewClicked(boolean focusChanged) { throw new RuntimeException("Stub!"); }

public void onWindowHidden() { throw new RuntimeException("Stub!"); }

public void onWindowShown() { throw new RuntimeException("Stub!"); }

public void requestHideSelf(int flags) { throw new RuntimeException("Stub!"); }

public final void requestShowSelf(int flags) { throw new RuntimeException("Stub!"); }

public boolean sendDefaultEditorAction(boolean fromEnterKey) { throw new RuntimeException("Stub!"); }

public void sendDownUpKeyEvents(int keyEventCode) { throw new RuntimeException("Stub!"); }

public void sendKeyChar(char charCode) { throw new RuntimeException("Stub!"); }

public void setBackDisposition(int disposition) { throw new RuntimeException("Stub!"); }

public void setCandidatesView(android.view.View view) { throw new RuntimeException("Stub!"); }

public void setCandidatesViewShown(boolean shown) { throw new RuntimeException("Stub!"); }

public void setExtractView(android.view.View view) { throw new RuntimeException("Stub!"); }

public void setExtractViewShown(boolean shown) { throw new RuntimeException("Stub!"); }

public void setInputView(android.view.View view) { throw new RuntimeException("Stub!"); }

public final void setStylusHandwritingRegion(@android.annotation.NonNull android.graphics.Region handwritingRegion) { throw new RuntimeException("Stub!"); }

public final void setStylusHandwritingSessionTimeout(@android.annotation.NonNull java.time.Duration duration) { throw new RuntimeException("Stub!"); }

public void setTheme(int theme) { throw new RuntimeException("Stub!"); }

public final boolean shouldOfferSwitchingToNextInputMethod() { throw new RuntimeException("Stub!"); }

public void showStatusIcon(int iconResId) { throw new RuntimeException("Stub!"); }

public void showWindow(boolean showInput) { throw new RuntimeException("Stub!"); }

public void switchInputMethod(java.lang.String id) { throw new RuntimeException("Stub!"); }

public final void switchInputMethod(java.lang.String id, android.view.inputmethod.InputMethodSubtype subtype) { throw new RuntimeException("Stub!"); }

public final boolean switchToNextInputMethod(boolean onlyCurrentIme) { throw new RuntimeException("Stub!"); }

public final boolean switchToPreviousInputMethod() { throw new RuntimeException("Stub!"); }

public void updateFullscreenMode() { throw new RuntimeException("Stub!"); }

public void updateInputViewShown() { throw new RuntimeException("Stub!"); }

public static final int BACK_DISPOSITION_ADJUST_NOTHING = 3; // 0x3

public static final int BACK_DISPOSITION_DEFAULT = 0; // 0x0

@Deprecated public static final int BACK_DISPOSITION_WILL_DISMISS = 2; // 0x2

@Deprecated public static final int BACK_DISPOSITION_WILL_NOT_DISMISS = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public class InputMethodImpl extends android.inputmethodservice.AbstractInputMethodService.AbstractInputMethodImpl {

public InputMethodImpl() { throw new RuntimeException("Stub!"); }

public void attachToken(android.os.IBinder token) { throw new RuntimeException("Stub!"); }

public void bindInput(android.view.inputmethod.InputBinding binding) { throw new RuntimeException("Stub!"); }

public void changeInputMethodSubtype(android.view.inputmethod.InputMethodSubtype subtype) { throw new RuntimeException("Stub!"); }

public void hideSoftInput(int flags, android.os.ResultReceiver resultReceiver) { throw new RuntimeException("Stub!"); }

public void restartInput(android.view.inputmethod.InputConnection ic, android.view.inputmethod.EditorInfo editorInfo) { throw new RuntimeException("Stub!"); }

public void showSoftInput(int flags, android.os.ResultReceiver resultReceiver) { throw new RuntimeException("Stub!"); }

public void startInput(android.view.inputmethod.InputConnection ic, android.view.inputmethod.EditorInfo editorInfo) { throw new RuntimeException("Stub!"); }

public void unbindInput() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class InputMethodSessionImpl extends android.inputmethodservice.AbstractInputMethodService.AbstractInputMethodSessionImpl {

public InputMethodSessionImpl() { throw new RuntimeException("Stub!"); }

public void appPrivateCommand(java.lang.String action, android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public void displayCompletions(android.view.inputmethod.CompletionInfo[] completions) { throw new RuntimeException("Stub!"); }

public void finishInput() { throw new RuntimeException("Stub!"); }

@Deprecated
public void toggleSoftInput(int showFlags, int hideFlags) { throw new RuntimeException("Stub!"); }

public void updateCursor(android.graphics.Rect newCursor) { throw new RuntimeException("Stub!"); }

public void updateCursorAnchorInfo(android.view.inputmethod.CursorAnchorInfo info) { throw new RuntimeException("Stub!"); }

public void updateExtractedText(int token, android.view.inputmethod.ExtractedText text) { throw new RuntimeException("Stub!"); }

public void updateSelection(int oldSelStart, int oldSelEnd, int newSelStart, int newSelEnd, int candidatesStart, int candidatesEnd) { throw new RuntimeException("Stub!"); }

public void viewClicked(boolean focusChanged) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Insets {

public Insets() { throw new RuntimeException("Stub!"); }

public static final int TOUCHABLE_INSETS_CONTENT = 1; // 0x1

public static final int TOUCHABLE_INSETS_FRAME = 0; // 0x0

public static final int TOUCHABLE_INSETS_REGION = 3; // 0x3

public static final int TOUCHABLE_INSETS_VISIBLE = 2; // 0x2

public int contentTopInsets;

public int touchableInsets;

public final android.graphics.Region touchableRegion;
{ touchableRegion = null; }

public int visibleTopInsets;
}

}

