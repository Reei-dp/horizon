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
public class Keyboard {

@Deprecated
public Keyboard(android.content.Context context, int xmlLayoutResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public Keyboard(android.content.Context context, int xmlLayoutResId, int modeId) { throw new RuntimeException("Stub!"); }

@Deprecated
public Keyboard(android.content.Context context, int xmlLayoutResId, int modeId, int width, int height) { throw new RuntimeException("Stub!"); }

@Deprecated
public Keyboard(android.content.Context context, int layoutTemplateResId, java.lang.CharSequence characters, int columns, int horizontalPadding) { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.inputmethodservice.Keyboard.Key createKeyFromXml(android.content.res.Resources res, android.inputmethodservice.Keyboard.Row parent, int x, int y, android.content.res.XmlResourceParser parser) { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.inputmethodservice.Keyboard.Row createRowFromXml(android.content.res.Resources res, android.content.res.XmlResourceParser parser) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getHeight() { throw new RuntimeException("Stub!"); }

@Deprecated
protected int getHorizontalGap() { throw new RuntimeException("Stub!"); }

@Deprecated
protected int getKeyHeight() { throw new RuntimeException("Stub!"); }

@Deprecated
protected int getKeyWidth() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.inputmethodservice.Keyboard.Key> getKeys() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMinWidth() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.inputmethodservice.Keyboard.Key> getModifierKeys() { throw new RuntimeException("Stub!"); }

@Deprecated
public int[] getNearestKeys(int x, int y) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getShiftKeyIndex() { throw new RuntimeException("Stub!"); }

@Deprecated
protected int getVerticalGap() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isShifted() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void setHorizontalGap(int gap) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void setKeyHeight(int height) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void setKeyWidth(int width) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean setShifted(boolean shiftState) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void setVerticalGap(int gap) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int EDGE_BOTTOM = 8; // 0x8

@Deprecated public static final int EDGE_LEFT = 1; // 0x1

@Deprecated public static final int EDGE_RIGHT = 2; // 0x2

@Deprecated public static final int EDGE_TOP = 4; // 0x4

@Deprecated public static final int KEYCODE_ALT = -6; // 0xfffffffa

@Deprecated public static final int KEYCODE_CANCEL = -3; // 0xfffffffd

@Deprecated public static final int KEYCODE_DELETE = -5; // 0xfffffffb

@Deprecated public static final int KEYCODE_DONE = -4; // 0xfffffffc

@Deprecated public static final int KEYCODE_MODE_CHANGE = -2; // 0xfffffffe

@Deprecated public static final int KEYCODE_SHIFT = -1; // 0xffffffff
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Key {

@Deprecated
public Key(android.content.res.Resources res, android.inputmethodservice.Keyboard.Row parent, int x, int y, android.content.res.XmlResourceParser parser) { throw new RuntimeException("Stub!"); }

@Deprecated
public Key(android.inputmethodservice.Keyboard.Row parent) { throw new RuntimeException("Stub!"); }

@Deprecated
public int[] getCurrentDrawableState() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isInside(int x, int y) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPressed() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onReleased(boolean inside) { throw new RuntimeException("Stub!"); }

@Deprecated
public int squaredDistanceFrom(int x, int y) { throw new RuntimeException("Stub!"); }

@Deprecated public int[] codes;

@Deprecated public int edgeFlags;

@Deprecated public int gap;

@Deprecated public int height;

@Deprecated public android.graphics.drawable.Drawable icon;

@Deprecated public android.graphics.drawable.Drawable iconPreview;

@Deprecated public java.lang.CharSequence label;

@Deprecated public boolean modifier;

@Deprecated public boolean on;

@Deprecated public java.lang.CharSequence popupCharacters;

@Deprecated public int popupResId;

@Deprecated public boolean pressed;

@Deprecated public boolean repeatable;

@Deprecated public boolean sticky;

@Deprecated public java.lang.CharSequence text;

@Deprecated public int width;

@Deprecated public int x;

@Deprecated public int y;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Row {

@Deprecated
public Row(android.content.res.Resources res, android.inputmethodservice.Keyboard parent, android.content.res.XmlResourceParser parser) { throw new RuntimeException("Stub!"); }

@Deprecated
public Row(android.inputmethodservice.Keyboard parent) { throw new RuntimeException("Stub!"); }

@Deprecated public int defaultHeight;

@Deprecated public int defaultHorizontalGap;

@Deprecated public int defaultWidth;

@Deprecated public int mode;

@Deprecated public int rowEdgeFlags;

@Deprecated public int verticalGap;
}

}

