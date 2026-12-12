/*
 * Copyright (C) 2015 The Android Open Source Project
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
public abstract class ViewStructure {

public ViewStructure() { throw new RuntimeException("Stub!"); }

public abstract int addChildCount(int num);

public abstract void asyncCommit();

public abstract android.view.ViewStructure asyncNewChild(int index);

public void clearCredentialManagerRequest() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public abstract android.view.autofill.AutofillId getAutofillId();

public abstract int getChildCount();

public abstract android.os.Bundle getExtras();

public abstract java.lang.CharSequence getHint();

@android.annotation.Nullable
public android.os.OutcomeReceiver<android.credentials.GetCredentialResponse,android.credentials.GetCredentialException> getPendingCredentialCallback() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.credentials.GetCredentialRequest getPendingCredentialRequest() { throw new RuntimeException("Stub!"); }

public abstract java.lang.CharSequence getText();

public abstract int getTextSelectionEnd();

public abstract int getTextSelectionStart();

public abstract boolean hasExtras();

public abstract android.view.ViewStructure newChild(int index);

public abstract android.view.ViewStructure.HtmlInfo.Builder newHtmlInfoBuilder(@android.annotation.NonNull java.lang.String tagName);

public abstract void setAccessibilityFocused(boolean state);

public abstract void setActivated(boolean state);

public abstract void setAlpha(float alpha);

public abstract void setAutofillHints(@android.annotation.Nullable java.lang.String[] hint);

public abstract void setAutofillId(@android.annotation.NonNull android.view.autofill.AutofillId id);

public abstract void setAutofillId(@android.annotation.NonNull android.view.autofill.AutofillId parentId, int virtualId);

public abstract void setAutofillOptions(java.lang.CharSequence[] options);

public abstract void setAutofillType(int type);

public abstract void setAutofillValue(android.view.autofill.AutofillValue value);

public abstract void setCheckable(boolean state);

public abstract void setChecked(boolean state);

public abstract void setChildCount(int num);

public abstract void setClassName(java.lang.String className);

public abstract void setClickable(boolean state);

public abstract void setContentDescription(java.lang.CharSequence contentDescription);

public abstract void setContextClickable(boolean state);

public abstract void setDataIsSensitive(boolean sensitive);

public abstract void setDimens(int left, int top, int scrollX, int scrollY, int width, int height);

public abstract void setElevation(float elevation);

public abstract void setEnabled(boolean state);

public abstract void setFocusable(boolean state);

public abstract void setFocused(boolean state);

public abstract void setHint(java.lang.CharSequence hint);

public void setHintIdEntry(@android.annotation.NonNull java.lang.String entryName) { throw new RuntimeException("Stub!"); }

public abstract void setHtmlInfo(@android.annotation.NonNull android.view.ViewStructure.HtmlInfo htmlInfo);

public abstract void setId(int id, java.lang.String packageName, java.lang.String typeName, java.lang.String entryName);

public void setImportantForAutofill(int mode) { throw new RuntimeException("Stub!"); }

public abstract void setInputType(int inputType);

public abstract void setLocaleList(android.os.LocaleList localeList);

public abstract void setLongClickable(boolean state);

public void setMaxTextEms(int maxEms) { throw new RuntimeException("Stub!"); }

public void setMaxTextLength(int maxLength) { throw new RuntimeException("Stub!"); }

public void setMinTextEms(int minEms) { throw new RuntimeException("Stub!"); }

public abstract void setOpaque(boolean opaque);

public void setPendingCredentialRequest(@android.annotation.NonNull android.credentials.GetCredentialRequest request, @android.annotation.NonNull android.os.OutcomeReceiver<android.credentials.GetCredentialResponse,android.credentials.GetCredentialException> callback) { throw new RuntimeException("Stub!"); }

public void setReceiveContentMimeTypes(@android.annotation.Nullable java.lang.String[] mimeTypes) { throw new RuntimeException("Stub!"); }

public abstract void setSelected(boolean state);

public abstract void setText(java.lang.CharSequence text);

public abstract void setText(java.lang.CharSequence text, int selectionStart, int selectionEnd);

public void setTextIdEntry(@android.annotation.NonNull java.lang.String entryName) { throw new RuntimeException("Stub!"); }

public abstract void setTextLines(int[] charOffsets, int[] baselines);

public abstract void setTextStyle(float size, int fgColor, int bgColor, int style);

public abstract void setTransformation(android.graphics.Matrix matrix);

public abstract void setVisibility(int visibility);

public abstract void setWebDomain(@android.annotation.Nullable java.lang.String domain);

public static final java.lang.String EXTRA_VIRTUAL_STRUCTURE_TYPE = "android.view.extra.VIRTUAL_STRUCTURE_TYPE";

public static final java.lang.String EXTRA_VIRTUAL_STRUCTURE_VERSION_NUMBER = "android.view.extra.VIRTUAL_STRUCTURE_VERSION_NUMBER";
@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class HtmlInfo {

public HtmlInfo() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public abstract java.util.List<android.util.Pair<java.lang.String,java.lang.String>> getAttributes();

@android.annotation.NonNull
public abstract java.lang.String getTag();
@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public abstract android.view.ViewStructure.HtmlInfo.Builder addAttribute(@android.annotation.NonNull java.lang.String name, @android.annotation.NonNull java.lang.String value);

public abstract android.view.ViewStructure.HtmlInfo build();
}

}

}

