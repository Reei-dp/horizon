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


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class Window {

public Window(android.content.Context context) { throw new RuntimeException("Stub!"); }

public abstract void addContentView(android.view.View view, android.view.ViewGroup.LayoutParams params);

public void addFlags(int flags) { throw new RuntimeException("Stub!"); }

public final void addOnFrameMetricsAvailableListener(@android.annotation.NonNull android.view.Window.OnFrameMetricsAvailableListener listener, android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void clearFlags(int flags) { throw new RuntimeException("Stub!"); }

public abstract void closeAllPanels();

public abstract void closePanel(int featureId);

public <T extends android.view.View> T findViewById(int id) { throw new RuntimeException("Stub!"); }

public boolean getAllowEnterTransitionOverlap() { throw new RuntimeException("Stub!"); }

public boolean getAllowReturnTransitionOverlap() { throw new RuntimeException("Stub!"); }

public final android.view.WindowManager.LayoutParams getAttributes() { throw new RuntimeException("Stub!"); }

public final android.view.Window.Callback getCallback() { throw new RuntimeException("Stub!"); }

public int getColorMode() { throw new RuntimeException("Stub!"); }

public final android.view.Window getContainer() { throw new RuntimeException("Stub!"); }

public android.transition.Scene getContentScene() { throw new RuntimeException("Stub!"); }

public final android.content.Context getContext() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public abstract android.view.View getCurrentFocus();

@android.annotation.NonNull
public abstract android.view.View getDecorView();

public static int getDefaultFeatures(android.content.Context context) { throw new RuntimeException("Stub!"); }

public float getDesiredHdrHeadroom() { throw new RuntimeException("Stub!"); }

public android.transition.Transition getEnterTransition() { throw new RuntimeException("Stub!"); }

public android.transition.Transition getExitTransition() { throw new RuntimeException("Stub!"); }

protected final int getFeatures() { throw new RuntimeException("Stub!"); }

protected final int getForcedWindowFlags() { throw new RuntimeException("Stub!"); }

public boolean getFrameRateBoostOnTouchEnabled() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.WindowInsetsController getInsetsController() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public abstract android.view.LayoutInflater getLayoutInflater();

protected final int getLocalFeatures() { throw new RuntimeException("Stub!"); }

public android.media.session.MediaController getMediaController() { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract int getNavigationBarColor();

@Deprecated
public int getNavigationBarDividerColor() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.window.OnBackInvokedDispatcher getOnBackInvokedDispatcher() { throw new RuntimeException("Stub!"); }

public android.transition.Transition getReenterTransition() { throw new RuntimeException("Stub!"); }

public android.transition.Transition getReturnTransition() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.AttachedSurfaceControl getRootSurfaceControl() { throw new RuntimeException("Stub!"); }

public android.transition.Transition getSharedElementEnterTransition() { throw new RuntimeException("Stub!"); }

public android.transition.Transition getSharedElementExitTransition() { throw new RuntimeException("Stub!"); }

public android.transition.Transition getSharedElementReenterTransition() { throw new RuntimeException("Stub!"); }

public android.transition.Transition getSharedElementReturnTransition() { throw new RuntimeException("Stub!"); }

public boolean getSharedElementsUseOverlay() { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract int getStatusBarColor();

@android.annotation.NonNull
public java.util.List<android.graphics.Rect> getSystemGestureExclusionRects() { throw new RuntimeException("Stub!"); }

public long getTransitionBackgroundFadeDuration() { throw new RuntimeException("Stub!"); }

public android.transition.TransitionManager getTransitionManager() { throw new RuntimeException("Stub!"); }

public abstract int getVolumeControlStream();

public android.view.WindowManager getWindowManager() { throw new RuntimeException("Stub!"); }

public final android.content.res.TypedArray getWindowStyle() { throw new RuntimeException("Stub!"); }

public final boolean hasChildren() { throw new RuntimeException("Stub!"); }

public boolean hasFeature(int feature) { throw new RuntimeException("Stub!"); }

protected final boolean hasSoftInputMode() { throw new RuntimeException("Stub!"); }

public void injectInputEvent(android.view.InputEvent event) { throw new RuntimeException("Stub!"); }

public abstract void invalidatePanelMenu(int featureId);

public final boolean isActive() { throw new RuntimeException("Stub!"); }

public abstract boolean isFloating();

public boolean isFrameRatePowerSavingsBalanced() { throw new RuntimeException("Stub!"); }

public boolean isNavigationBarContrastEnforced() { throw new RuntimeException("Stub!"); }

public abstract boolean isShortcutKey(int keyCode, android.view.KeyEvent event);

@Deprecated
public boolean isStatusBarContrastEnforced() { throw new RuntimeException("Stub!"); }

public boolean isWideColorGamut() { throw new RuntimeException("Stub!"); }

public final void makeActive() { throw new RuntimeException("Stub!"); }

protected abstract void onActive();

public abstract void onConfigurationChanged(android.content.res.Configuration newConfig);

public abstract void openPanel(int featureId, android.view.KeyEvent event);

public abstract android.view.View peekDecorView();

public abstract boolean performContextMenuIdentifierAction(int id, int flags);

public abstract boolean performPanelIdentifierAction(int featureId, int id, int flags);

public abstract boolean performPanelShortcut(int featureId, int keyCode, android.view.KeyEvent event, int flags);

public void registerScrollCaptureCallback(@android.annotation.NonNull android.view.ScrollCaptureCallback callback) { throw new RuntimeException("Stub!"); }

public final void removeOnFrameMetricsAvailableListener(android.view.Window.OnFrameMetricsAvailableListener listener) { throw new RuntimeException("Stub!"); }

public boolean requestFeature(int featureId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final <T extends android.view.View> T requireViewById(int id) { throw new RuntimeException("Stub!"); }

public abstract void restoreHierarchyState(android.os.Bundle savedInstanceState);

public abstract android.os.Bundle saveHierarchyState();

public void setAllowEnterTransitionOverlap(boolean allow) { throw new RuntimeException("Stub!"); }

public void setAllowReturnTransitionOverlap(boolean allow) { throw new RuntimeException("Stub!"); }

public void setAttributes(android.view.WindowManager.LayoutParams a) { throw new RuntimeException("Stub!"); }

public void setBackgroundBlurRadius(int blurRadius) { throw new RuntimeException("Stub!"); }

public abstract void setBackgroundDrawable(android.graphics.drawable.Drawable drawable);

public void setBackgroundDrawableResource(int resId) { throw new RuntimeException("Stub!"); }

public void setCallback(android.view.Window.Callback callback) { throw new RuntimeException("Stub!"); }

public abstract void setChildDrawable(int featureId, android.graphics.drawable.Drawable drawable);

public abstract void setChildInt(int featureId, int value);

public void setClipToOutline(boolean clipToOutline) { throw new RuntimeException("Stub!"); }

public void setColorMode(int colorMode) { throw new RuntimeException("Stub!"); }

public void setContainer(android.view.Window container) { throw new RuntimeException("Stub!"); }

public abstract void setContentView(android.view.View view);

public abstract void setContentView(android.view.View view, android.view.ViewGroup.LayoutParams params);

public abstract void setContentView(int layoutResID);

public abstract void setDecorCaptionShade(int decorCaptionShade);

@Deprecated
public void setDecorFitsSystemWindows(boolean decorFitsSystemWindows) { throw new RuntimeException("Stub!"); }

protected void setDefaultWindowFormat(int format) { throw new RuntimeException("Stub!"); }

public void setDesiredHdrHeadroom(float desiredHeadroom) { throw new RuntimeException("Stub!"); }

public void setDimAmount(float amount) { throw new RuntimeException("Stub!"); }

public void setElevation(float elevation) { throw new RuntimeException("Stub!"); }

public void setEnterTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

public void setExitTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

public abstract void setFeatureDrawable(int featureId, android.graphics.drawable.Drawable drawable);

public abstract void setFeatureDrawableAlpha(int featureId, int alpha);

public abstract void setFeatureDrawableResource(int featureId, int resId);

public abstract void setFeatureDrawableUri(int featureId, android.net.Uri uri);

public abstract void setFeatureInt(int featureId, int value);

public void setFlags(int flags, int mask) { throw new RuntimeException("Stub!"); }

public void setFormat(int format) { throw new RuntimeException("Stub!"); }

public void setFrameRateBoostOnTouchEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

public void setFrameRatePowerSavingsBalanced(boolean enabled) { throw new RuntimeException("Stub!"); }

public void setGravity(int gravity) { throw new RuntimeException("Stub!"); }

public final void setHideOverlayWindows(boolean hide) { throw new RuntimeException("Stub!"); }

public void setIcon(int resId) { throw new RuntimeException("Stub!"); }

public void setLayout(int width, int height) { throw new RuntimeException("Stub!"); }

public void setLocalFocus(boolean hasFocus, boolean inTouchMode) { throw new RuntimeException("Stub!"); }

public void setLogo(int resId) { throw new RuntimeException("Stub!"); }

public void setMediaController(android.media.session.MediaController controller) { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract void setNavigationBarColor(int color);

public void setNavigationBarContrastEnforced(boolean enforceContrast) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setNavigationBarDividerColor(int dividerColor) { throw new RuntimeException("Stub!"); }

public void setPreferMinimalPostProcessing(boolean isPreferred) { throw new RuntimeException("Stub!"); }

public void setReenterTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

public abstract void setResizingCaptionDrawable(android.graphics.drawable.Drawable drawable);

public final void setRestrictedCaptionAreaListener(android.view.Window.OnRestrictedCaptionAreaChangedListener listener) { throw new RuntimeException("Stub!"); }

public void setReturnTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

public void setSharedElementEnterTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

public void setSharedElementExitTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

public void setSharedElementReenterTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

public void setSharedElementReturnTransition(android.transition.Transition transition) { throw new RuntimeException("Stub!"); }

public void setSharedElementsUseOverlay(boolean sharedElementsUseOverlay) { throw new RuntimeException("Stub!"); }

public void setSoftInputMode(int mode) { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract void setStatusBarColor(int color);

@Deprecated
public void setStatusBarContrastEnforced(boolean ensureContrast) { throw new RuntimeException("Stub!"); }

public void setSustainedPerformanceMode(boolean enable) { throw new RuntimeException("Stub!"); }

public void setSystemGestureExclusionRects(@android.annotation.NonNull java.util.List<android.graphics.Rect> rects) { throw new RuntimeException("Stub!"); }

public abstract void setTitle(java.lang.CharSequence title);

@Deprecated
public abstract void setTitleColor(int textColor);

public void setTransitionBackgroundFadeDuration(long fadeDurationMillis) { throw new RuntimeException("Stub!"); }

public void setTransitionManager(android.transition.TransitionManager tm) { throw new RuntimeException("Stub!"); }

public void setType(int type) { throw new RuntimeException("Stub!"); }

public void setUiOptions(int uiOptions) { throw new RuntimeException("Stub!"); }

public void setUiOptions(int uiOptions, int mask) { throw new RuntimeException("Stub!"); }

public abstract void setVolumeControlStream(int streamType);

public void setWindowAnimations(int resId) { throw new RuntimeException("Stub!"); }

public void setWindowManager(android.view.WindowManager wm, android.os.IBinder appToken, java.lang.String appName) { throw new RuntimeException("Stub!"); }

public void setWindowManager(android.view.WindowManager wm, android.os.IBinder appToken, java.lang.String appName, boolean hardwareAccelerated) { throw new RuntimeException("Stub!"); }

public abstract boolean superDispatchGenericMotionEvent(android.view.MotionEvent event);

public abstract boolean superDispatchKeyEvent(android.view.KeyEvent event);

public abstract boolean superDispatchKeyShortcutEvent(android.view.KeyEvent event);

public abstract boolean superDispatchTouchEvent(android.view.MotionEvent event);

public abstract boolean superDispatchTrackballEvent(android.view.MotionEvent event);

public abstract void takeInputQueue(android.view.InputQueue.Callback callback);

public abstract void takeKeyEvents(boolean get);

public abstract void takeSurface(android.view.SurfaceHolder.Callback2 callback);

public abstract void togglePanel(int featureId, android.view.KeyEvent event);

public void unregisterScrollCaptureCallback(@android.annotation.NonNull android.view.ScrollCaptureCallback callback) { throw new RuntimeException("Stub!"); }

public static final int DECOR_CAPTION_SHADE_AUTO = 0; // 0x0

public static final int DECOR_CAPTION_SHADE_DARK = 2; // 0x2

public static final int DECOR_CAPTION_SHADE_LIGHT = 1; // 0x1

@Deprecated protected static final int DEFAULT_FEATURES = 65; // 0x41

public static final int FEATURE_ACTION_BAR = 8; // 0x8

public static final int FEATURE_ACTION_BAR_OVERLAY = 9; // 0x9

public static final int FEATURE_ACTION_MODE_OVERLAY = 10; // 0xa

public static final int FEATURE_ACTIVITY_TRANSITIONS = 13; // 0xd

public static final int FEATURE_CONTENT_TRANSITIONS = 12; // 0xc

public static final int FEATURE_CONTEXT_MENU = 6; // 0x6

public static final int FEATURE_CUSTOM_TITLE = 7; // 0x7

@Deprecated public static final int FEATURE_INDETERMINATE_PROGRESS = 5; // 0x5

public static final int FEATURE_LEFT_ICON = 3; // 0x3

public static final int FEATURE_NO_TITLE = 1; // 0x1

public static final int FEATURE_OPTIONS_PANEL = 0; // 0x0

@Deprecated public static final int FEATURE_PROGRESS = 2; // 0x2

public static final int FEATURE_RIGHT_ICON = 4; // 0x4

@Deprecated public static final int FEATURE_SWIPE_TO_DISMISS = 11; // 0xb

public static final int ID_ANDROID_CONTENT = 16908290; // 0x1020002

public static final java.lang.String NAVIGATION_BAR_BACKGROUND_TRANSITION_NAME = "android:navigation:background";

@Deprecated public static final int PROGRESS_END = 10000; // 0x2710

@Deprecated public static final int PROGRESS_INDETERMINATE_OFF = -4; // 0xfffffffc

@Deprecated public static final int PROGRESS_INDETERMINATE_ON = -3; // 0xfffffffd

@Deprecated public static final int PROGRESS_SECONDARY_END = 30000; // 0x7530

@Deprecated public static final int PROGRESS_SECONDARY_START = 20000; // 0x4e20

@Deprecated public static final int PROGRESS_START = 0; // 0x0

@Deprecated public static final int PROGRESS_VISIBILITY_OFF = -2; // 0xfffffffe

@Deprecated public static final int PROGRESS_VISIBILITY_ON = -1; // 0xffffffff

public static final java.lang.String STATUS_BAR_BACKGROUND_TRANSITION_NAME = "android:status:background";
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface Callback {

public boolean dispatchGenericMotionEvent(android.view.MotionEvent event);

public boolean dispatchKeyEvent(android.view.KeyEvent event);

public boolean dispatchKeyShortcutEvent(android.view.KeyEvent event);

public boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent event);

public boolean dispatchTouchEvent(android.view.MotionEvent event);

public boolean dispatchTrackballEvent(android.view.MotionEvent event);

public void onActionModeFinished(android.view.ActionMode mode);

public void onActionModeStarted(android.view.ActionMode mode);

public void onAttachedToWindow();

public void onContentChanged();

public boolean onCreatePanelMenu(int featureId, @android.annotation.NonNull android.view.Menu menu);

@android.annotation.Nullable
public android.view.View onCreatePanelView(int featureId);

public void onDetachedFromWindow();

public boolean onMenuItemSelected(int featureId, @android.annotation.NonNull android.view.MenuItem item);

public boolean onMenuOpened(int featureId, @android.annotation.NonNull android.view.Menu menu);

public void onPanelClosed(int featureId, @android.annotation.NonNull android.view.Menu menu);

public default void onPointerCaptureChanged(boolean hasCapture) { throw new RuntimeException("Stub!"); }

public boolean onPreparePanel(int featureId, @android.annotation.Nullable android.view.View view, @android.annotation.NonNull android.view.Menu menu);

public default void onProvideKeyboardShortcuts(java.util.List<android.view.KeyboardShortcutGroup> data, @android.annotation.Nullable android.view.Menu menu, int deviceId) { throw new RuntimeException("Stub!"); }

public boolean onSearchRequested();

public boolean onSearchRequested(android.view.SearchEvent searchEvent);

public void onWindowAttributesChanged(android.view.WindowManager.LayoutParams attrs);

public void onWindowFocusChanged(boolean hasFocus);

@android.annotation.Nullable
public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback);

@android.annotation.Nullable
public android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback callback, int type);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnFrameMetricsAvailableListener {

public void onFrameMetricsAvailable(android.view.Window window, android.view.FrameMetrics frameMetrics, int dropCountSinceLastInvocation);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnRestrictedCaptionAreaChangedListener {

public void onRestrictedCaptionAreaChanged(android.graphics.Rect rect);
}

}

