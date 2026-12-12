/*
 * Copyright (C) 2014 The Android Open Source Project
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


package android.content.pm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class LauncherApps {

LauncherApps() { throw new RuntimeException("Stub!"); }

public java.util.List<android.content.pm.LauncherActivityInfo> getActivityList(java.lang.String packageName, android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.content.pm.PackageInstaller.SessionInfo> getAllPackageInstallerSessions() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.IntentSender getAppMarketActivityIntent(@android.annotation.Nullable java.lang.String packageName, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public android.content.pm.ApplicationInfo getApplicationInfo(@android.annotation.NonNull java.lang.String packageName, int flags, @android.annotation.NonNull android.os.UserHandle user) throws android.content.pm.PackageManager.NameNotFoundException { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.content.pm.LauncherUserInfo getLauncherUserInfo(@android.annotation.NonNull android.os.UserHandle userHandle) { throw new RuntimeException("Stub!"); }

public android.content.pm.LauncherApps.PinItemRequest getPinItemRequest(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getPreInstalledSystemPackages(@android.annotation.NonNull android.os.UserHandle userHandle) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.IntentSender getPrivateSpaceSettingsIntent() { throw new RuntimeException("Stub!"); }

public java.util.List<android.os.UserHandle> getProfiles() { throw new RuntimeException("Stub!"); }

public android.graphics.drawable.Drawable getShortcutBadgedIconDrawable(android.content.pm.ShortcutInfo shortcut, int density) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.IntentSender getShortcutConfigActivityIntent(@android.annotation.NonNull android.content.pm.LauncherActivityInfo info) { throw new RuntimeException("Stub!"); }

public java.util.List<android.content.pm.LauncherActivityInfo> getShortcutConfigActivityList(@android.annotation.Nullable java.lang.String packageName, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public android.graphics.drawable.Drawable getShortcutIconDrawable(@android.annotation.NonNull android.content.pm.ShortcutInfo shortcut, int density) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.PendingIntent getShortcutIntent(@android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull java.lang.String shortcutId, @android.annotation.Nullable android.os.Bundle opts, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.util.List<android.content.pm.ShortcutInfo> getShortcuts(@android.annotation.NonNull android.content.pm.LauncherApps.ShortcutQuery query, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.Bundle getSuspendedPackageLauncherExtras(java.lang.String packageName, android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public boolean hasShortcutHostPermission() { throw new RuntimeException("Stub!"); }

public boolean isActivityEnabled(android.content.ComponentName component, android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public boolean isPackageEnabled(java.lang.String packageName, android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void pinShortcuts(@android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull java.util.List<java.lang.String> shortcutIds, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void registerCallback(android.content.pm.LauncherApps.Callback callback) { throw new RuntimeException("Stub!"); }

public void registerCallback(android.content.pm.LauncherApps.Callback callback, android.os.Handler handler) { throw new RuntimeException("Stub!"); }

public void registerPackageInstallerSessionCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.content.pm.PackageInstaller.SessionCallback callback) { throw new RuntimeException("Stub!"); }

public android.content.pm.LauncherActivityInfo resolveActivity(android.content.Intent intent, android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void setArchiveCompatibility(@android.annotation.NonNull android.content.pm.LauncherApps.ArchiveCompatibilityParams params) { throw new RuntimeException("Stub!"); }

public boolean shouldHideFromSuggestions(@android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void startAppDetailsActivity(android.content.ComponentName component, android.os.UserHandle user, android.graphics.Rect sourceBounds, android.os.Bundle opts) { throw new RuntimeException("Stub!"); }

public void startMainActivity(android.content.ComponentName component, android.os.UserHandle user, android.graphics.Rect sourceBounds, android.os.Bundle opts) { throw new RuntimeException("Stub!"); }

public void startPackageInstallerSessionDetailsActivity(@android.annotation.NonNull android.content.pm.PackageInstaller.SessionInfo sessionInfo, @android.annotation.Nullable android.graphics.Rect sourceBounds, @android.annotation.Nullable android.os.Bundle opts) { throw new RuntimeException("Stub!"); }

public void startShortcut(@android.annotation.NonNull android.content.pm.ShortcutInfo shortcut, @android.annotation.Nullable android.graphics.Rect sourceBounds, @android.annotation.Nullable android.os.Bundle startActivityOptions) { throw new RuntimeException("Stub!"); }

public void startShortcut(@android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull java.lang.String shortcutId, @android.annotation.Nullable android.graphics.Rect sourceBounds, @android.annotation.Nullable android.os.Bundle startActivityOptions, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void unregisterCallback(android.content.pm.LauncherApps.Callback callback) { throw new RuntimeException("Stub!"); }

public void unregisterPackageInstallerSessionCallback(@android.annotation.NonNull android.content.pm.PackageInstaller.SessionCallback callback) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_CONFIRM_PIN_APPWIDGET = "android.content.pm.action.CONFIRM_PIN_APPWIDGET";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_CONFIRM_PIN_SHORTCUT = "android.content.pm.action.CONFIRM_PIN_SHORTCUT";

public static final java.lang.String EXTRA_PIN_ITEM_REQUEST = "android.content.pm.extra.PIN_ITEM_REQUEST";
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class ArchiveCompatibilityParams {

public ArchiveCompatibilityParams() { throw new RuntimeException("Stub!"); }

public void setEnableIconOverlay(boolean enableIconOverlay) { throw new RuntimeException("Stub!"); }

public void setEnableUnarchivalConfirmation(boolean enableUnarchivalConfirmation) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class Callback {

public Callback() { throw new RuntimeException("Stub!"); }

public abstract void onPackageAdded(java.lang.String packageName, android.os.UserHandle user);

public abstract void onPackageChanged(java.lang.String packageName, android.os.UserHandle user);

public void onPackageLoadingProgressChanged(@android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull android.os.UserHandle user, float progress) { throw new RuntimeException("Stub!"); }

public abstract void onPackageRemoved(java.lang.String packageName, android.os.UserHandle user);

public abstract void onPackagesAvailable(java.lang.String[] packageNames, android.os.UserHandle user, boolean replacing);

public void onPackagesSuspended(java.lang.String[] packageNames, android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPackagesSuspended(java.lang.String[] packageNames, android.os.UserHandle user, @android.annotation.Nullable android.os.Bundle launcherExtras) { throw new RuntimeException("Stub!"); }

public abstract void onPackagesUnavailable(java.lang.String[] packageNames, android.os.UserHandle user, boolean replacing);

public void onPackagesUnsuspended(java.lang.String[] packageNames, android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void onShortcutsChanged(@android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull java.util.List<android.content.pm.ShortcutInfo> shortcuts, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void onUserConfigChanged(@android.annotation.NonNull android.content.pm.LauncherUserInfo launcherUserInfo) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class PinItemRequest implements android.os.Parcelable {

PinItemRequest() { throw new RuntimeException("Stub!"); }

public boolean accept() { throw new RuntimeException("Stub!"); }

public boolean accept(@android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.appwidget.AppWidgetProviderInfo getAppWidgetProviderInfo(android.content.Context context) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.Bundle getExtras() { throw new RuntimeException("Stub!"); }

public int getRequestType() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.pm.ShortcutInfo getShortcutInfo() { throw new RuntimeException("Stub!"); }

public boolean isValid() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.pm.LauncherApps.PinItemRequest> CREATOR;
static { CREATOR = null; }

public static final int REQUEST_TYPE_APPWIDGET = 2; // 0x2

public static final int REQUEST_TYPE_SHORTCUT = 1; // 0x1
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class ShortcutQuery {

public ShortcutQuery() { throw new RuntimeException("Stub!"); }

public android.content.pm.LauncherApps.ShortcutQuery setActivity(@android.annotation.Nullable android.content.ComponentName activity) { throw new RuntimeException("Stub!"); }

public android.content.pm.LauncherApps.ShortcutQuery setChangedSince(long changedSince) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.LauncherApps.ShortcutQuery setLocusIds(@android.annotation.Nullable java.util.List<android.content.LocusId> locusIds) { throw new RuntimeException("Stub!"); }

public android.content.pm.LauncherApps.ShortcutQuery setPackage(@android.annotation.Nullable java.lang.String packageName) { throw new RuntimeException("Stub!"); }

public android.content.pm.LauncherApps.ShortcutQuery setQueryFlags(int queryFlags) { throw new RuntimeException("Stub!"); }

public android.content.pm.LauncherApps.ShortcutQuery setShortcutIds(@android.annotation.Nullable java.util.List<java.lang.String> shortcutIds) { throw new RuntimeException("Stub!"); }

public static final int FLAG_GET_KEY_FIELDS_ONLY = 4; // 0x4

public static final int FLAG_MATCH_CACHED = 16; // 0x10

public static final int FLAG_MATCH_DYNAMIC = 1; // 0x1

public static final int FLAG_MATCH_MANIFEST = 8; // 0x8

public static final int FLAG_MATCH_PINNED = 2; // 0x2

public static final int FLAG_MATCH_PINNED_BY_ANY_LAUNCHER = 1024; // 0x400
}

}

