/*
 * Copyright (C) 2010 The Android Open Source Project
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


package android.widget;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ListPopupWindow {

public ListPopupWindow(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

public ListPopupWindow(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs) { throw new RuntimeException("Stub!"); }

public ListPopupWindow(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs, int defStyleAttr) { throw new RuntimeException("Stub!"); }

public ListPopupWindow(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs, int defStyleAttr, int defStyleRes) { throw new RuntimeException("Stub!"); }

public void clearListSelection() { throw new RuntimeException("Stub!"); }

public android.view.View.OnTouchListener createDragToOpenListener(android.view.View src) { throw new RuntimeException("Stub!"); }

public void dismiss() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.View getAnchorView() { throw new RuntimeException("Stub!"); }

public int getAnimationStyle() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.drawable.Drawable getBackground() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Rect getEpicenterBounds() { throw new RuntimeException("Stub!"); }

public int getHeight() { throw new RuntimeException("Stub!"); }

public int getHorizontalOffset() { throw new RuntimeException("Stub!"); }

public int getInputMethodMode() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.widget.ListView getListView() { throw new RuntimeException("Stub!"); }

public int getPromptPosition() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.Object getSelectedItem() { throw new RuntimeException("Stub!"); }

public long getSelectedItemId() { throw new RuntimeException("Stub!"); }

public int getSelectedItemPosition() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.View getSelectedView() { throw new RuntimeException("Stub!"); }

public int getSoftInputMode() { throw new RuntimeException("Stub!"); }

public int getVerticalOffset() { throw new RuntimeException("Stub!"); }

public int getWidth() { throw new RuntimeException("Stub!"); }

public boolean isInputMethodNotNeeded() { throw new RuntimeException("Stub!"); }

public boolean isModal() { throw new RuntimeException("Stub!"); }

public boolean isShowing() { throw new RuntimeException("Stub!"); }

public boolean onKeyDown(int keyCode, @android.annotation.NonNull android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyPreIme(int keyCode, @android.annotation.NonNull android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyUp(int keyCode, @android.annotation.NonNull android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean performItemClick(int position) { throw new RuntimeException("Stub!"); }

public void postShow() { throw new RuntimeException("Stub!"); }

public void setAdapter(@android.annotation.Nullable android.widget.ListAdapter adapter) { throw new RuntimeException("Stub!"); }

public void setAnchorView(@android.annotation.Nullable android.view.View anchor) { throw new RuntimeException("Stub!"); }

public void setAnimationStyle(int animationStyle) { throw new RuntimeException("Stub!"); }

public void setBackgroundDrawable(@android.annotation.Nullable android.graphics.drawable.Drawable d) { throw new RuntimeException("Stub!"); }

public void setContentWidth(int width) { throw new RuntimeException("Stub!"); }

public void setDropDownGravity(int gravity) { throw new RuntimeException("Stub!"); }

public void setEpicenterBounds(@android.annotation.Nullable android.graphics.Rect bounds) { throw new RuntimeException("Stub!"); }

public void setHeight(int height) { throw new RuntimeException("Stub!"); }

public void setHorizontalOffset(int offset) { throw new RuntimeException("Stub!"); }

public void setInputMethodMode(int mode) { throw new RuntimeException("Stub!"); }

public void setListSelector(android.graphics.drawable.Drawable selector) { throw new RuntimeException("Stub!"); }

public void setModal(boolean modal) { throw new RuntimeException("Stub!"); }

public void setOnDismissListener(@android.annotation.Nullable android.widget.PopupWindow.OnDismissListener listener) { throw new RuntimeException("Stub!"); }

public void setOnItemClickListener(@android.annotation.Nullable android.widget.AdapterView.OnItemClickListener clickListener) { throw new RuntimeException("Stub!"); }

public void setOnItemSelectedListener(@android.annotation.Nullable android.widget.AdapterView.OnItemSelectedListener selectedListener) { throw new RuntimeException("Stub!"); }

public void setPromptPosition(int position) { throw new RuntimeException("Stub!"); }

public void setPromptView(@android.annotation.Nullable android.view.View prompt) { throw new RuntimeException("Stub!"); }

public void setSelection(int position) { throw new RuntimeException("Stub!"); }

public void setSoftInputMode(int mode) { throw new RuntimeException("Stub!"); }

public void setVerticalOffset(int offset) { throw new RuntimeException("Stub!"); }

public void setWidth(int width) { throw new RuntimeException("Stub!"); }

public void setWindowLayoutType(int layoutType) { throw new RuntimeException("Stub!"); }

public void show() { throw new RuntimeException("Stub!"); }

public static final int INPUT_METHOD_FROM_FOCUSABLE = 0; // 0x0

public static final int INPUT_METHOD_NEEDED = 1; // 0x1

public static final int INPUT_METHOD_NOT_NEEDED = 2; // 0x2

public static final int MATCH_PARENT = -1; // 0xffffffff

public static final int POSITION_PROMPT_ABOVE = 0; // 0x0

public static final int POSITION_PROMPT_BELOW = 1; // 0x1

public static final int WRAP_CONTENT = -2; // 0xfffffffe
}

