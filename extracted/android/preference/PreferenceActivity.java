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
public abstract class PreferenceActivity extends android.app.ListActivity implements android.preference.PreferenceFragment.OnPreferenceStartFragmentCallback {

@Deprecated
public PreferenceActivity() { throw new RuntimeException("Stub!"); }

@Deprecated
public void addPreferencesFromIntent(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@Deprecated
public void addPreferencesFromResource(int preferencesResId) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.preference.Preference findPreference(java.lang.CharSequence key) { throw new RuntimeException("Stub!"); }

@Deprecated
public void finishPreferencePanel(android.app.Fragment caller, int resultCode, android.content.Intent resultData) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.preference.PreferenceManager getPreferenceManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.preference.PreferenceScreen getPreferenceScreen() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean hasHeaders() { throw new RuntimeException("Stub!"); }

@Deprecated
public void invalidateHeaders() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isMultiPane() { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean isValidFragment(java.lang.String fragmentName) { throw new RuntimeException("Stub!"); }

@Deprecated
public void loadHeadersFromResource(int resid, java.util.List<android.preference.PreferenceActivity.Header> target) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onActivityResult(int requestCode, int resultCode, android.content.Intent data) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onBackPressed() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onBuildHeaders(java.util.List<android.preference.PreferenceActivity.Header> target) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.Intent onBuildStartFragmentIntent(java.lang.String fragmentName, android.os.Bundle args, int titleRes, int shortTitleRes) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onContentChanged() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onCreate(@android.annotation.Nullable android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onDestroy() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.preference.PreferenceActivity.Header onGetInitialHeader() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.preference.PreferenceActivity.Header onGetNewHeader() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onHeaderClick(android.preference.PreferenceActivity.Header header, int position) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onIsHidingHeaders() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onIsMultiPane() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onListItemClick(android.widget.ListView l, android.view.View v, int position, long id) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onNewIntent(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onOptionsItemSelected(android.view.MenuItem item) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onPreferenceStartFragment(android.preference.PreferenceFragment caller, android.preference.Preference pref) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onPreferenceTreeClick(android.preference.PreferenceScreen preferenceScreen, android.preference.Preference preference) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onRestoreInstanceState(android.os.Bundle state) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onSaveInstanceState(android.os.Bundle outState) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onStop() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setListFooter(android.view.View view) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setParentTitle(java.lang.CharSequence title, java.lang.CharSequence shortTitle, android.view.View.OnClickListener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPreferenceScreen(android.preference.PreferenceScreen preferenceScreen) { throw new RuntimeException("Stub!"); }

@Deprecated
public void showBreadCrumbs(java.lang.CharSequence title, java.lang.CharSequence shortTitle) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startPreferenceFragment(android.app.Fragment fragment, boolean push) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startPreferencePanel(java.lang.String fragmentClass, android.os.Bundle args, int titleRes, java.lang.CharSequence titleText, android.app.Fragment resultTo, int resultRequestCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startWithFragment(java.lang.String fragmentName, android.os.Bundle args, android.app.Fragment resultTo, int resultRequestCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startWithFragment(java.lang.String fragmentName, android.os.Bundle args, android.app.Fragment resultTo, int resultRequestCode, int titleRes, int shortTitleRes) { throw new RuntimeException("Stub!"); }

@Deprecated
public void switchToHeader(android.preference.PreferenceActivity.Header header) { throw new RuntimeException("Stub!"); }

@Deprecated
public void switchToHeader(java.lang.String fragmentName, android.os.Bundle args) { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String EXTRA_NO_HEADERS = ":android:no_headers";

@Deprecated public static final java.lang.String EXTRA_SHOW_FRAGMENT = ":android:show_fragment";

@Deprecated public static final java.lang.String EXTRA_SHOW_FRAGMENT_ARGUMENTS = ":android:show_fragment_args";

@Deprecated public static final java.lang.String EXTRA_SHOW_FRAGMENT_SHORT_TITLE = ":android:show_fragment_short_title";

@Deprecated public static final java.lang.String EXTRA_SHOW_FRAGMENT_TITLE = ":android:show_fragment_title";

@Deprecated public static final long HEADER_ID_UNDEFINED = -1L; // 0xffffffffffffffffL
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Header implements android.os.Parcelable {

@Deprecated
public Header() { throw new RuntimeException("Stub!"); }

@Deprecated
public int describeContents() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getBreadCrumbShortTitle(android.content.res.Resources res) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getBreadCrumbTitle(android.content.res.Resources res) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getSummary(android.content.res.Resources res) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.CharSequence getTitle(android.content.res.Resources res) { throw new RuntimeException("Stub!"); }

@Deprecated
public void readFromParcel(android.os.Parcel in) { throw new RuntimeException("Stub!"); }

@Deprecated
public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated @android.annotation.NonNull public static final android.os.Parcelable.Creator<android.preference.PreferenceActivity.Header> CREATOR;
static { CREATOR = null; }

@Deprecated public java.lang.CharSequence breadCrumbShortTitle;

@Deprecated public int breadCrumbShortTitleRes;

@Deprecated public java.lang.CharSequence breadCrumbTitle;

@Deprecated public int breadCrumbTitleRes;

@Deprecated public android.os.Bundle extras;

@Deprecated public java.lang.String fragment;

@Deprecated public android.os.Bundle fragmentArguments;

@Deprecated public int iconRes;

@Deprecated public long id = -1L; // 0xffffffffffffffffL

@Deprecated public android.content.Intent intent;

@Deprecated public java.lang.CharSequence summary;

@Deprecated public int summaryRes;

@Deprecated public java.lang.CharSequence title;

@Deprecated public int titleRes;
}

}

