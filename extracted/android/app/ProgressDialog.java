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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class ProgressDialog extends android.app.AlertDialog {

@Deprecated
public ProgressDialog(android.content.Context context) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public ProgressDialog(android.content.Context context, int theme) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public int getMax() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getProgress() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getSecondaryProgress() { throw new RuntimeException("Stub!"); }

@Deprecated
public void incrementProgressBy(int diff) { throw new RuntimeException("Stub!"); }

@Deprecated
public void incrementSecondaryProgressBy(int diff) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isIndeterminate() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onCreate(android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onStart() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onStop() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setIndeterminate(boolean indeterminate) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setIndeterminateDrawable(android.graphics.drawable.Drawable d) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setMax(int max) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setMessage(java.lang.CharSequence message) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setProgress(int value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setProgressDrawable(android.graphics.drawable.Drawable d) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setProgressNumberFormat(java.lang.String format) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setProgressPercentFormat(java.text.NumberFormat format) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setProgressStyle(int style) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSecondaryProgress(int secondaryProgress) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.app.ProgressDialog show(android.content.Context context, java.lang.CharSequence title, java.lang.CharSequence message) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.app.ProgressDialog show(android.content.Context context, java.lang.CharSequence title, java.lang.CharSequence message, boolean indeterminate) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.app.ProgressDialog show(android.content.Context context, java.lang.CharSequence title, java.lang.CharSequence message, boolean indeterminate, boolean cancelable) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.app.ProgressDialog show(android.content.Context context, java.lang.CharSequence title, java.lang.CharSequence message, boolean indeterminate, boolean cancelable, android.content.DialogInterface.OnCancelListener cancelListener) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int STYLE_HORIZONTAL = 1; // 0x1

@Deprecated public static final int STYLE_SPINNER = 0; // 0x0
}

