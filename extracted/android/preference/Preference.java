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
public class Preference implements java.lang.Comparable<android.preference.Preference> {

@Deprecated
public Preference(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public Preference(android.content.Context context, android.util.AttributeSet attrs) { throw new RuntimeException("Stub!"); }

@Deprecated
public Preference(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr) { throw new RuntimeException("Stub!"); }

@Deprecated
public Preference(android.content.Context context, android.util.AttributeSet attrs, int defStyleAttr, int defStyleRes) { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean callChangeListener(java.lang.Object newValue) { throw new RuntimeException("Stub!"); }

@Deprecated
public int compareTo(android.preference.Preference another) { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.preference.Preference findPreferenceInHierarchy(java.lang.String key) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.Context getContext() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getDependency() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.SharedPreferences.Editor getEditor() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.os.Bundle getExtras() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getFragment() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.graphics.drawable.Drawable getIcon() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.Intent getIntent() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getKey() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getLayoutResource() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.preference.Preference.OnPreferenceChangeListener getOnPreferenceChangeListener() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.preference.Preference.OnPreferenceClickListener getOnPreferenceClickListener() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getOrder() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public android.preference.PreferenceGroup getParent() { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean getPersistedBoolean(boolean defaultReturnValue) { throw new RuntimeException("Stub!"); }

@Deprecated
protected float getPersistedFloat(float defaultReturnValue) { throw new RuntimeException("Stub!"); }

@Deprecated
protected int getPersistedInt(int defaultReturnValue) { throw new RuntimeException("Stub!"); }

@Deprecated
protected long getPersistedLong(long defaultReturnValue) { throw new RuntimeException("Stub!"); }

@Deprecated
protected java.lang.String getPersistedString(java.lang.String defaultReturnValue) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.Set<java.lang.String> getPersistedStringSet(java.util.Set<java.lang.String> defaultReturnValue) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public android.preference.PreferenceDataStore getPreferenceDataStore() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.preference.PreferenceManager getPreferenceManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.SharedPreferences getSharedPreferences() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getShouldDisableView() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getSummary() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getTitle() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getTitleRes() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.view.View getView(android.view.View convertView, android.view.ViewGroup parent) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getWidgetLayoutResource() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean hasKey() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isEnabled() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isIconSpaceReserved() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isPersistent() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isRecycleEnabled() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isSelectable() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isSingleLineTitle() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void notifyChanged() { throw new RuntimeException("Stub!"); }

@Deprecated
public void notifyDependencyChange(boolean disableDependents) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void notifyHierarchyChanged() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onAttachedToActivity() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onAttachedToHierarchy(android.preference.PreferenceManager preferenceManager) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onBindView(android.view.View view) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onClick() { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.view.View onCreateView(android.view.ViewGroup parent) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDependencyChanged(android.preference.Preference dependency, boolean disableDependent) { throw new RuntimeException("Stub!"); }

@Deprecated
protected java.lang.Object onGetDefaultValue(android.content.res.TypedArray a, int index) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onParentChanged(android.preference.Preference parent, boolean disableChild) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onPrepareForRemoval() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onRestoreInstanceState(android.os.Parcelable state) { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.os.Parcelable onSaveInstanceState() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onSetInitialValue(boolean restorePersistedValue, java.lang.Object defaultValue) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.os.Bundle peekExtras() { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean persistBoolean(boolean value) { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean persistFloat(float value) { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean persistInt(int value) { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean persistLong(long value) { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean persistString(java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean persistStringSet(java.util.Set<java.lang.String> values) { throw new RuntimeException("Stub!"); }

@Deprecated
public void restoreHierarchyState(android.os.Bundle container) { throw new RuntimeException("Stub!"); }

@Deprecated
public void saveHierarchyState(android.os.Bundle container) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDefaultValue(java.lang.Object defaultValue) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setDependency(java.lang.String dependencyKey) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setFragment(java.lang.String fragment) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setIcon(android.graphics.drawable.Drawable icon) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setIcon(int iconResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setIconSpaceReserved(boolean iconSpaceReserved) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setIntent(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setKey(java.lang.String key) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setLayoutResource(int layoutResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setOnPreferenceChangeListener(android.preference.Preference.OnPreferenceChangeListener onPreferenceChangeListener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setOnPreferenceClickListener(android.preference.Preference.OnPreferenceClickListener onPreferenceClickListener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setOrder(int order) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPersistent(boolean persistent) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPreferenceDataStore(android.preference.PreferenceDataStore dataStore) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setRecycleEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSelectable(boolean selectable) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setShouldDisableView(boolean shouldDisableView) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSingleLineTitle(boolean singleLineTitle) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSummary(int summaryResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSummary(java.lang.CharSequence summary) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setTitle(int titleResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setTitle(java.lang.CharSequence title) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setWidgetLayoutResource(int widgetLayoutResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean shouldCommit() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean shouldDisableDependents() { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean shouldPersist() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int DEFAULT_ORDER = 2147483647; // 0x7fffffff
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class BaseSavedState extends android.view.AbsSavedState {

@Deprecated
public BaseSavedState(android.os.Parcel source) { super((android.os.Parcel)null); throw new RuntimeException("Stub!"); }

@Deprecated
public BaseSavedState(android.os.Parcelable superState) { super((android.os.Parcel)null); throw new RuntimeException("Stub!"); }

@Deprecated @android.annotation.NonNull public static final android.os.Parcelable.Creator<android.preference.Preference.BaseSavedState> CREATOR;
static { CREATOR = null; }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnPreferenceChangeListener {

@Deprecated
public boolean onPreferenceChange(android.preference.Preference preference, java.lang.Object newValue);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnPreferenceClickListener {

@Deprecated
public boolean onPreferenceClick(android.preference.Preference preference);
}

}

