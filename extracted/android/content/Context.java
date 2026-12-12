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


package android.content;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class Context {

public Context() { throw new RuntimeException("Stub!"); }

public boolean bindIsolatedService(@android.annotation.NonNull android.content.Intent service, @android.annotation.NonNull android.content.Context.BindServiceFlags flags, @android.annotation.NonNull java.lang.String instanceName, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.content.ServiceConnection conn) { throw new RuntimeException("Stub!"); }

public boolean bindIsolatedService(@android.annotation.NonNull android.content.Intent service, int flags, @android.annotation.NonNull java.lang.String instanceName, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.content.ServiceConnection conn) { throw new RuntimeException("Stub!"); }

public boolean bindService(@android.annotation.NonNull android.content.Intent service, @android.annotation.NonNull android.content.Context.BindServiceFlags flags, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.content.ServiceConnection conn) { throw new RuntimeException("Stub!"); }

public boolean bindService(@android.annotation.NonNull android.content.Intent service, @android.annotation.NonNull android.content.ServiceConnection conn, @android.annotation.NonNull android.content.Context.BindServiceFlags flags) { throw new RuntimeException("Stub!"); }

public abstract boolean bindService(@android.annotation.NonNull android.content.Intent service, @android.annotation.NonNull android.content.ServiceConnection conn, int flags);

public boolean bindService(@android.annotation.NonNull android.content.Intent service, int flags, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.content.ServiceConnection conn) { throw new RuntimeException("Stub!"); }

public boolean bindServiceAsUser(@android.annotation.NonNull android.content.Intent service, @android.annotation.NonNull android.content.ServiceConnection conn, @android.annotation.NonNull android.content.Context.BindServiceFlags flags, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public boolean bindServiceAsUser(@android.annotation.NonNull android.content.Intent service, @android.annotation.NonNull android.content.ServiceConnection conn, int flags, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public abstract int checkCallingOrSelfPermission(@android.annotation.NonNull java.lang.String permission);

public abstract int checkCallingOrSelfUriPermission(android.net.Uri uri, int modeFlags);

@android.annotation.NonNull
public int[] checkCallingOrSelfUriPermissions(@android.annotation.NonNull java.util.List<android.net.Uri> uris, int modeFlags) { throw new RuntimeException("Stub!"); }

public abstract int checkCallingPermission(@android.annotation.NonNull java.lang.String permission);

public abstract int checkCallingUriPermission(android.net.Uri uri, int modeFlags);

@android.annotation.NonNull
public int[] checkCallingUriPermissions(@android.annotation.NonNull java.util.List<android.net.Uri> uris, int modeFlags) { throw new RuntimeException("Stub!"); }

public int checkContentUriPermissionFull(@android.annotation.NonNull android.net.Uri uri, int pid, int uid, int modeFlags) { throw new RuntimeException("Stub!"); }

public abstract int checkPermission(@android.annotation.NonNull java.lang.String permission, int pid, int uid);

public abstract int checkSelfPermission(@android.annotation.NonNull java.lang.String permission);

public abstract int checkUriPermission(android.net.Uri uri, int pid, int uid, int modeFlags);

public abstract int checkUriPermission(@android.annotation.Nullable android.net.Uri uri, @android.annotation.Nullable java.lang.String readPermission, @android.annotation.Nullable java.lang.String writePermission, int pid, int uid, int modeFlags);

@android.annotation.NonNull
public int[] checkUriPermissions(@android.annotation.NonNull java.util.List<android.net.Uri> uris, int pid, int uid, int modeFlags) { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract void clearWallpaper() throws java.io.IOException;

@android.annotation.NonNull
public android.content.Context createAttributionContext(@android.annotation.Nullable java.lang.String attributionTag) { throw new RuntimeException("Stub!"); }

public abstract android.content.Context createConfigurationContext(@android.annotation.NonNull android.content.res.Configuration overrideConfiguration);

@android.annotation.NonNull
public android.content.Context createContext(@android.annotation.NonNull android.content.ContextParams contextParams) { throw new RuntimeException("Stub!"); }

public abstract android.content.Context createContextForSplit(java.lang.String splitName) throws android.content.pm.PackageManager.NameNotFoundException;

@android.annotation.NonNull
public android.content.Context createDeviceContext(int deviceId) { throw new RuntimeException("Stub!"); }

public abstract android.content.Context createDeviceProtectedStorageContext();

public abstract android.content.Context createDisplayContext(@android.annotation.NonNull android.view.Display display);

public abstract android.content.Context createPackageContext(java.lang.String packageName, int flags) throws android.content.pm.PackageManager.NameNotFoundException;

@android.annotation.NonNull
public android.content.Context createWindowContext(@android.annotation.NonNull android.view.Display display, int type, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.Context createWindowContext(int type, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public abstract java.lang.String[] databaseList();

public abstract boolean deleteDatabase(java.lang.String name);

public abstract boolean deleteFile(java.lang.String name);

public abstract boolean deleteSharedPreferences(java.lang.String name);

public abstract void enforceCallingOrSelfPermission(@android.annotation.NonNull java.lang.String permission, @android.annotation.Nullable java.lang.String message);

public abstract void enforceCallingOrSelfUriPermission(android.net.Uri uri, int modeFlags, java.lang.String message);

public abstract void enforceCallingPermission(@android.annotation.NonNull java.lang.String permission, @android.annotation.Nullable java.lang.String message);

public abstract void enforceCallingUriPermission(android.net.Uri uri, int modeFlags, java.lang.String message);

public abstract void enforcePermission(@android.annotation.NonNull java.lang.String permission, int pid, int uid, @android.annotation.Nullable java.lang.String message);

public abstract void enforceUriPermission(android.net.Uri uri, int pid, int uid, int modeFlags, java.lang.String message);

public abstract void enforceUriPermission(@android.annotation.Nullable android.net.Uri uri, @android.annotation.Nullable java.lang.String readPermission, @android.annotation.Nullable java.lang.String writePermission, int pid, int uid, int modeFlags, @android.annotation.Nullable java.lang.String message);

public abstract java.lang.String[] fileList();

public abstract android.content.Context getApplicationContext();

public abstract android.content.pm.ApplicationInfo getApplicationInfo();

public abstract android.content.res.AssetManager getAssets();

@android.annotation.NonNull
public android.content.AttributionSource getAttributionSource() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getAttributionTag() { throw new RuntimeException("Stub!"); }

public abstract java.io.File getCacheDir();

public abstract java.lang.ClassLoader getClassLoader();

public abstract java.io.File getCodeCacheDir();

public final int getColor(int id) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final android.content.res.ColorStateList getColorStateList(int id) { throw new RuntimeException("Stub!"); }

public abstract android.content.ContentResolver getContentResolver();

public abstract java.io.File getDataDir();

public abstract java.io.File getDatabasePath(java.lang.String name);

public int getDeviceId() { throw new RuntimeException("Stub!"); }

public abstract java.io.File getDir(java.lang.String name, int mode);

@android.annotation.NonNull
public android.view.Display getDisplay() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.graphics.drawable.Drawable getDrawable(int id) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public abstract java.io.File getExternalCacheDir();

public abstract java.io.File[] getExternalCacheDirs();

@android.annotation.Nullable
public abstract java.io.File getExternalFilesDir(@android.annotation.Nullable java.lang.String type);

public abstract java.io.File[] getExternalFilesDirs(java.lang.String type);

@Deprecated
public abstract java.io.File[] getExternalMediaDirs();

public abstract java.io.File getFileStreamPath(java.lang.String name);

public abstract java.io.File getFilesDir();

public java.util.concurrent.Executor getMainExecutor() { throw new RuntimeException("Stub!"); }

public abstract android.os.Looper getMainLooper();

public abstract java.io.File getNoBackupFilesDir();

public abstract java.io.File getObbDir();

public abstract java.io.File[] getObbDirs();

@android.annotation.NonNull
public java.lang.String getOpPackageName() { throw new RuntimeException("Stub!"); }

public abstract java.lang.String getPackageCodePath();

public abstract android.content.pm.PackageManager getPackageManager();

public abstract java.lang.String getPackageName();

public abstract java.lang.String getPackageResourcePath();

@android.annotation.Nullable
public android.content.ContextParams getParams() { throw new RuntimeException("Stub!"); }

public abstract android.content.res.Resources getResources();

public abstract android.content.SharedPreferences getSharedPreferences(java.lang.String name, int mode);

@android.annotation.NonNull
public final java.lang.String getString(int resId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final java.lang.String getString(int resId, java.lang.Object... formatArgs) { throw new RuntimeException("Stub!"); }

public final <T> T getSystemService(@android.annotation.NonNull java.lang.Class<T> serviceClass) { throw new RuntimeException("Stub!"); }

public abstract java.lang.Object getSystemService(@android.annotation.NonNull java.lang.String name);

@android.annotation.Nullable
public abstract java.lang.String getSystemServiceName(@android.annotation.NonNull java.lang.Class<?> serviceClass);

@android.annotation.NonNull
public final java.lang.CharSequence getText(int resId) { throw new RuntimeException("Stub!"); }

@android.view.ViewDebug.ExportedProperty(deepExport=true)
public abstract android.content.res.Resources.Theme getTheme();

@Deprecated
public abstract android.graphics.drawable.Drawable getWallpaper();

@Deprecated
public abstract int getWallpaperDesiredMinimumHeight();

@Deprecated
public abstract int getWallpaperDesiredMinimumWidth();

public abstract void grantUriPermission(java.lang.String toPackage, android.net.Uri uri, int modeFlags);

public abstract boolean isDeviceProtectedStorage();

public boolean isRestricted() { throw new RuntimeException("Stub!"); }

public boolean isUiContext() { throw new RuntimeException("Stub!"); }

public abstract boolean moveDatabaseFrom(android.content.Context sourceContext, java.lang.String name);

public abstract boolean moveSharedPreferencesFrom(android.content.Context sourceContext, java.lang.String name);

@android.annotation.NonNull
public final android.content.res.TypedArray obtainStyledAttributes(@android.annotation.Nullable android.util.AttributeSet set, @android.annotation.NonNull int[] attrs) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final android.content.res.TypedArray obtainStyledAttributes(@android.annotation.Nullable android.util.AttributeSet set, @android.annotation.NonNull int[] attrs, int defStyleAttr, int defStyleRes) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final android.content.res.TypedArray obtainStyledAttributes(int resid, @android.annotation.NonNull int[] attrs) throws android.content.res.Resources.NotFoundException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final android.content.res.TypedArray obtainStyledAttributes(@android.annotation.NonNull int[] attrs) { throw new RuntimeException("Stub!"); }

public abstract java.io.FileInputStream openFileInput(java.lang.String name) throws java.io.FileNotFoundException;

public abstract java.io.FileOutputStream openFileOutput(java.lang.String name, int mode) throws java.io.FileNotFoundException;

public abstract android.database.sqlite.SQLiteDatabase openOrCreateDatabase(java.lang.String name, int mode, android.database.sqlite.SQLiteDatabase.CursorFactory factory);

public abstract android.database.sqlite.SQLiteDatabase openOrCreateDatabase(java.lang.String name, int mode, android.database.sqlite.SQLiteDatabase.CursorFactory factory, @android.annotation.Nullable android.database.DatabaseErrorHandler errorHandler);

@Deprecated
public abstract android.graphics.drawable.Drawable peekWallpaper();

public void registerComponentCallbacks(android.content.ComponentCallbacks callback) { throw new RuntimeException("Stub!"); }

public void registerDeviceIdChangeListener(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.IntConsumer listener) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public abstract android.content.Intent registerReceiver(@android.annotation.Nullable android.content.BroadcastReceiver receiver, android.content.IntentFilter filter);

@android.annotation.Nullable
public abstract android.content.Intent registerReceiver(@android.annotation.Nullable android.content.BroadcastReceiver receiver, android.content.IntentFilter filter, int flags);

@android.annotation.Nullable
public abstract android.content.Intent registerReceiver(android.content.BroadcastReceiver receiver, android.content.IntentFilter filter, @android.annotation.Nullable java.lang.String broadcastPermission, @android.annotation.Nullable android.os.Handler scheduler);

@android.annotation.Nullable
public abstract android.content.Intent registerReceiver(android.content.BroadcastReceiver receiver, android.content.IntentFilter filter, @android.annotation.Nullable java.lang.String broadcastPermission, @android.annotation.Nullable android.os.Handler scheduler, int flags);

@Deprecated
public abstract void removeStickyBroadcast(android.content.Intent intent);

@Deprecated
public abstract void removeStickyBroadcastAsUser(android.content.Intent intent, android.os.UserHandle user);

public void revokeSelfPermissionOnKill(@android.annotation.NonNull java.lang.String permName) { throw new RuntimeException("Stub!"); }

public void revokeSelfPermissionsOnKill(@android.annotation.NonNull java.util.Collection<java.lang.String> permissions) { throw new RuntimeException("Stub!"); }

public abstract void revokeUriPermission(android.net.Uri uri, int modeFlags);

public abstract void revokeUriPermission(java.lang.String toPackage, android.net.Uri uri, int modeFlags);

public abstract void sendBroadcast(android.content.Intent intent);

public abstract void sendBroadcast(android.content.Intent intent, @android.annotation.Nullable java.lang.String receiverPermission);

public void sendBroadcast(@android.annotation.NonNull android.content.Intent intent, @android.annotation.Nullable java.lang.String receiverPermission, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public abstract void sendBroadcastAsUser(android.content.Intent intent, android.os.UserHandle user);

public abstract void sendBroadcastAsUser(android.content.Intent intent, android.os.UserHandle user, @android.annotation.Nullable java.lang.String receiverPermission);

public void sendBroadcastWithMultiplePermissions(@android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull java.lang.String[] receiverPermissions) { throw new RuntimeException("Stub!"); }

public abstract void sendOrderedBroadcast(android.content.Intent intent, @android.annotation.Nullable java.lang.String receiverPermission);

public abstract void sendOrderedBroadcast(@android.annotation.NonNull android.content.Intent intent, @android.annotation.Nullable java.lang.String receiverPermission, @android.annotation.Nullable android.content.BroadcastReceiver resultReceiver, @android.annotation.Nullable android.os.Handler scheduler, int initialCode, @android.annotation.Nullable java.lang.String initialData, @android.annotation.Nullable android.os.Bundle initialExtras);

public void sendOrderedBroadcast(@android.annotation.NonNull android.content.Intent intent, @android.annotation.Nullable java.lang.String receiverPermission, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public void sendOrderedBroadcast(@android.annotation.NonNull android.content.Intent intent, @android.annotation.Nullable java.lang.String receiverPermission, @android.annotation.Nullable android.os.Bundle options, @android.annotation.Nullable android.content.BroadcastReceiver resultReceiver, @android.annotation.Nullable android.os.Handler scheduler, int initialCode, @android.annotation.Nullable java.lang.String initialData, @android.annotation.Nullable android.os.Bundle initialExtras) { throw new RuntimeException("Stub!"); }

public void sendOrderedBroadcast(@android.annotation.NonNull android.content.Intent intent, @android.annotation.Nullable java.lang.String receiverPermission, @android.annotation.Nullable java.lang.String receiverAppOp, @android.annotation.Nullable android.content.BroadcastReceiver resultReceiver, @android.annotation.Nullable android.os.Handler scheduler, int initialCode, @android.annotation.Nullable java.lang.String initialData, @android.annotation.Nullable android.os.Bundle initialExtras) { throw new RuntimeException("Stub!"); }

public abstract void sendOrderedBroadcastAsUser(android.content.Intent intent, android.os.UserHandle user, @android.annotation.Nullable java.lang.String receiverPermission, android.content.BroadcastReceiver resultReceiver, @android.annotation.Nullable android.os.Handler scheduler, int initialCode, @android.annotation.Nullable java.lang.String initialData, @android.annotation.Nullable android.os.Bundle initialExtras);

@Deprecated
public abstract void sendStickyBroadcast(android.content.Intent intent);

@Deprecated
public void sendStickyBroadcast(@android.annotation.NonNull android.content.Intent intent, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract void sendStickyBroadcastAsUser(android.content.Intent intent, android.os.UserHandle user);

@Deprecated
public abstract void sendStickyOrderedBroadcast(android.content.Intent intent, android.content.BroadcastReceiver resultReceiver, @android.annotation.Nullable android.os.Handler scheduler, int initialCode, @android.annotation.Nullable java.lang.String initialData, @android.annotation.Nullable android.os.Bundle initialExtras);

@Deprecated
public abstract void sendStickyOrderedBroadcastAsUser(android.content.Intent intent, android.os.UserHandle user, android.content.BroadcastReceiver resultReceiver, @android.annotation.Nullable android.os.Handler scheduler, int initialCode, @android.annotation.Nullable java.lang.String initialData, @android.annotation.Nullable android.os.Bundle initialExtras);

public abstract void setTheme(int resid);

@Deprecated
public abstract void setWallpaper(android.graphics.Bitmap bitmap) throws java.io.IOException;

@Deprecated
public abstract void setWallpaper(java.io.InputStream data) throws java.io.IOException;

public abstract void startActivities(android.content.Intent[] intents);

public abstract void startActivities(android.content.Intent[] intents, android.os.Bundle options);

public abstract void startActivity(android.content.Intent intent);

public abstract void startActivity(android.content.Intent intent, @android.annotation.Nullable android.os.Bundle options);

@android.annotation.Nullable
public abstract android.content.ComponentName startForegroundService(android.content.Intent service);

public abstract boolean startInstrumentation(@android.annotation.NonNull android.content.ComponentName className, @android.annotation.Nullable java.lang.String profileFile, @android.annotation.Nullable android.os.Bundle arguments);

public abstract void startIntentSender(android.content.IntentSender intent, @android.annotation.Nullable android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags) throws android.content.IntentSender.SendIntentException;

public abstract void startIntentSender(android.content.IntentSender intent, @android.annotation.Nullable android.content.Intent fillInIntent, int flagsMask, int flagsValues, int extraFlags, @android.annotation.Nullable android.os.Bundle options) throws android.content.IntentSender.SendIntentException;

@android.annotation.Nullable
public abstract android.content.ComponentName startService(android.content.Intent service);

public abstract boolean stopService(android.content.Intent service);

public abstract void unbindService(@android.annotation.NonNull android.content.ServiceConnection conn);

public void unregisterComponentCallbacks(android.content.ComponentCallbacks callback) { throw new RuntimeException("Stub!"); }

public void unregisterDeviceIdChangeListener(@android.annotation.NonNull java.util.function.IntConsumer listener) { throw new RuntimeException("Stub!"); }

public abstract void unregisterReceiver(android.content.BroadcastReceiver receiver);

public void updateServiceGroup(@android.annotation.NonNull android.content.ServiceConnection conn, int group, int importance) { throw new RuntimeException("Stub!"); }

public static final java.lang.String ACCESSIBILITY_SERVICE = "accessibility";

public static final java.lang.String ACCOUNT_SERVICE = "account";

public static final java.lang.String ACTIVITY_SERVICE = "activity";

public static final java.lang.String ADVANCED_PROTECTION_SERVICE = "advanced_protection";

public static final java.lang.String ALARM_SERVICE = "alarm";

public static final java.lang.String APPWIDGET_SERVICE = "appwidget";

public static final java.lang.String APP_FUNCTION_SERVICE = "app_function";

public static final java.lang.String APP_OPS_SERVICE = "appops";

public static final java.lang.String APP_SEARCH_SERVICE = "app_search";

public static final java.lang.String AUDIO_SERVICE = "audio";

public static final java.lang.String BATTERY_SERVICE = "batterymanager";

public static final int BIND_ABOVE_CLIENT = 8; // 0x8

public static final int BIND_ADJUST_WITH_ACTIVITY = 128; // 0x80

public static final int BIND_ALLOW_ACTIVITY_STARTS = 512; // 0x200

public static final int BIND_ALLOW_OOM_MANAGEMENT = 16; // 0x10

public static final int BIND_AUTO_CREATE = 1; // 0x1

public static final int BIND_DEBUG_UNBIND = 2; // 0x2

public static final int BIND_EXTERNAL_SERVICE = -2147483648; // 0x80000000

public static final long BIND_EXTERNAL_SERVICE_LONG = 4611686018427387904L; // 0x4000000000000000L

public static final int BIND_IMPORTANT = 64; // 0x40

public static final int BIND_INCLUDE_CAPABILITIES = 4096; // 0x1000

public static final int BIND_NOT_FOREGROUND = 4; // 0x4

public static final int BIND_NOT_PERCEPTIBLE = 256; // 0x100

public static final int BIND_PACKAGE_ISOLATED_PROCESS = 16384; // 0x4000

public static final int BIND_SHARED_ISOLATED_PROCESS = 8192; // 0x2000

public static final int BIND_WAIVE_PRIORITY = 32; // 0x20

public static final java.lang.String BIOMETRIC_SERVICE = "biometric";

public static final java.lang.String BLOB_STORE_SERVICE = "blob_store";

public static final java.lang.String BLUETOOTH_SERVICE = "bluetooth";

public static final java.lang.String BUGREPORT_SERVICE = "bugreport";

public static final java.lang.String CAMERA_SERVICE = "camera";

public static final java.lang.String CAPTIONING_SERVICE = "captioning";

public static final java.lang.String CARRIER_CONFIG_SERVICE = "carrier_config";

public static final java.lang.String CLIPBOARD_SERVICE = "clipboard";

public static final java.lang.String COMPANION_DEVICE_SERVICE = "companiondevice";

public static final java.lang.String CONNECTIVITY_DIAGNOSTICS_SERVICE = "connectivity_diagnostics";

public static final java.lang.String CONNECTIVITY_SERVICE = "connectivity";

public static final java.lang.String CONSUMER_IR_SERVICE = "consumer_ir";

public static final java.lang.String CONTACT_KEYS_SERVICE = "contact_keys";

public static final int CONTEXT_IGNORE_SECURITY = 2; // 0x2

public static final int CONTEXT_INCLUDE_CODE = 1; // 0x1

public static final int CONTEXT_RESTRICTED = 4; // 0x4

public static final java.lang.String CREDENTIAL_SERVICE = "credential";

public static final java.lang.String CROSS_PROFILE_APPS_SERVICE = "crossprofileapps";

public static final int DEVICE_ID_DEFAULT = 0; // 0x0

public static final int DEVICE_ID_INVALID = -1; // 0xffffffff

public static final java.lang.String DEVICE_LOCK_SERVICE = "device_lock";

public static final java.lang.String DEVICE_POLICY_SERVICE = "device_policy";

public static final java.lang.String DISPLAY_HASH_SERVICE = "display_hash";

public static final java.lang.String DISPLAY_SERVICE = "display";

public static final java.lang.String DOMAIN_VERIFICATION_SERVICE = "domain_verification";

public static final java.lang.String DOWNLOAD_SERVICE = "download";

public static final java.lang.String DROPBOX_SERVICE = "dropbox";

public static final java.lang.String EUICC_SERVICE = "euicc";

public static final java.lang.String FILE_INTEGRITY_SERVICE = "file_integrity";

public static final java.lang.String FINGERPRINT_SERVICE = "fingerprint";

public static final java.lang.String GAME_SERVICE = "game";

public static final java.lang.String GRAMMATICAL_INFLECTION_SERVICE = "grammatical_inflection";

public static final java.lang.String HARDWARE_PROPERTIES_SERVICE = "hardware_properties";

public static final java.lang.String HEALTHCONNECT_SERVICE = "healthconnect";

public static final java.lang.String INPUT_METHOD_SERVICE = "input_method";

public static final java.lang.String INPUT_SERVICE = "input";

public static final java.lang.String IPSEC_SERVICE = "ipsec";

public static final java.lang.String JOB_SCHEDULER_SERVICE = "jobscheduler";

public static final java.lang.String KEYGUARD_SERVICE = "keyguard";

public static final java.lang.String KEYSTORE_SERVICE = "keystore";

public static final java.lang.String LAUNCHER_APPS_SERVICE = "launcherapps";

public static final java.lang.String LAYOUT_INFLATER_SERVICE = "layout_inflater";

public static final java.lang.String LOCALE_SERVICE = "locale";

public static final java.lang.String LOCATION_SERVICE = "location";

public static final java.lang.String MEDIA_COMMUNICATION_SERVICE = "media_communication";

public static final java.lang.String MEDIA_METRICS_SERVICE = "media_metrics";

public static final java.lang.String MEDIA_PROJECTION_SERVICE = "media_projection";

public static final java.lang.String MEDIA_QUALITY_SERVICE = "media_quality";

public static final java.lang.String MEDIA_ROUTER_SERVICE = "media_router";

public static final java.lang.String MEDIA_SESSION_SERVICE = "media_session";

public static final java.lang.String MIDI_SERVICE = "midi";

public static final int MODE_APPEND = 32768; // 0x8000

public static final int MODE_ENABLE_WRITE_AHEAD_LOGGING = 8; // 0x8

@Deprecated public static final int MODE_MULTI_PROCESS = 4; // 0x4

public static final int MODE_NO_LOCALIZED_COLLATORS = 16; // 0x10

public static final int MODE_PRIVATE = 0; // 0x0

@Deprecated public static final int MODE_WORLD_READABLE = 1; // 0x1

@Deprecated public static final int MODE_WORLD_WRITEABLE = 2; // 0x2

public static final java.lang.String NETWORK_STATS_SERVICE = "netstats";

public static final java.lang.String NFC_SERVICE = "nfc";

public static final java.lang.String NOTIFICATION_SERVICE = "notification";

public static final java.lang.String NSD_SERVICE = "servicediscovery";

public static final java.lang.String OVERLAY_SERVICE = "overlay";

public static final java.lang.String PEOPLE_SERVICE = "people";

public static final java.lang.String PERFORMANCE_HINT_SERVICE = "performance_hint";

public static final java.lang.String PERSISTENT_DATA_BLOCK_SERVICE = "persistent_data_block";

public static final java.lang.String POWER_SERVICE = "power";

public static final java.lang.String PRINT_SERVICE = "print";

public static final java.lang.String PROFILING_SERVICE = "profiling";

public static final int RECEIVER_EXPORTED = 2; // 0x2

public static final int RECEIVER_NOT_EXPORTED = 4; // 0x4

public static final int RECEIVER_VISIBLE_TO_INSTANT_APPS = 1; // 0x1

public static final java.lang.String RESTRICTIONS_SERVICE = "restrictions";

public static final java.lang.String ROLE_SERVICE = "role";

public static final java.lang.String SATELLITE_SERVICE = "satellite";

public static final java.lang.String SEARCH_SERVICE = "search";

public static final java.lang.String SECURITY_STATE_SERVICE = "security_state";

public static final java.lang.String SENSOR_SERVICE = "sensor";

public static final java.lang.String SHORTCUT_SERVICE = "shortcut";

public static final java.lang.String STATUS_BAR_SERVICE = "statusbar";

public static final java.lang.String STORAGE_SERVICE = "storage";

public static final java.lang.String STORAGE_STATS_SERVICE = "storagestats";

public static final java.lang.String SYSTEM_HEALTH_SERVICE = "systemhealth";

public static final java.lang.String TELECOM_SERVICE = "telecom";

public static final java.lang.String TELEPHONY_IMS_SERVICE = "telephony_ims";

public static final java.lang.String TELEPHONY_SERVICE = "phone";

public static final java.lang.String TELEPHONY_SUBSCRIPTION_SERVICE = "telephony_subscription_service";

public static final java.lang.String TETHERING_SERVICE = "tethering";

public static final java.lang.String TEXT_CLASSIFICATION_SERVICE = "textclassification";

public static final java.lang.String TEXT_SERVICES_MANAGER_SERVICE = "textservices";

public static final java.lang.String TV_AD_SERVICE = "tv_ad";

public static final java.lang.String TV_INPUT_SERVICE = "tv_input";

public static final java.lang.String TV_INTERACTIVE_APP_SERVICE = "tv_interactive_app";

public static final java.lang.String UI_MODE_SERVICE = "uimode";

public static final java.lang.String USAGE_STATS_SERVICE = "usagestats";

public static final java.lang.String USB_SERVICE = "usb";

public static final java.lang.String USER_SERVICE = "user";

public static final java.lang.String VIBRATOR_MANAGER_SERVICE = "vibrator_manager";

@Deprecated public static final java.lang.String VIBRATOR_SERVICE = "vibrator";

public static final java.lang.String VIRTUAL_DEVICE_SERVICE = "virtualdevice";

public static final java.lang.String VPN_MANAGEMENT_SERVICE = "vpn_management";

public static final java.lang.String WALLPAPER_SERVICE = "wallpaper";

public static final java.lang.String WIFI_AWARE_SERVICE = "wifiaware";

public static final java.lang.String WIFI_P2P_SERVICE = "wifip2p";

public static final java.lang.String WIFI_RTT_RANGING_SERVICE = "wifirtt";

public static final java.lang.String WIFI_SERVICE = "wifi";

public static final java.lang.String WINDOW_SERVICE = "window";
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class BindServiceFlags {

BindServiceFlags() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.Context.BindServiceFlags of(long value) { throw new RuntimeException("Stub!"); }
}

}

