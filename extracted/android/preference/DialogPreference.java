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


package android.preference;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public abstract class DialogPreference extends android.preference.Preference implements android.content.DialogInterface.OnClickListener, android.content.DialogInterface.OnDismissListener, android.preference.PreferenceManager.OnActivityDestroyListener {

@Deprecated
public DialogPreference(android.content.Context context) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public DialogPreference(android.content.Context context, android.util.AttributeSet attrs) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public DialogPreference(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public DialogPreference(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr, int defStyleRes) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.Dialog getDialog() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.graphics.drawable.Drawable getDialogIcon() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getDialogLayoutResource() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getDialogMessage() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getDialogTitle() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getNegativeButtonText() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getPositiveButtonText() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onActivityDestroy() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onBindDialogView(android.view.View view) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onClick() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onClick(android.content.DialogInterface dialog, int which) { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.view.View onCreateDialogView() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onDialogClosed(boolean positiveResult) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDismiss(android.content.DialogInterface dialog) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onPrepareDialogBuilder(android.app.AlertDialog.Builder builder) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onRestoreInstanceState(android.os.Parcelable state) { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.os.Parcelable onSaveInstanceState() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDialogIcon(android.graphics.drawable.Drawable dialogIcon) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDialogIcon(int dialogIconRes) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDialogLayoutResource(int dialogLayoutResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDialogMessage(int dialogMessageResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDialogMessage(java.lang.CharSequence dialogMessage) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDialogTitle(int dialogTitleResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDialogTitle(java.lang.CharSequence dialogTitle) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setNegativeButtonText(int negativeButtonTextResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setNegativeButtonText(java.lang.CharSequence negativeButtonText) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPositiveButtonText(int positiveButtonTextResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPositiveButtonText(java.lang.CharSequence positiveButtonText) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void showDialog(android.os.Bundle state) { throw new RuntimeException("Stub!"); }
}

