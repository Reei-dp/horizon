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
public abstract class LauncherActivity extends android.app.ListActivity {

@Deprecated
public LauncherActivity() { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.content.Intent getTargetIntent() { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.content.Intent intentForPosition(int position) { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.app.LauncherActivity.ListItem itemForPosition(int position) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.app.LauncherActivity.ListItem> makeListItems() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onCreate(android.os.Bundle icicle) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onListItemClick(android.widget.ListView l, android.view.View v, int position, long id) { throw new RuntimeException("Stub!"); }

@Deprecated
protected java.util.List<android.content.pm.ResolveInfo> onQueryPackageManager(android.content.Intent queryIntent) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onSetContentView() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setTitle(int titleId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setTitle(java.lang.CharSequence title) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class IconResizer {

@Deprecated
public IconResizer() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.graphics.drawable.Drawable createIconThumbnail(android.graphics.drawable.Drawable icon) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class ListItem {

@Deprecated
public ListItem() { throw new RuntimeException("Stub!"); }

@Deprecated public java.lang.String className;

@Deprecated public android.os.Bundle extras;

@Deprecated public android.graphics.drawable.Drawable icon;

@Deprecated public java.lang.CharSequence label;

@Deprecated public java.lang.String packageName;

@Deprecated public android.content.pm.ResolveInfo resolveInfo;
}

}

