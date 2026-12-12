/*
 * Copyright (C) 2022 The Android Open Source Project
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


package android.app.sdksandbox;

import android.app.Activity;
import android.app.sdksandbox.sdkprovider.SdkSandboxController;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.view.SurfaceControlViewHost.SurfacePackage;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/**
 * Provides APIs to load {@link android.content.pm.SharedLibraryInfo#TYPE_SDK_PACKAGE SDKs} into the
 * SDK sandbox process, and then interact with them.
 *
 * <p>SDK sandbox is a java process running in a separate uid range. Each app may have its own SDK
 * sandbox process.
 *
 * <p>The app first needs to declare SDKs it depends on in its manifest using the {@code
 * <uses-sdk-library>} tag. Apps may only load SDKs they depend on into the SDK sandbox.
 *
 * @see android.content.pm.SharedLibraryInfo#TYPE_SDK_PACKAGE
 * @see <a href="https://developer.android.com/design-for-safety/ads/sdk-runtime">SDK Runtime design
 *     proposal</a>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class SdkSandboxManager {

SdkSandboxManager() { throw new RuntimeException("Stub!"); }

/**
 * Adds a callback which gets registered for SDK sandbox lifecycle events, such as SDK sandbox
 * death. If the sandbox has not yet been created when this is called, the request will be
 * stored until a sandbox is created, at which point it is activated for that sandbox. Multiple
 * callbacks can be added to detect death and will not be removed when the sandbox dies.
 *
 * @param callbackExecutor the {@link java.util.concurrent.Executor Executor} on which to invoke the callback
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param callback the {@link android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback SdkSandboxProcessDeathCallback} which will receive SDK sandbox
 *     lifecycle events.

 * This value cannot be {@code null}.
 */

public void addSdkSandboxProcessDeathCallback(@android.annotation.NonNull java.util.concurrent.Executor callbackExecutor, @android.annotation.NonNull android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback callback) { throw new RuntimeException("Stub!"); }

/**
 * Adds keys to set of keys being synced from app's default {@link android.content.SharedPreferences SharedPreferences} to the SDK
 * sandbox.
 *
 * <p>Synced data will be available for SDKs to read using the {@link android.app.sdksandbox.sdkprovider.SdkSandboxController#getClientSharedPreferences()  } API.
 *
 * <p>To stop syncing any key that has been added using this API, use {@link
 * #removeSyncedSharedPreferencesKeys(java.util.Set)}.
 *
 * <p>The sync breaks if the app restarts and user must call this API again to rebuild the pool
 * of keys for syncing.
 *
 * <p>Note: This class does not support use across multiple processes.
 *
 * @param keys set of keys that will be synced to Sandbox.

 * This value cannot be {@code null}.
 */

public void addSyncedSharedPreferencesKeys(@android.annotation.NonNull java.util.Set<java.lang.String> keys) { throw new RuntimeException("Stub!"); }

/**
 * Fetches a list of {@link android.app.sdksandbox.AppOwnedSdkSandboxInterface AppOwnedSdkSandboxInterface} registered for an app
 *
 * @return empty list if callingInfo not found in map otherwise a list of {@link android.app.sdksandbox.AppOwnedSdkSandboxInterface AppOwnedSdkSandboxInterface}

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.List<android.app.sdksandbox.AppOwnedSdkSandboxInterface> getAppOwnedSdkSandboxInterfaces() { throw new RuntimeException("Stub!"); }

/**
 * Fetches information about SDKs that are loaded in the sandbox.
 *
 * @return List of {@link android.app.sdksandbox.SandboxedSdk SandboxedSdk} containing all currently loaded SDKs.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.List<android.app.sdksandbox.SandboxedSdk> getSandboxedSdks() { throw new RuntimeException("Stub!"); }

/**
 * Returns the current state of the availability of the SDK sandbox feature.
 * @return Value is {@link android.app.sdksandbox.SdkSandboxManager#SDK_SANDBOX_STATE_DISABLED}, or {@link android.app.sdksandbox.SdkSandboxManager#SDK_SANDBOX_STATE_ENABLED_PROCESS_ISOLATION}
 */

public static int getSdkSandboxState() { throw new RuntimeException("Stub!"); }

/**
 * Returns the set keys that are being synced from app's default {@link android.content.SharedPreferences SharedPreferences} to
 * the SDK sandbox.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Set<java.lang.String> getSyncedSharedPreferencesKeys() { throw new RuntimeException("Stub!"); }

/**
 * Loads SDK in an SDK sandbox java process.
 *
 * <p>Loads SDK library with {@code sdkName} to an SDK sandbox process asynchronously. The
 * caller will be notified through the {@code receiver}.
 *
 * <p>The caller should already declare {@code SDKs} it depends on in its manifest using {@code
 * <uses-sdk-library>} tag. The caller may only load {@code SDKs} it depends on into the SDK
 * sandbox.
 *
 * <p>When the client application loads the first SDK, a new SDK sandbox process will be
 * created. If a sandbox has already been created for the client application, additional SDKs
 * will be loaded into the same sandbox.
 *
 * <p>This API may only be called while the caller is running in the foreground. Calls from the
 * background will result in returning {@link android.app.sdksandbox.LoadSdkException LoadSdkException} in the {@code receiver}.
 *
 * @param sdkName name of the SDK to be loaded.
 * This value cannot be {@code null}.
 * @param params additional parameters to be passed to the SDK in the form of a {@link android.os.Bundle Bundle}
 *     as agreed between the client and the SDK.
 * This value cannot be {@code null}.
 * @param executor the {@link java.util.concurrent.Executor Executor} on which to invoke the receiver.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param receiver This either receives a {@link android.app.sdksandbox.SandboxedSdk SandboxedSdk} on a successful run, or {@link android.app.sdksandbox.LoadSdkException LoadSdkException}.

 * This value cannot be {@code null}.
 */

public void loadSdk(@android.annotation.NonNull java.lang.String sdkName, @android.annotation.NonNull android.os.Bundle params, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.app.sdksandbox.SandboxedSdk,android.app.sdksandbox.LoadSdkException> receiver) { throw new RuntimeException("Stub!"); }

/**
 * Registers {@link android.app.sdksandbox.AppOwnedSdkSandboxInterface AppOwnedSdkSandboxInterface} for an app process.
 *
 * <p>Registering an {@link android.app.sdksandbox.AppOwnedSdkSandboxInterface AppOwnedSdkSandboxInterface} that has same name as a previously
 * registered interface will result in {@link java.lang.IllegalStateException IllegalStateException}.
 *
 * <p>{@link android.app.sdksandbox.AppOwnedSdkSandboxInterface#getName() AppOwnedSdkSandboxInterface.getName()} refers to the name of the interface.
 *
 * @param appOwnedSdkSandboxInterface the AppOwnedSdkSandboxInterface to be registered

 * This value cannot be {@code null}.
 */

public void registerAppOwnedSdkSandboxInterface(@android.annotation.NonNull android.app.sdksandbox.AppOwnedSdkSandboxInterface appOwnedSdkSandboxInterface) { throw new RuntimeException("Stub!"); }

/**
 * Removes an {@link android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback SdkSandboxProcessDeathCallback} that was previously added using {@link android.app.sdksandbox.SdkSandboxManager#addSdkSandboxProcessDeathCallback(java.util.concurrent.Executor,android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback)  }
 *
 * @param callback the {@link android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback SdkSandboxProcessDeathCallback} which was previously added using
 *     {@link android.app.sdksandbox.SdkSandboxManager#addSdkSandboxProcessDeathCallback(java.util.concurrent.Executor,android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback) SdkSandboxManager.addSdkSandboxProcessDeathCallback(Executor,
 *     SdkSandboxProcessDeathCallback)}

 * This value cannot be {@code null}.
 */

public void removeSdkSandboxProcessDeathCallback(@android.annotation.NonNull android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback callback) { throw new RuntimeException("Stub!"); }

/**
 * Removes keys from set of keys that have been added using {@link
 * #addSyncedSharedPreferencesKeys(java.util.Set)}
 *
 * <p>Removed keys will be erased from the SDK sandbox if they have been synced already.
 *
 * @param keys set of key names that should no longer be synced to Sandbox.

 * This value cannot be {@code null}.
 */

public void removeSyncedSharedPreferencesKeys(@android.annotation.NonNull java.util.Set<java.lang.String> keys) { throw new RuntimeException("Stub!"); }

/**
 * Sends a request for a surface package to the SDK.
 *
 * <p>After the client application receives a signal about a successful SDK loading, and has
 * added a {@link android.view.SurfaceView} to the view hierarchy, it may asynchronously request
 * a {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage} to render a view from the SDK.
 *
 * <p>When the {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage} is ready, the {@link android.os.OutcomeReceiver#onResult OutcomeReceiver.onResult} callback of
 * the passed {@code receiver} will be invoked. This callback will contain a {@link android.os.Bundle Bundle}
 * object, which will contain the key {@link android.app.sdksandbox.SdkSandboxManager#EXTRA_SURFACE_PACKAGE SdkSandboxManager.EXTRA_SURFACE_PACKAGE} whose
 * associated value is the requested {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage}.
 *
 * <p>The passed {@code params} must contain the following keys: {@link android.app.sdksandbox.SdkSandboxManager#EXTRA_WIDTH_IN_PIXELS  }, {@link android.app.sdksandbox.SdkSandboxManager#EXTRA_HEIGHT_IN_PIXELS SdkSandboxManager.EXTRA_HEIGHT_IN_PIXELS},
 * {@link android.app.sdksandbox.SdkSandboxManager#EXTRA_DISPLAY_ID SdkSandboxManager.EXTRA_DISPLAY_ID} and {@link android.app.sdksandbox.SdkSandboxManager#EXTRA_HOST_TOKEN SdkSandboxManager.EXTRA_HOST_TOKEN}. If
 * any of these keys are missing or invalid, an {@link java.lang.IllegalArgumentException IllegalArgumentException} will be thrown.
 *
 * <p>This API may only be called while the caller is running in the foreground. Calls from the
 * background will result in returning RequestSurfacePackageException in the {@code receiver}.
 *
 * @param sdkName name of the SDK loaded into the SDK sandbox.
 * This value cannot be {@code null}.
 * @param params the parameters which the client application passes to the SDK.
 * This value cannot be {@code null}.
 * @param callbackExecutor the {@link java.util.concurrent.Executor Executor} on which to invoke the callback
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param receiver This either returns a {@link android.os.Bundle Bundle} on success which will contain the key
 *     {@link android.app.sdksandbox.SdkSandboxManager#EXTRA_SURFACE_PACKAGE SdkSandboxManager.EXTRA_SURFACE_PACKAGE} with a {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage} value, or
 *     {@link android.app.sdksandbox.RequestSurfacePackageException RequestSurfacePackageException} on failure.
 * This value cannot be {@code null}.
 * @throws java.lang.IllegalArgumentException if {@code params} does not contain all required keys.
 * @see android.app.sdksandbox.SdkSandboxManager#EXTRA_WIDTH_IN_PIXELS
 * @see android.app.sdksandbox.SdkSandboxManager#EXTRA_HEIGHT_IN_PIXELS
 * @see android.app.sdksandbox.SdkSandboxManager#EXTRA_DISPLAY_ID
 * @see android.app.sdksandbox.SdkSandboxManager#EXTRA_HOST_TOKEN
 * @deprecated This method will no longer be supported through {@link android.app.sdksandbox.SdkSandboxManager SdkSandboxManager}. Please
 *     consider using androidx.privacysandbox library as an alternative
 */

@Deprecated
public void requestSurfacePackage(@android.annotation.NonNull java.lang.String sdkName, @android.annotation.NonNull android.os.Bundle params, @android.annotation.NonNull java.util.concurrent.Executor callbackExecutor, @android.annotation.NonNull android.os.OutcomeReceiver<android.os.Bundle,android.app.sdksandbox.RequestSurfacePackageException> receiver) { throw new RuntimeException("Stub!"); }

/**
 * Starts an {@link android.app.Activity Activity} in the SDK sandbox.
 *
 * <p>This function will start a new {@link android.app.Activity Activity} in the same task of the passed {@code
 * fromActivity} and pass it to the SDK that shared the passed {@code sdkActivityToken} that
 * identifies a request from that SDK to stat this {@link android.app.Activity Activity}.
 *
 * <p>The {@link android.app.Activity Activity} will not start in the following cases:
 *
 * <ul>
 *   <li>The App calling this API is in the background.
 *   <li>The passed {@code sdkActivityToken} does not map to a request for an {@link android.app.Activity Activity}
 *       form the SDK that shared it with the caller app.
 *   <li>The SDK that shared the passed {@code sdkActivityToken} removed its request for this
 *       {@link android.app.Activity Activity}.
 *   <li>The sandbox {@link android.app.Activity Activity} is already created.
 * </ul>
 *
 * @param fromActivity the {@link android.app.Activity Activity} will be used to start the new sandbox {@link android.app.Activity Activity} by calling {@link android.app.Activity#startActivity(android.content.Intent) Activity.startActivity(Intent)} against it.
 * This value cannot be {@code null}.
 * @param sdkActivityToken the identifier that is shared by the SDK which requests the {@link android.app.Activity Activity}.

 * This value cannot be {@code null}.
 */

public void startSdkSandboxActivity(@android.annotation.NonNull android.app.Activity fromActivity, @android.annotation.NonNull android.os.IBinder sdkActivityToken) { throw new RuntimeException("Stub!"); }

/**
 * Unloads an SDK that has been previously loaded by the caller.
 *
 * <p>It is not guaranteed that the memory allocated for this SDK will be freed immediately. All
 * subsequent calls to {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)}
 * for the given {@code sdkName} will fail.
 *
 * <p>This API may only be called while the caller is running in the foreground. Calls from the
 * background will result in a {@link java.lang.SecurityException SecurityException} being thrown.
 *
 * @param sdkName name of the SDK to be unloaded.

 * This value cannot be {@code null}.
 */

public void unloadSdk(@android.annotation.NonNull java.lang.String sdkName) { throw new RuntimeException("Stub!"); }

/**
 * Unregisters {@link android.app.sdksandbox.AppOwnedSdkSandboxInterface AppOwnedSdkSandboxInterface}s for an app process.
 *
 * @param name the name under which AppOwnedSdkSandboxInterface was registered.

 * This value cannot be {@code null}.
 */

public void unregisterAppOwnedSdkSandboxInterface(@android.annotation.NonNull java.lang.String name) { throw new RuntimeException("Stub!"); }

/**
 * The name of key to be used in the Bundle fields of {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)}, its value should define the integer ID of the logical
 * display to display the {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage}.
 *
 * @deprecated Parameter for {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)} which is getting deprecated.
 */

@Deprecated public static final java.lang.String EXTRA_DISPLAY_ID = "android.app.sdksandbox.extra.DISPLAY_ID";

/**
 * The name of key to be used in the Bundle fields of {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)}, its value should define the integer height of the {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage} in pixels.
 *
 * @deprecated Parameter for {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)} which is getting deprecated.
 */

@Deprecated public static final java.lang.String EXTRA_HEIGHT_IN_PIXELS = "android.app.sdksandbox.extra.HEIGHT_IN_PIXELS";

/**
 * The name of key to be used in the Bundle fields of {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)}, its value should present the token returned by {@link
 * android.view.SurfaceView#getHostToken()} once the {@link android.view.SurfaceView} has been
 * added to the view hierarchy. Only a non-null value is accepted to enable ANR reporting.
 *
 * @deprecated Parameter for {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)} which is getting deprecated.
 */

@Deprecated public static final java.lang.String EXTRA_HOST_TOKEN = "android.app.sdksandbox.extra.HOST_TOKEN";

/**
 * The name of key in the Bundle which is passed to the {@code onResult} function of the {@link android.os.OutcomeReceiver OutcomeReceiver} which is field of {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)}, its value presents the requested {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage}.
 *
 * @deprecated Parameter for {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)} which is getting deprecated.
 */

@Deprecated public static final java.lang.String EXTRA_SURFACE_PACKAGE = "android.app.sdksandbox.extra.SURFACE_PACKAGE";

/**
 * The name of key to be used in the Bundle fields of {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)}, its value should define the integer width of the {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage} in pixels.
 *
 * @deprecated Parameter for {@link #requestSurfacePackage(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)} which is getting deprecated.
 */

@Deprecated public static final java.lang.String EXTRA_WIDTH_IN_PIXELS = "android.app.sdksandbox.extra.WIDTH_IN_PIXELS";

/**
 * SDK is already loaded.
 *
 * <p>This indicates that client application tried to reload the same SDK by calling {@link android.app.sdksandbox.SdkSandboxManager#loadSdk(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)  } after being
 * successfully loaded.
 */

public static final int LOAD_SDK_ALREADY_LOADED = 101; // 0x65

/**
 * Internal error while loading SDK.
 *
 * <p>This indicates a generic internal error happened while applying the call from client
 * application.
 */

public static final int LOAD_SDK_INTERNAL_ERROR = 500; // 0x1f4

/**
 * SDK not found.
 *
 * <p>This indicates that client application tried to load a non-existing SDK by calling {@link android.app.sdksandbox.SdkSandboxManager#loadSdk(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver)  }.
 */

public static final int LOAD_SDK_NOT_FOUND = 100; // 0x64

/**
 * SDK error after being loaded.
 *
 * <p>This indicates that the SDK encountered an error during post-load initialization. The
 * details of this can be obtained from the Bundle returned in {@link android.app.sdksandbox.LoadSdkException LoadSdkException} through
 * the {@link android.os.OutcomeReceiver OutcomeReceiver} passed in to {@link android.app.sdksandbox.SdkSandboxManager#loadSdk SdkSandboxManager.loadSdk}.
 */

public static final int LOAD_SDK_SDK_DEFINED_ERROR = 102; // 0x66

/**
 * SDK sandbox is disabled.
 *
 * <p>This indicates that the SDK sandbox is disabled. Any subsequent attempts to load SDKs in
 * this boot will also fail.
 */

public static final int LOAD_SDK_SDK_SANDBOX_DISABLED = 103; // 0x67

/** Internal error while requesting a {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage}.
 *
 * <p>This indicates a generic internal error happened while requesting a
 * {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage}.
 */

public static final int REQUEST_SURFACE_PACKAGE_INTERNAL_ERROR = 700; // 0x2bc

/**
 * SDK is not loaded while requesting a {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage}.
 *
 * <p>This indicates that the SDK for which the {@link android.view.SurfaceControlViewHost.SurfacePackage SurfacePackage} is being requested is not
 * loaded, either because the sandbox died or because it was not loaded in the first place.
 */

public static final int REQUEST_SURFACE_PACKAGE_SDK_NOT_LOADED = 701; // 0x2bd

/**
 * SDK sandbox process is not available.
 *
 * <p>This indicates that the SDK sandbox process is not available, either because it has died,
 * disconnected or was not created in the first place.
 */

public static final int SDK_SANDBOX_PROCESS_NOT_AVAILABLE = 503; // 0x1f7

/**
 * Use with {@link android.content.Context#getSystemService(java.lang.String) Context.getSystemService(String)} to retrieve an {@link android.app.sdksandbox.SdkSandboxManager SdkSandboxManager}
 * for interacting with the SDKs belonging to this client application.
 */

public static final java.lang.String SDK_SANDBOX_SERVICE = "sdk_sandbox";

/**
 * SDK sandbox is disabled.
 *
 * <p>{@link android.app.sdksandbox.SdkSandboxManager SdkSandboxManager} APIs are hidden. Attempts at calling them will result in {@link java.lang.UnsupportedOperationException UnsupportedOperationException}.
 */

public static final int SDK_SANDBOX_STATE_DISABLED = 0; // 0x0

/**
 * SDK sandbox is enabled.
 *
 * <p>App can use {@link android.app.sdksandbox.SdkSandboxManager SdkSandboxManager} APIs to load {@code SDKs} it depends on into the
 * corresponding SDK sandbox process.
 */

public static final int SDK_SANDBOX_STATE_ENABLED_PROCESS_ISOLATION = 2; // 0x2
/**
 * A callback for tracking events SDK sandbox death.
 *
 * <p>The callback can be added using {@link android.app.sdksandbox.SdkSandboxManager#addSdkSandboxProcessDeathCallback(java.util.concurrent.Executor,android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback)  } and removed using {@link android.app.sdksandbox.SdkSandboxManager#removeSdkSandboxProcessDeathCallback(android.app.sdksandbox.SdkSandboxManager.SdkSandboxProcessDeathCallback)  }
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface SdkSandboxProcessDeathCallback {

/**
 * Notifies the client application that the SDK sandbox has died. The sandbox could die for
 * various reasons, for example, due to memory pressure on the system, or a crash in the
 * sandbox.
 *
 * The system will automatically restart the sandbox process if it died due to a crash.
 * However, the state of the sandbox will be lost - so any SDKs that were loaded previously
 * would have to be loaded again, using {@link android.app.sdksandbox.SdkSandboxManager#loadSdk(java.lang.String,android.os.Bundle,java.util.concurrent.Executor,android.os.OutcomeReceiver) SdkSandboxManager.loadSdk(String, Bundle,
 * Executor, OutcomeReceiver)} to continue using them.
 */

public void onSdkSandboxDied();
}

}

