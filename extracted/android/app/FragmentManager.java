/*
 * Copyright (C) 2010 The Android Open Source Project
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
public abstract class FragmentManager {

@Deprecated
public FragmentManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract void addOnBackStackChangedListener(android.app.FragmentManager.OnBackStackChangedListener listener);

@Deprecated
public abstract android.app.FragmentTransaction beginTransaction();

@Deprecated
public abstract void dump(java.lang.String prefix, java.io.FileDescriptor fd, java.io.PrintWriter writer, java.lang.String[] args);

@Deprecated
public static void enableDebugLogging(boolean enabled) { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract boolean executePendingTransactions();

@Deprecated
public abstract android.app.Fragment findFragmentById(int id);

@Deprecated
public abstract android.app.Fragment findFragmentByTag(java.lang.String tag);

@Deprecated
public abstract android.app.FragmentManager.BackStackEntry getBackStackEntryAt(int index);

@Deprecated
public abstract int getBackStackEntryCount();

@Deprecated
public abstract android.app.Fragment getFragment(android.os.Bundle bundle, java.lang.String key);

@Deprecated
public abstract java.util.List<android.app.Fragment> getFragments();

@Deprecated
public abstract android.app.Fragment getPrimaryNavigationFragment();

@Deprecated
public void invalidateOptionsMenu() { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract boolean isDestroyed();

@Deprecated
public abstract boolean isStateSaved();

@Deprecated
public abstract void popBackStack();

@Deprecated
public abstract void popBackStack(int id, int flags);

@Deprecated
public abstract void popBackStack(java.lang.String name, int flags);

@Deprecated
public abstract boolean popBackStackImmediate();

@Deprecated
public abstract boolean popBackStackImmediate(int id, int flags);

@Deprecated
public abstract boolean popBackStackImmediate(java.lang.String name, int flags);

@Deprecated
public abstract void putFragment(android.os.Bundle bundle, java.lang.String key, android.app.Fragment fragment);

@Deprecated
public abstract void registerFragmentLifecycleCallbacks(android.app.FragmentManager.FragmentLifecycleCallbacks cb, boolean recursive);

@Deprecated
public abstract void removeOnBackStackChangedListener(android.app.FragmentManager.OnBackStackChangedListener listener);

@Deprecated
public abstract android.app.Fragment.SavedState saveFragmentInstanceState(android.app.Fragment f);

@Deprecated
public abstract void unregisterFragmentLifecycleCallbacks(android.app.FragmentManager.FragmentLifecycleCallbacks cb);

@Deprecated public static final int POP_BACK_STACK_INCLUSIVE = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface BackStackEntry {

@Deprecated
public java.lang.CharSequence getBreadCrumbShortTitle();

@Deprecated
public int getBreadCrumbShortTitleRes();

@Deprecated
public java.lang.CharSequence getBreadCrumbTitle();

@Deprecated
public int getBreadCrumbTitleRes();

@Deprecated
public int getId();

@Deprecated
public java.lang.String getName();
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public abstract static class FragmentLifecycleCallbacks {

@Deprecated
public FragmentLifecycleCallbacks() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentActivityCreated(android.app.FragmentManager fm, android.app.Fragment f, android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentAttached(android.app.FragmentManager fm, android.app.Fragment f, android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentCreated(android.app.FragmentManager fm, android.app.Fragment f, android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentDestroyed(android.app.FragmentManager fm, android.app.Fragment f) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentDetached(android.app.FragmentManager fm, android.app.Fragment f) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentPaused(android.app.FragmentManager fm, android.app.Fragment f) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentPreAttached(android.app.FragmentManager fm, android.app.Fragment f, android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentPreCreated(android.app.FragmentManager fm, android.app.Fragment f, android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentResumed(android.app.FragmentManager fm, android.app.Fragment f) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentSaveInstanceState(android.app.FragmentManager fm, android.app.Fragment f, android.os.Bundle outState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentStarted(android.app.FragmentManager fm, android.app.Fragment f) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentStopped(android.app.FragmentManager fm, android.app.Fragment f) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentViewCreated(android.app.FragmentManager fm, android.app.Fragment f, android.view.View v, android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onFragmentViewDestroyed(android.app.FragmentManager fm, android.app.Fragment f) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnBackStackChangedListener {

@Deprecated
public void onBackStackChanged();
}

}

