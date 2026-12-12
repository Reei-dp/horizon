/*
 * Copyright (C) 2006 The Android Open Source Project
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
public class ExpandableListActivity extends android.app.Activity implements android.widget.ExpandableListView.OnChildClickListener, android.widget.ExpandableListView.OnGroupCollapseListener, android.widget.ExpandableListView.OnGroupExpandListener, android.view.View.OnCreateContextMenuListener {

@Deprecated
public ExpandableListActivity() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.widget.ExpandableListAdapter getExpandableListAdapter() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.widget.ExpandableListView getExpandableListView() { throw new RuntimeException("Stub!"); }

@Deprecated
public long getSelectedId() { throw new RuntimeException("Stub!"); }

@Deprecated
public long getSelectedPosition() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onChildClick(android.widget.ExpandableListView parent, android.view.View v, int groupPosition, int childPosition, long id) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onContentChanged() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCreateContextMenu(android.view.ContextMenu menu, android.view.View v, android.view.ContextMenu.ContextMenuInfo menuInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onGroupCollapse(int groupPosition) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onGroupExpand(int groupPosition) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onRestoreInstanceState(android.os.Bundle state) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setListAdapter(android.widget.ExpandableListAdapter adapter) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean setSelectedChild(int groupPosition, int childPosition, boolean shouldExpandGroup) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSelectedGroup(int groupPosition) { throw new RuntimeException("Stub!"); }
}

