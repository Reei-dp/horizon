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
public class Fragment implements android.content.ComponentCallbacks2, android.view.View.OnCreateContextMenuListener {

@Deprecated
public Fragment() { throw new RuntimeException("Stub!"); }

@Deprecated
public void dump(java.lang.String prefix, java.io.FileDescriptor fd, java.io.PrintWriter writer, java.lang.String[] args) { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.app.Activity getActivity() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getAllowEnterTransitionOverlap() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getAllowReturnTransitionOverlap() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.os.Bundle getArguments() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.app.FragmentManager getChildFragmentManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.Context getContext() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.transition.Transition getEnterTransition() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.transition.Transition getExitTransition() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.app.FragmentManager getFragmentManager() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public final java.lang.Object getHost() { throw new RuntimeException("Stub!"); }

@Deprecated
public final int getId() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.view.LayoutInflater getLayoutInflater() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.LoaderManager getLoaderManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.app.Fragment getParentFragment() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.transition.Transition getReenterTransition() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.content.res.Resources getResources() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean getRetainInstance() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.transition.Transition getReturnTransition() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.transition.Transition getSharedElementEnterTransition() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.transition.Transition getSharedElementReturnTransition() { throw new RuntimeException("Stub!"); }

@Deprecated
public final java.lang.String getString(int resId) { throw new RuntimeException("Stub!"); }

@Deprecated
public final java.lang.String getString(int resId, java.lang.Object... formatArgs) { throw new RuntimeException("Stub!"); }

@Deprecated
public final java.lang.String getTag() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.app.Fragment getTargetFragment() { throw new RuntimeException("Stub!"); }

@Deprecated
public final int getTargetRequestCode() { throw new RuntimeException("Stub!"); }

@Deprecated
public final java.lang.CharSequence getText(int resId) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getUserVisibleHint() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public android.view.View getView() { throw new RuntimeException("Stub!"); }

@Deprecated
public final int hashCode() { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.app.Fragment instantiate(android.content.Context context, java.lang.String fname) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.app.Fragment instantiate(android.content.Context context, java.lang.String fname, @android.annotation.Nullable android.os.Bundle args) { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isAdded() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isDetached() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isHidden() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isInLayout() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isRemoving() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isResumed() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isStateSaved() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isVisible() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onActivityCreated(@android.annotation.Nullable android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onActivityResult(int requestCode, int resultCode, android.content.Intent data) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onAttach(android.app.Activity activity) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onAttach(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onAttachFragment(android.app.Fragment childFragment) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onConfigurationChanged(android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onContextItemSelected(android.view.MenuItem item) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCreate(@android.annotation.Nullable android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.animation.Animator onCreateAnimator(int transit, boolean enter, int nextAnim) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCreateContextMenu(android.view.ContextMenu menu, android.view.View v, android.view.ContextMenu.ContextMenuInfo menuInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onCreateOptionsMenu(android.view.Menu menu, android.view.MenuInflater inflater) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public android.view.View onCreateView(android.view.LayoutInflater inflater, @android.annotation.Nullable android.view.ViewGroup container, android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDestroy() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDestroyOptionsMenu() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDestroyView() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDetach() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.view.LayoutInflater onGetLayoutInflater(android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onHiddenChanged(boolean hidden) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onInflate(android.app.Activity activity, android.util.AttributeSet attrs, android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onInflate(android.content.Context context, android.util.AttributeSet attrs, android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onInflate(android.util.AttributeSet attrs, android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onLowMemory() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onMultiWindowModeChanged(boolean isInMultiWindowMode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onMultiWindowModeChanged(boolean isInMultiWindowMode, android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onOptionsItemSelected(android.view.MenuItem item) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onOptionsMenuClosed(android.view.Menu menu) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPause() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPrepareOptionsMenu(android.view.Menu menu) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onRequestPermissionsResult(int requestCode, @android.annotation.NonNull java.lang.String[] permissions, @android.annotation.NonNull int[] grantResults) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onResume() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onSaveInstanceState(android.os.Bundle outState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onStart() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onStop() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onTrimMemory(int level) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onViewCreated(android.view.View view, @android.annotation.Nullable android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onViewStateRestored(android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

@Deprecated
public void postponeEnterTransition() { throw new RuntimeException("Stub!"); }

@Deprecated
public void registerForContextMenu(android.view.View view) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void requestPermissions(@android.annotation.NonNull java.lang.String[] permissions, int requestCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setAllowEnterTransitionOverlap(boolean allow) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setAllowReturnTransitionOverlap(boolean allow) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setArguments(android.os.Bundle args) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setEnterSharedElementCallback(android.app.SharedElementCallback callback) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setEnterTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setExitSharedElementCallback(android.app.SharedElementCallback callback) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setExitTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setHasOptionsMenu(boolean hasMenu) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setInitialSavedState(android.app.Fragment.SavedState state) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setMenuVisibility(boolean menuVisible) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setReenterTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setRetainInstance(boolean retain) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setReturnTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSharedElementEnterTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSharedElementReturnTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setTargetFragment(android.app.Fragment fragment, int requestCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setUserVisibleHint(boolean isVisibleToUser) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean shouldShowRequestPermissionRationale(@android.annotation.NonNull java.lang.String permission) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startActivity(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startActivity(android.content.Intent intent, android.os.Bundle options) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startActivityForResult(android.content.Intent intent, int requestCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startActivityForResult(android.content.Intent intent, int requestCode, android.os.Bundle options) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startIntentSenderForResult(android.content.IntentSender intent, int requestCode, @android.annotation.Nullable android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, android.os.Bundle options) throws android.content.IntentSender.SendIntentException { throw new RuntimeException("Stub!"); }

@Deprecated
public void startPostponedEnterTransition() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated
public void unregisterForContextMenu(android.view.View view) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class InstantiationException extends android.util.AndroidRuntimeException {

@Deprecated
public InstantiationException(java.lang.String msg, java.lang.Exception cause) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class SavedState implements android.os.Parcelable {

@Deprecated
SavedState() { throw new RuntimeException("Stub!"); }

@Deprecated
public int describeContents() { throw new RuntimeException("Stub!"); }

@Deprecated
public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated public static final android.os.Parcelable.ClassLoaderCreator<android.app.Fragment.SavedState> CREATOR;
static { CREATOR = null; }
}

}

