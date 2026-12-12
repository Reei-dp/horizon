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


package android.widget;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ArrayAdapter<T> extends android.widget.BaseAdapter implements android.widget.Filterable, android.widget.ThemedSpinnerAdapter {

public ArrayAdapter(@android.annotation.NonNull android.content.Context context, int resource) { throw new RuntimeException("Stub!"); }

public ArrayAdapter(@android.annotation.NonNull android.content.Context context, int resource, int textViewResourceId) { throw new RuntimeException("Stub!"); }

public ArrayAdapter(@android.annotation.NonNull android.content.Context context, int resource, int textViewResourceId, @android.annotation.NonNull java.util.List<T> objects) { throw new RuntimeException("Stub!"); }

public ArrayAdapter(@android.annotation.NonNull android.content.Context context, int resource, int textViewResourceId, @android.annotation.NonNull T[] objects) { throw new RuntimeException("Stub!"); }

public ArrayAdapter(@android.annotation.NonNull android.content.Context context, int resource, @android.annotation.NonNull java.util.List<T> objects) { throw new RuntimeException("Stub!"); }

public ArrayAdapter(@android.annotation.NonNull android.content.Context context, int resource, @android.annotation.NonNull T[] objects) { throw new RuntimeException("Stub!"); }

public void add(@android.annotation.Nullable T object) { throw new RuntimeException("Stub!"); }

public void addAll(@android.annotation.NonNull java.util.Collection<? extends T> collection) { throw new RuntimeException("Stub!"); }

public void addAll(T... items) { throw new RuntimeException("Stub!"); }

public void clear() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.widget.ArrayAdapter<java.lang.CharSequence> createFromResource(@android.annotation.NonNull android.content.Context context, int textArrayResId, int textViewResId) { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence[] getAutofillOptions() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.Context getContext() { throw new RuntimeException("Stub!"); }

public int getCount() { throw new RuntimeException("Stub!"); }

public android.view.View getDropDownView(int position, @androidx.annotation.RecentlyNullable android.view.View convertView, @androidx.annotation.RecentlyNonNull android.view.ViewGroup parent) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.res.Resources.Theme getDropDownViewTheme() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.widget.Filter getFilter() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public T getItem(int position) { throw new RuntimeException("Stub!"); }

public long getItemId(int position) { throw new RuntimeException("Stub!"); }

public int getPosition(@android.annotation.Nullable T item) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.View getView(int position, @android.annotation.Nullable android.view.View convertView, @android.annotation.NonNull android.view.ViewGroup parent) { throw new RuntimeException("Stub!"); }

public void insert(@android.annotation.Nullable T object, int index) { throw new RuntimeException("Stub!"); }

public void notifyDataSetChanged() { throw new RuntimeException("Stub!"); }

public void remove(@android.annotation.Nullable T object) { throw new RuntimeException("Stub!"); }

public void setDropDownViewResource(int resource) { throw new RuntimeException("Stub!"); }

public void setDropDownViewTheme(@android.annotation.Nullable android.content.res.Resources.Theme theme) { throw new RuntimeException("Stub!"); }

public void setNotifyOnChange(boolean notifyOnChange) { throw new RuntimeException("Stub!"); }

public void sort(@android.annotation.NonNull java.util.Comparator<? super T> comparator) { throw new RuntimeException("Stub!"); }
}

