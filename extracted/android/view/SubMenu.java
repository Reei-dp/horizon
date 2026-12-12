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


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public interface SubMenu extends android.view.Menu {

public void clearHeader();

public android.view.MenuItem getItem();

public android.view.SubMenu setHeaderIcon(android.graphics.drawable.Drawable icon);

public android.view.SubMenu setHeaderIcon(int iconRes);

public android.view.SubMenu setHeaderTitle(int titleRes);

public android.view.SubMenu setHeaderTitle(java.lang.CharSequence title);

public android.view.SubMenu setHeaderView(android.view.View view);

public android.view.SubMenu setIcon(android.graphics.drawable.Drawable icon);

public android.view.SubMenu setIcon(int iconRes);
}

