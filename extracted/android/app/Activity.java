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
public class Activity extends android.view.ContextThemeWrapper implements android.content.ComponentCallbacks2, android.view.KeyEvent.Callback, android.view.LayoutInflater.Factory2, android.view.View.OnCreateContextMenuListener, android.view.Window.Callback {

public Activity() { throw new RuntimeException("Stub!"); }

public void addContentView(android.view.View view, android.view.ViewGroup.LayoutParams params) { throw new RuntimeException("Stub!"); }

protected void attachBaseContext(android.content.Context newBase) { throw new RuntimeException("Stub!"); }

public void clearOverrideActivityTransition(int overrideType) { throw new RuntimeException("Stub!"); }

public void closeContextMenu() { throw new RuntimeException("Stub!"); }

public void closeOptionsMenu() { throw new RuntimeException("Stub!"); }

public android.app.PendingIntent createPendingResult(int requestCode, @android.annotation.NonNull android.content.Intent data, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void dismissDialog(int id) { throw new RuntimeException("Stub!"); }

public final void dismissKeyboardShortcutsHelper() { throw new RuntimeException("Stub!"); }

public boolean dispatchGenericMotionEvent(android.view.MotionEvent ev) { throw new RuntimeException("Stub!"); }

public boolean dispatchKeyEvent(android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean dispatchKeyShortcutEvent(android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent event) { throw new RuntimeException("Stub!"); }

public boolean dispatchTouchEvent(android.view.MotionEvent ev) { throw new RuntimeException("Stub!"); }

public boolean dispatchTrackballEvent(android.view.MotionEvent ev) { throw new RuntimeException("Stub!"); }

public void dump(@android.annotation.NonNull java.lang.String prefix, @android.annotation.Nullable java.io.FileDescriptor fd, @android.annotation.NonNull java.io.PrintWriter writer, @android.annotation.Nullable java.lang.String[] args) { throw new RuntimeException("Stub!"); }

@Deprecated
public void enterPictureInPictureMode() { throw new RuntimeException("Stub!"); }

public boolean enterPictureInPictureMode(@android.annotation.NonNull android.app.PictureInPictureParams params) { throw new RuntimeException("Stub!"); }

public <T extends android.view.View> T findViewById(int id) { throw new RuntimeException("Stub!"); }

public void finish() { throw new RuntimeException("Stub!"); }

public void finishActivity(int requestCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void finishActivityFromChild(@android.annotation.NonNull android.app.Activity child, int requestCode) { throw new RuntimeException("Stub!"); }

public void finishAffinity() { throw new RuntimeException("Stub!"); }

public void finishAfterTransition() { throw new RuntimeException("Stub!"); }

public void finishAndRemoveTask() { throw new RuntimeException("Stub!"); }

@Deprecated
public void finishFromChild(android.app.Activity child) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.ActionBar getActionBar() { throw new RuntimeException("Stub!"); }

public final android.app.Application getApplication() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.ComponentCaller getCaller() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.ComponentName getCallingActivity() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getCallingPackage() { throw new RuntimeException("Stub!"); }

public int getChangingConfigurations() { throw new RuntimeException("Stub!"); }

public android.content.ComponentName getComponentName() { throw new RuntimeException("Stub!"); }

public android.transition.Scene getContentScene() { throw new RuntimeException("Stub!"); }

public android.transition.TransitionManager getContentTransitionManager() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.ComponentCaller getCurrentCaller() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.View getCurrentFocus() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.FragmentManager getFragmentManager() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.ComponentCaller getInitialCaller() { throw new RuntimeException("Stub!"); }

public android.content.Intent getIntent() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.Object getLastNonConfigurationInstance() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getLaunchedFromPackage() { throw new RuntimeException("Stub!"); }

public int getLaunchedFromUid() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.LayoutInflater getLayoutInflater() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.LoaderManager getLoaderManager() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getLocalClassName() { throw new RuntimeException("Stub!"); }

public int getMaxNumPictureInPictureActions() { throw new RuntimeException("Stub!"); }

public final android.media.session.MediaController getMediaController() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.view.MenuInflater getMenuInflater() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.window.OnBackInvokedDispatcher getOnBackInvokedDispatcher() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.app.Activity getParent() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.Intent getParentActivityIntent() { throw new RuntimeException("Stub!"); }

public android.content.SharedPreferences getPreferences(int mode) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.net.Uri getReferrer() { throw new RuntimeException("Stub!"); }

public int getRequestedOrientation() { throw new RuntimeException("Stub!"); }

public final android.view.SearchEvent getSearchEvent() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final android.window.SplashScreen getSplashScreen() { throw new RuntimeException("Stub!"); }

public java.lang.Object getSystemService(@androidx.annotation.RecentlyNonNull java.lang.String name) { throw new RuntimeException("Stub!"); }

public int getTaskId() { throw new RuntimeException("Stub!"); }

public final java.lang.CharSequence getTitle() { throw new RuntimeException("Stub!"); }

public final int getTitleColor() { throw new RuntimeException("Stub!"); }

public android.app.VoiceInteractor getVoiceInteractor() { throw new RuntimeException("Stub!"); }

public final int getVolumeControlStream() { throw new RuntimeException("Stub!"); }

public android.view.Window getWindow() { throw new RuntimeException("Stub!"); }

public android.view.WindowManager getWindowManager() { throw new RuntimeException("Stub!"); }

public boolean hasWindowFocus() { throw new RuntimeException("Stub!"); }

public void invalidateOptionsMenu() { throw new RuntimeException("Stub!"); }

public boolean isActivityTransitionRunning() { throw new RuntimeException("Stub!"); }

public boolean isChangingConfigurations() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean isChild() { throw new RuntimeException("Stub!"); }

public boolean isDestroyed() { throw new RuntimeException("Stub!"); }

public boolean isFinishing() { throw new RuntimeException("Stub!"); }

public boolean isImmersive() { throw new RuntimeException("Stub!"); }

public boolean isInMultiWindowMode() { throw new RuntimeException("Stub!"); }

public boolean isInPictureInPictureMode() { throw new RuntimeException("Stub!"); }

public boolean isLaunchedFromBubble() { throw new RuntimeException("Stub!"); }

public boolean isLocalVoiceInteractionSupported() { throw new RuntimeException("Stub!"); }

public boolean isTaskRoot() { throw new RuntimeException("Stub!"); }

public boolean isVoiceInteraction() { throw new RuntimeException("Stub!"); }

public boolean isVoiceInteractionRoot() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.database.Cursor managedQuery(android.net.Uri uri, java.lang.String[] projection, java.lang.String selection, java.lang.String[] selectionArgs, java.lang.String sortOrder) { throw new RuntimeException("Stub!"); }

public boolean moveTaskToBack(boolean nonRoot) { throw new RuntimeException("Stub!"); }

public boolean navigateUpTo(android.content.Intent upIntent) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean navigateUpToFromChild(android.app.Activity child, android.content.Intent upIntent) { throw new RuntimeException("Stub!"); }

public void onActionModeFinished(android.view.ActionMode mode) { throw new RuntimeException("Stub!"); }

public void onActionModeStarted(android.view.ActionMode mode) { throw new RuntimeException("Stub!"); }

public void onActivityReenter(int resultCode, android.content.Intent data) { throw new RuntimeException("Stub!"); }

protected void onActivityResult(int requestCode, int resultCode, android.content.Intent data) { throw new RuntimeException("Stub!"); }

public void onActivityResult(int requestCode, int resultCode, @android.annotation.Nullable android.content.Intent data, @android.annotation.NonNull android.app.ComponentCaller caller) { throw new RuntimeException("Stub!"); }

protected void onApplyThemeResource(android.content.res.Resources.Theme theme, int resid, boolean first) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onAttachFragment(android.app.Fragment fragment) { throw new RuntimeException("Stub!"); }

public void onAttachedToWindow() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onBackPressed() { throw new RuntimeException("Stub!"); }

protected void onChildTitleChanged(android.app.Activity childActivity, java.lang.CharSequence title) { throw new RuntimeException("Stub!"); }

public void onConfigurationChanged(@android.annotation.NonNull android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

public void onContentChanged() { throw new RuntimeException("Stub!"); }

public boolean onContextItemSelected(@android.annotation.NonNull android.view.MenuItem item) { throw new RuntimeException("Stub!"); }

public void onContextMenuClosed(@android.annotation.NonNull android.view.Menu menu) { throw new RuntimeException("Stub!"); }

protected void onCreate(@android.annotation.Nullable android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

public void onCreate(@android.annotation.Nullable android.os.Bundle savedInstanceState, @android.annotation.Nullable android.os.PersistableBundle persistentState) { throw new RuntimeException("Stub!"); }

public void onCreateContextMenu(android.view.ContextMenu menu, android.view.View v, android.view.ContextMenu.ContextMenuInfo menuInfo) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence onCreateDescription() { throw new RuntimeException("Stub!"); }

@Deprecated
protected android.app.Dialog onCreateDialog(int id) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
protected android.app.Dialog onCreateDialog(int id, android.os.Bundle args) { throw new RuntimeException("Stub!"); }

public void onCreateNavigateUpTaskStack(android.app.TaskStackBuilder builder) { throw new RuntimeException("Stub!"); }

public boolean onCreateOptionsMenu(android.view.Menu menu) { throw new RuntimeException("Stub!"); }

public boolean onCreatePanelMenu(int featureId, @android.annotation.NonNull android.view.Menu menu) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.View onCreatePanelView(int featureId) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onCreateThumbnail(android.graphics.Bitmap outBitmap, android.graphics.Canvas canvas) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.View onCreateView(@android.annotation.Nullable android.view.View parent, @android.annotation.NonNull java.lang.String name, @android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.util.AttributeSet attrs) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.View onCreateView(@android.annotation.NonNull java.lang.String name, @android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.util.AttributeSet attrs) { throw new RuntimeException("Stub!"); }

protected void onDestroy() { throw new RuntimeException("Stub!"); }

public void onDetachedFromWindow() { throw new RuntimeException("Stub!"); }

public void onEnterAnimationComplete() { throw new RuntimeException("Stub!"); }

public boolean onGenericMotionEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public void onGetDirectActions(@android.annotation.NonNull android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.function.Consumer<java.util.List<android.app.DirectAction>> callback) { throw new RuntimeException("Stub!"); }

public boolean onKeyDown(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyLongPress(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyMultiple(int keyCode, int repeatCount, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyShortcut(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public boolean onKeyUp(int keyCode, android.view.KeyEvent event) { throw new RuntimeException("Stub!"); }

public void onLocalVoiceInteractionStarted() { throw new RuntimeException("Stub!"); }

public void onLocalVoiceInteractionStopped() { throw new RuntimeException("Stub!"); }

public void onLowMemory() { throw new RuntimeException("Stub!"); }

public boolean onMenuItemSelected(int featureId, @android.annotation.NonNull android.view.MenuItem item) { throw new RuntimeException("Stub!"); }

public boolean onMenuOpened(int featureId, @android.annotation.NonNull android.view.Menu menu) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onMultiWindowModeChanged(boolean isInMultiWindowMode) { throw new RuntimeException("Stub!"); }

public void onMultiWindowModeChanged(boolean isInMultiWindowMode, android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

public boolean onNavigateUp() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean onNavigateUpFromChild(android.app.Activity child) { throw new RuntimeException("Stub!"); }

protected void onNewIntent(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onNewIntent(@android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.app.ComponentCaller caller) { throw new RuntimeException("Stub!"); }

public boolean onOptionsItemSelected(@android.annotation.NonNull android.view.MenuItem item) { throw new RuntimeException("Stub!"); }

public void onOptionsMenuClosed(android.view.Menu menu) { throw new RuntimeException("Stub!"); }

public void onPanelClosed(int featureId, @android.annotation.NonNull android.view.Menu menu) { throw new RuntimeException("Stub!"); }

protected void onPause() { throw new RuntimeException("Stub!"); }

public void onPerformDirectAction(@android.annotation.NonNull java.lang.String actionId, @android.annotation.NonNull android.os.Bundle arguments, @android.annotation.NonNull android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.function.Consumer<android.os.Bundle> resultListener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode) { throw new RuntimeException("Stub!"); }

public void onPictureInPictureModeChanged(boolean isInPictureInPictureMode, android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

public boolean onPictureInPictureRequested() { throw new RuntimeException("Stub!"); }

public void onPictureInPictureUiStateChanged(@android.annotation.NonNull android.app.PictureInPictureUiState pipState) { throw new RuntimeException("Stub!"); }

protected void onPostCreate(@android.annotation.Nullable android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

public void onPostCreate(@android.annotation.Nullable android.os.Bundle savedInstanceState, @android.annotation.Nullable android.os.PersistableBundle persistentState) { throw new RuntimeException("Stub!"); }

protected void onPostResume() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onPrepareDialog(int id, android.app.Dialog dialog) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onPrepareDialog(int id, android.app.Dialog dialog, android.os.Bundle args) { throw new RuntimeException("Stub!"); }

public void onPrepareNavigateUpTaskStack(android.app.TaskStackBuilder builder) { throw new RuntimeException("Stub!"); }

public boolean onPrepareOptionsMenu(android.view.Menu menu) { throw new RuntimeException("Stub!"); }

public boolean onPreparePanel(int featureId, @android.annotation.Nullable android.view.View view, @android.annotation.NonNull android.view.Menu menu) { throw new RuntimeException("Stub!"); }

public void onProvideAssistContent(android.app.assist.AssistContent outContent) { throw new RuntimeException("Stub!"); }

public void onProvideAssistData(android.os.Bundle data) { throw new RuntimeException("Stub!"); }

public void onProvideKeyboardShortcuts(java.util.List<android.view.KeyboardShortcutGroup> data, android.view.Menu menu, int deviceId) { throw new RuntimeException("Stub!"); }

public android.net.Uri onProvideReferrer() { throw new RuntimeException("Stub!"); }

public void onRequestPermissionsResult(int requestCode, @android.annotation.NonNull java.lang.String[] permissions, @android.annotation.NonNull int[] grantResults) { throw new RuntimeException("Stub!"); }

public void onRequestPermissionsResult(int requestCode, @android.annotation.NonNull java.lang.String[] permissions, @android.annotation.NonNull int[] grantResults, int deviceId) { throw new RuntimeException("Stub!"); }

protected void onRestart() { throw new RuntimeException("Stub!"); }

protected void onRestoreInstanceState(@android.annotation.NonNull android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

public void onRestoreInstanceState(@android.annotation.Nullable android.os.Bundle savedInstanceState, @android.annotation.Nullable android.os.PersistableBundle persistentState) { throw new RuntimeException("Stub!"); }

protected void onResume() { throw new RuntimeException("Stub!"); }

public java.lang.Object onRetainNonConfigurationInstance() { throw new RuntimeException("Stub!"); }

protected void onSaveInstanceState(@android.annotation.NonNull android.os.Bundle outState) { throw new RuntimeException("Stub!"); }

public void onSaveInstanceState(@android.annotation.NonNull android.os.Bundle outState, @android.annotation.NonNull android.os.PersistableBundle outPersistentState) { throw new RuntimeException("Stub!"); }

public boolean onSearchRequested() { throw new RuntimeException("Stub!"); }

public boolean onSearchRequested(@android.annotation.Nullable android.view.SearchEvent searchEvent) { throw new RuntimeException("Stub!"); }

protected void onStart() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onStateNotSaved() { throw new RuntimeException("Stub!"); }

protected void onStop() { throw new RuntimeException("Stub!"); }

protected void onTitleChanged(java.lang.CharSequence title, int color) { throw new RuntimeException("Stub!"); }

public void onTopResumedActivityChanged(boolean isTopResumedActivity) { throw new RuntimeException("Stub!"); }

public boolean onTouchEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public boolean onTrackballEvent(android.view.MotionEvent event) { throw new RuntimeException("Stub!"); }

public void onTrimMemory(int level) { throw new RuntimeException("Stub!"); }

public void onUserInteraction() { throw new RuntimeException("Stub!"); }

protected void onUserLeaveHint() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onVisibleBehindCanceled() { throw new RuntimeException("Stub!"); }

public void onWindowAttributesChanged(android.view.WindowManager.LayoutParams params) { throw new RuntimeException("Stub!"); }

public void onWindowFocusChanged(boolean hasFocus) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int type) { throw new RuntimeException("Stub!"); }

public void openContextMenu(android.view.View view) { throw new RuntimeException("Stub!"); }

public void openOptionsMenu() { throw new RuntimeException("Stub!"); }

public void overrideActivityTransition(int overrideType, int enterAnim, int exitAnim) { throw new RuntimeException("Stub!"); }

public void overrideActivityTransition(int overrideType, int enterAnim, int exitAnim, int backgroundColor) { throw new RuntimeException("Stub!"); }

@Deprecated
public void overridePendingTransition(int enterAnim, int exitAnim) { throw new RuntimeException("Stub!"); }

@Deprecated
public void overridePendingTransition(int enterAnim, int exitAnim, int backgroundColor) { throw new RuntimeException("Stub!"); }

public void postponeEnterTransition() { throw new RuntimeException("Stub!"); }

public void recreate() { throw new RuntimeException("Stub!"); }

public void registerActivityLifecycleCallbacks(@android.annotation.NonNull android.app.Application.ActivityLifecycleCallbacks callback) { throw new RuntimeException("Stub!"); }

public void registerComponentCallbacks(android.content.ComponentCallbacks callback) { throw new RuntimeException("Stub!"); }

public void registerForContextMenu(android.view.View view) { throw new RuntimeException("Stub!"); }

public void registerScreenCaptureCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.app.Activity.ScreenCaptureCallback callback) { throw new RuntimeException("Stub!"); }

public boolean releaseInstance() { throw new RuntimeException("Stub!"); }

@Deprecated
public final void removeDialog(int id) { throw new RuntimeException("Stub!"); }

public void reportFullyDrawn() { throw new RuntimeException("Stub!"); }

public android.view.DragAndDropPermissions requestDragAndDropPermissions(android.view.DragEvent event) { throw new RuntimeException("Stub!"); }

public void requestFullscreenMode(int request, @android.annotation.Nullable android.os.OutcomeReceiver<java.lang.Void,java.lang.Throwable> approvalCallback) { throw new RuntimeException("Stub!"); }

public final void requestOpenInBrowserEducation() { throw new RuntimeException("Stub!"); }

public final void requestPermissions(@android.annotation.NonNull java.lang.String[] permissions, int requestCode) { throw new RuntimeException("Stub!"); }

public final void requestPermissions(@android.annotation.NonNull java.lang.String[] permissions, int requestCode, int deviceId) { throw new RuntimeException("Stub!"); }

public final void requestShowKeyboardShortcuts() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean requestVisibleBehind(boolean visible) { throw new RuntimeException("Stub!"); }

public final boolean requestWindowFeature(int featureId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final <T extends android.view.View> T requireViewById(int id) { throw new RuntimeException("Stub!"); }

public final void runOnUiThread(java.lang.Runnable action) { throw new RuntimeException("Stub!"); }

public void setActionBar(@android.annotation.Nullable android.widget.Toolbar toolbar) { throw new RuntimeException("Stub!"); }

public void setAllowCrossUidActivitySwitchFromBelow(boolean allowed) { throw new RuntimeException("Stub!"); }

public void setContentTransitionManager(android.transition.TransitionManager tm) { throw new RuntimeException("Stub!"); }

public void setContentView(android.view.View view) { throw new RuntimeException("Stub!"); }

public void setContentView(android.view.View view, android.view.ViewGroup.LayoutParams params) { throw new RuntimeException("Stub!"); }

public void setContentView(int layoutResID) { throw new RuntimeException("Stub!"); }

public final void setDefaultKeyMode(int mode) { throw new RuntimeException("Stub!"); }

public void setEnterSharedElementCallback(android.app.SharedElementCallback callback) { throw new RuntimeException("Stub!"); }

public void setExitSharedElementCallback(android.app.SharedElementCallback callback) { throw new RuntimeException("Stub!"); }

public final void setFeatureDrawable(int featureId, android.graphics.drawable.Drawable drawable) { throw new RuntimeException("Stub!"); }

public final void setFeatureDrawableAlpha(int featureId, int alpha) { throw new RuntimeException("Stub!"); }

public final void setFeatureDrawableResource(int featureId, int resId) { throw new RuntimeException("Stub!"); }

public final void setFeatureDrawableUri(int featureId, android.net.Uri uri) { throw new RuntimeException("Stub!"); }

public void setFinishOnTouchOutside(boolean finish) { throw new RuntimeException("Stub!"); }

public void setImmersive(boolean i) { throw new RuntimeException("Stub!"); }

public void setInheritShowWhenLocked(boolean inheritShowWhenLocked) { throw new RuntimeException("Stub!"); }

public void setIntent(android.content.Intent newIntent) { throw new RuntimeException("Stub!"); }

public void setIntent(@android.annotation.Nullable android.content.Intent newIntent, @android.annotation.Nullable android.app.ComponentCaller newCaller) { throw new RuntimeException("Stub!"); }

public void setLocusContext(@android.annotation.Nullable android.content.LocusId locusId, @android.annotation.Nullable android.os.Bundle bundle) { throw new RuntimeException("Stub!"); }

public final void setMediaController(android.media.session.MediaController controller) { throw new RuntimeException("Stub!"); }

public void setPictureInPictureParams(@android.annotation.NonNull android.app.PictureInPictureParams params) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setProgress(int progress) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setProgressBarIndeterminate(boolean indeterminate) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setProgressBarIndeterminateVisibility(boolean visible) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setProgressBarVisibility(boolean visible) { throw new RuntimeException("Stub!"); }

public void setRecentsScreenshotEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

public void setRequestedOrientation(int requestedOrientation) { throw new RuntimeException("Stub!"); }

public final void setResult(int resultCode) { throw new RuntimeException("Stub!"); }

public final void setResult(int resultCode, android.content.Intent data) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setSecondaryProgress(int secondaryProgress) { throw new RuntimeException("Stub!"); }

public void setShouldDockBigOverlays(boolean shouldDockBigOverlays) { throw new RuntimeException("Stub!"); }

public void setShowWhenLocked(boolean showWhenLocked) { throw new RuntimeException("Stub!"); }

public void setTaskDescription(android.app.ActivityManager.TaskDescription taskDescription) { throw new RuntimeException("Stub!"); }

public void setTheme(int resid) { throw new RuntimeException("Stub!"); }

public void setTitle(int titleId) { throw new RuntimeException("Stub!"); }

public void setTitle(java.lang.CharSequence title) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setTitleColor(int textColor) { throw new RuntimeException("Stub!"); }

public boolean setTranslucent(boolean translucent) { throw new RuntimeException("Stub!"); }

public void setTurnScreenOn(boolean turnScreenOn) { throw new RuntimeException("Stub!"); }

public void setVisible(boolean visible) { throw new RuntimeException("Stub!"); }

public final void setVolumeControlStream(int streamType) { throw new RuntimeException("Stub!"); }

public void setVrModeEnabled(boolean enabled, @android.annotation.NonNull android.content.ComponentName requestedComponent) throws android.content.pm.PackageManager.NameNotFoundException { throw new RuntimeException("Stub!"); }

public boolean shouldDockBigOverlays() { throw new RuntimeException("Stub!"); }

public boolean shouldShowRequestPermissionRationale(@android.annotation.NonNull java.lang.String permission) { throw new RuntimeException("Stub!"); }

public boolean shouldShowRequestPermissionRationale(@android.annotation.NonNull java.lang.String permission, int deviceId) { throw new RuntimeException("Stub!"); }

public boolean shouldUpRecreateTask(android.content.Intent targetIntent) { throw new RuntimeException("Stub!"); }

public boolean showAssist(android.os.Bundle args) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void showDialog(int id) { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean showDialog(int id, android.os.Bundle args) { throw new RuntimeException("Stub!"); }

public void showLockTaskEscapeMessage() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.ActionMode startActionMode(android.view.ActionMode.Callback callback) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.ActionMode startActionMode(android.view.ActionMode.Callback callback, int type) { throw new RuntimeException("Stub!"); }

public void startActivities(android.content.Intent[] intents) { throw new RuntimeException("Stub!"); }

public void startActivities(android.content.Intent[] intents, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public void startActivity(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void startActivity(android.content.Intent intent, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public void startActivityForResult(android.content.Intent intent, int requestCode) { throw new RuntimeException("Stub!"); }

public void startActivityForResult(android.content.Intent intent, int requestCode, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startActivityFromChild(@android.annotation.NonNull android.app.Activity child, android.content.Intent intent, int requestCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startActivityFromChild(@android.annotation.NonNull android.app.Activity child, android.content.Intent intent, int requestCode, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startActivityFromFragment(@android.annotation.NonNull android.app.Fragment fragment, android.content.Intent intent, int requestCode) { throw new RuntimeException("Stub!"); }

@Deprecated
public void startActivityFromFragment(@android.annotation.NonNull android.app.Fragment fragment, android.content.Intent intent, int requestCode, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public boolean startActivityIfNeeded(@android.annotation.NonNull android.content.Intent intent, int requestCode) { throw new RuntimeException("Stub!"); }

public boolean startActivityIfNeeded(@android.annotation.NonNull android.content.Intent intent, int requestCode, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public void startIntentSender(android.content.IntentSender intent, @android.annotation.Nullable android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws android.content.IntentSender.SendIntentException { throw new RuntimeException("Stub!"); }

public void startIntentSender(android.content.IntentSender intent, @android.annotation.Nullable android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, @android.annotation.Nullable android.os.Bundle options) throws android.content.IntentSender.SendIntentException { throw new RuntimeException("Stub!"); }

public void startIntentSenderForResult(android.content.IntentSender intent, int requestCode, @android.annotation.Nullable android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws android.content.IntentSender.SendIntentException { throw new RuntimeException("Stub!"); }

public void startIntentSenderForResult(android.content.IntentSender intent, int requestCode, @android.annotation.Nullable android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, @android.annotation.Nullable android.os.Bundle options) throws android.content.IntentSender.SendIntentException { throw new RuntimeException("Stub!"); }

@Deprecated
public void startIntentSenderFromChild(android.app.Activity child, android.content.IntentSender intent, int requestCode, android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws android.content.IntentSender.SendIntentException { throw new RuntimeException("Stub!"); }

@Deprecated
public void startIntentSenderFromChild(android.app.Activity child, android.content.IntentSender intent, int requestCode, android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, @android.annotation.Nullable android.os.Bundle options) throws android.content.IntentSender.SendIntentException { throw new RuntimeException("Stub!"); }

public void startLocalVoiceInteraction(android.os.Bundle privateOptions) { throw new RuntimeException("Stub!"); }

public void startLockTask() { throw new RuntimeException("Stub!"); }

@Deprecated
public void startManagingCursor(android.database.Cursor c) { throw new RuntimeException("Stub!"); }

public boolean startNextMatchingActivity(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public boolean startNextMatchingActivity(@android.annotation.NonNull android.content.Intent intent, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public void startPostponedEnterTransition() { throw new RuntimeException("Stub!"); }

public void startSearch(@android.annotation.Nullable java.lang.String initialQuery, boolean selectInitialQuery, @android.annotation.Nullable android.os.Bundle appSearchData, boolean globalSearch) { throw new RuntimeException("Stub!"); }

public void stopLocalVoiceInteraction() { throw new RuntimeException("Stub!"); }

public void stopLockTask() { throw new RuntimeException("Stub!"); }

@Deprecated
public void stopManagingCursor(android.database.Cursor c) { throw new RuntimeException("Stub!"); }

public void takeKeyEvents(boolean get) { throw new RuntimeException("Stub!"); }

public void triggerSearch(java.lang.String query, @android.annotation.Nullable android.os.Bundle appSearchData) { throw new RuntimeException("Stub!"); }

public void unregisterActivityLifecycleCallbacks(@android.annotation.NonNull android.app.Application.ActivityLifecycleCallbacks callback) { throw new RuntimeException("Stub!"); }

public void unregisterComponentCallbacks(android.content.ComponentCallbacks callback) { throw new RuntimeException("Stub!"); }

public void unregisterForContextMenu(android.view.View view) { throw new RuntimeException("Stub!"); }

public void unregisterScreenCaptureCallback(@android.annotation.NonNull android.app.Activity.ScreenCaptureCallback callback) { throw new RuntimeException("Stub!"); }

public static final int DEFAULT_KEYS_DIALER = 1; // 0x1

public static final int DEFAULT_KEYS_DISABLE = 0; // 0x0

public static final int DEFAULT_KEYS_SEARCH_GLOBAL = 4; // 0x4

public static final int DEFAULT_KEYS_SEARCH_LOCAL = 3; // 0x3

public static final int DEFAULT_KEYS_SHORTCUT = 2; // 0x2

protected static final int[] FOCUSED_STATE_SET;
static { FOCUSED_STATE_SET = null; }

public static final int FULLSCREEN_MODE_REQUEST_ENTER = 1; // 0x1

public static final int FULLSCREEN_MODE_REQUEST_EXIT = 0; // 0x0

public static final int OVERRIDE_TRANSITION_CLOSE = 1; // 0x1

public static final int OVERRIDE_TRANSITION_OPEN = 0; // 0x0

public static final int RESULT_CANCELED = 0; // 0x0

public static final int RESULT_FIRST_USER = 1; // 0x1

public static final int RESULT_OK = -1; // 0xffffffff
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface ScreenCaptureCallback {

public void onScreenCaptured();
}

}

