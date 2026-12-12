/*
 * Copyright (C) 2008-2009 Google Inc.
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
@Deprecated
public class KeyboardView extends android.view.View implements android.view.View.OnClickListener {

@Deprecated
public KeyboardView(android.content.Context context, android.util.AttributeSet attrs) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public KeyboardView(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public KeyboardView(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr, int defStyleRes) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public void closing() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.inputmethodservice.Keyboard getKeyboard() { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.inputmethodservice.KeyboardView.OnKeyboardActionListener getOnKeyboardActionListener() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean handleBack() { throw new RuntimeException("Stub!"); }

@Deprecated
public void invalidateAllKeys() { throw new RuntimeException("Stub!"); }

@Deprecated
public void invalidateKey(int keyIndex) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isPreviewEnabled() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isProximityCorrectionEnabled() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isShifted() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onAttachedToWindow() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onClick(android.view.View v) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDetachedFromWindow() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDraw(android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onHoverEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean onLongPress(android.inputmethodservice.Keyboard.Key popupKey) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onSizeChanged(int w, int h, int oldw, int oldh) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onTouchEvent(android.view.MotionEvent me) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setKeyboard(android.inputmethodservice.Keyboard keyboard) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setOnKeyboardActionListener(android.inputmethodservice.KeyboardView.OnKeyboardActionListener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPopupOffset(int x, int y) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPopupParent(android.view.View v) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPreviewEnabled(boolean previewEnabled) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setProximityCorrectionEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean setShifted(boolean shifted) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setVerticalCorrection(int verticalOffset) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void swipeDown() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void swipeLeft() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void swipeRight() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void swipeUp() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnKeyboardActionListener {

@Deprecated
public void onKey(int primaryCode, int[] keyCodes);

@Deprecated
public void onPress(int primaryCode);

@Deprecated
public void onRelease(int primaryCode);

@Deprecated
public void onText(java.lang.CharSequence text);

@Deprecated
public void swipeDown();

@Deprecated
public void swipeLeft();

@Deprecated
public void swipeRight();

@Deprecated
public void swipeUp();
}

}

