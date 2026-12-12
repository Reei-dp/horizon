/*
 * Copyright (C) 2016 The Android Open Source Project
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


package android.net.wifi.aware;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import java.util.concurrent.Executor;

/**
 * This class provides the primary API for managing Wi-Fi Aware operations:
 * discovery and peer-to-peer data connections.
 * <p>
 * The class provides access to:
 * <ul>
 * <li>Initialize a Aware cluster (peer-to-peer synchronization). Refer to
 * {@link #attach(android.net.wifi.aware.AttachCallback,android.os.Handler)}.
 * <li>Create discovery sessions (publish or subscribe sessions). Refer to
 * {@link android.net.wifi.aware.WifiAwareSession#publish(android.net.wifi.aware.PublishConfig,android.net.wifi.aware.DiscoverySessionCallback,android.os.Handler) WifiAwareSession.publish(PublishConfig, DiscoverySessionCallback, Handler)} and
 * {@link android.net.wifi.aware.WifiAwareSession#subscribe(android.net.wifi.aware.SubscribeConfig,android.net.wifi.aware.DiscoverySessionCallback,android.os.Handler) WifiAwareSession.subscribe(SubscribeConfig, DiscoverySessionCallback, Handler)}.
 * <li>Create a Aware network specifier to be used with
 * {@link android.net.ConnectivityManager#requestNetwork(android.net.NetworkRequest,android.net.ConnectivityManager.NetworkCallback) ConnectivityManager.requestNetwork(NetworkRequest, ConnectivityManager.NetworkCallback)}
 * to set-up a Aware connection with a peer. Refer to {@link android.net.wifi.aware.WifiAwareNetworkSpecifier.Builder WifiAwareNetworkSpecifier.Builder}.
 * </ul>
 * <p>
 *     Aware may not be usable when Wi-Fi is disabled (and other conditions). To validate that
 *     the functionality is available use the {@link #isAvailable()} function. To track
 *     changes in Aware usability register for the {@link #ACTION_WIFI_AWARE_STATE_CHANGED}
 *     broadcast. Note that this broadcast is not sticky - you should register for it and then
 *     check the above API to avoid a race condition.
 * <p>
 *     An application must use {@link #attach(android.net.wifi.aware.AttachCallback,android.os.Handler)} to initialize a
 *     Aware cluster - before making any other Aware operation. Aware cluster membership is a
 *     device-wide operation - the API guarantees that the device is in a cluster or joins a
 *     Aware cluster (or starts one if none can be found). Information about attach success (or
 *     failure) are returned in callbacks of {@link android.net.wifi.aware.AttachCallback AttachCallback}. Proceed with Aware
 *     discovery or connection setup only after receiving confirmation that Aware attach
 *     succeeded - {@link android.net.wifi.aware.AttachCallback#onAttached(android.net.wifi.aware.WifiAwareSession) AttachCallback.onAttached(WifiAwareSession)}. When an
 *     application is finished using Aware it <b>must</b> use the
 *     {@link android.net.wifi.aware.WifiAwareSession#close() WifiAwareSession.close()} API to indicate to the Aware service that the device
 *     may detach from the Aware cluster. The device will actually disable Aware once the last
 *     application detaches.
 * <p>
 *     Once a Aware attach is confirmed use the
 *     {@link android.net.wifi.aware.WifiAwareSession#publish(android.net.wifi.aware.PublishConfig,android.net.wifi.aware.DiscoverySessionCallback,android.os.Handler) WifiAwareSession.publish(PublishConfig, DiscoverySessionCallback, Handler)}
 *     or
 *     {@link android.net.wifi.aware.WifiAwareSession#subscribe(android.net.wifi.aware.SubscribeConfig,android.net.wifi.aware.DiscoverySessionCallback,android.os.Handler) WifiAwareSession.subscribe(SubscribeConfig, DiscoverySessionCallback,
 *     Handler)} to create publish or subscribe Aware discovery sessions. Events are called on the
 *     provided callback object {@link android.net.wifi.aware.DiscoverySessionCallback DiscoverySessionCallback}. Specifically, the
 *     {@link android.net.wifi.aware.DiscoverySessionCallback#onPublishStarted(android.net.wifi.aware.PublishDiscoverySession) DiscoverySessionCallback.onPublishStarted(PublishDiscoverySession)}
 *     and
 *     {@link android.net.wifi.aware.DiscoverySessionCallback#onSubscribeStarted(android.net.wifi.aware.SubscribeDiscoverySession) DiscoverySessionCallback.onSubscribeStarted(
 *SubscribeDiscoverySession)}
 *     return {@link android.net.wifi.aware.PublishDiscoverySession PublishDiscoverySession} and
 *     {@link android.net.wifi.aware.SubscribeDiscoverySession SubscribeDiscoverySession}
 *     objects respectively on which additional session operations can be performed, e.g. updating
 *     the session {@link android.net.wifi.aware.PublishDiscoverySession#updatePublish(android.net.wifi.aware.PublishConfig) PublishDiscoverySession.updatePublish(PublishConfig)} and
 *     {@link android.net.wifi.aware.SubscribeDiscoverySession#updateSubscribe(android.net.wifi.aware.SubscribeConfig) SubscribeDiscoverySession.updateSubscribe(SubscribeConfig)}. Sessions can
 *     also be used to send messages using the
 *     {@link android.net.wifi.aware.DiscoverySession#sendMessage(android.net.wifi.aware.PeerHandle,int,byte[]) DiscoverySession.sendMessage(PeerHandle, int, byte[])} APIs. When an
 *     application is finished with a discovery session it <b>must</b> terminate it using the
 *     {@link android.net.wifi.aware.DiscoverySession#close() DiscoverySession.close()} API.
 * <p>
 *    Creating connections between Aware devices is managed by the standard
 *    {@link android.net.ConnectivityManager#requestNetwork(android.net.NetworkRequest,android.net.ConnectivityManager.NetworkCallback) ConnectivityManager.requestNetwork(NetworkRequest,
 *    ConnectivityManager.NetworkCallback)}.
 *    The {@link android.net.NetworkRequest NetworkRequest} object should be constructed with:
 *    <ul>
 *        <li>{@link android.net.NetworkRequest.Builder#addTransportType(int) NetworkRequest.Builder.addTransportType(int)} of
 *        {@link android.net.NetworkCapabilities#TRANSPORT_WIFI_AWARE}.
 *        <li>{@link android.net.NetworkRequest.Builder#setNetworkSpecifier(java.lang.String) NetworkRequest.Builder.setNetworkSpecifier(String)} using
 *        {@link android.net.wifi.aware.WifiAwareNetworkSpecifier.Builder WifiAwareNetworkSpecifier.Builder}.
 *    </ul>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class WifiAwareManager {

WifiAwareManager() { throw new RuntimeException("Stub!"); }

/**
 * Attach to the Wi-Fi Aware service - enabling the application to create discovery sessions or
 * create connections to peers. The device will attach to an existing cluster if it can find
 * one or create a new cluster (if it is the first to enable Aware in its vicinity). Results
 * (e.g. successful attach to a cluster) are provided to the {@code attachCallback} object.
 * An application <b>must</b> call {@link android.net.wifi.aware.WifiAwareSession#close() WifiAwareSession.close()} when done with the
 * Wi-Fi Aware object.
 * <p>
 * Note: a Aware cluster is a shared resource - if the device is already attached to a cluster
 * then this function will simply indicate success immediately using the same {@code
 * attachCallback}.
 * <p>
 * This version of the API attaches a listener to receive the MAC address of the Aware interface
 * on startup and whenever it is updated (it is randomized at regular intervals for privacy).
 *
 * If targeting {@link android.os.Build.VERSION_CODES#TIRAMISU} or later, the application must
 * have {@link android.Manifest.permission#NEARBY_WIFI_DEVICES} with
 * android:usesPermissionFlags="neverForLocation". If the application does not declare
 * android:usesPermissionFlags="neverForLocation", then it must also have
 * {@link android.Manifest.permission#ACCESS_FINE_LOCATION}.
 *
 * If targeting an earlier release than {@link android.os.Build.VERSION_CODES#TIRAMISU}, the
 * application must have {@link android.Manifest.permission#ACCESS_FINE_LOCATION}.
 *
 * Apps without {@link android.Manifest.permission#NEARBY_WIFI_DEVICES} or
 * {@link android.Manifest.permission#ACCESS_FINE_LOCATION} can use the
 * {@link #attach(android.net.wifi.aware.AttachCallback,android.os.Handler)} version.
 * Note that aside from permission requirements the {@link android.net.wifi.aware.IdentityChangedListener IdentityChangedListener} will wake up
 * the host at regular intervals causing higher power consumption, do not use it unless the
 * information is necessary (e.g. for out-of-band discovery).
 *
 * @param attachCallback A callback for attach events, extended from
 * {@link android.net.wifi.aware.AttachCallback AttachCallback}.
 * This value cannot be {@code null}.
 * @param identityChangedListener A callback for changed identity or cluster ID, extended from
 * {@link android.net.wifi.aware.IdentityChangedListener IdentityChangedListener}.
 * This value cannot be {@code null}.
 * @param handler The Handler on whose thread to execute the callbacks of the {@code
 * attachCallback} and {@code identityChangedListener} objects. If a null is provided then the
 *                application's main thread will be used.
 */

public void attach(@android.annotation.NonNull android.net.wifi.aware.AttachCallback attachCallback, @android.annotation.NonNull android.net.wifi.aware.IdentityChangedListener identityChangedListener, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

/**
 * Attach to the Wi-Fi Aware service - enabling the application to create discovery sessions or
 * create connections to peers. The device will attach to an existing cluster if it can find
 * one or create a new cluster (if it is the first to enable Aware in its vicinity). Results
 * (e.g. successful attach to a cluster) are provided to the {@code attachCallback} object.
 * An application <b>must</b> call {@link android.net.wifi.aware.WifiAwareSession#close() WifiAwareSession.close()} when done with the
 * Wi-Fi Aware object.
 * <p>
 * Note: a Aware cluster is a shared resource - if the device is already attached to a cluster
 * then this function will simply indicate success immediately using the same {@code
 * attachCallback}.
 *
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE} and {@link android.Manifest.permission#CHANGE_WIFI_STATE}
 * @param attachCallback A callback for attach events, extended from
 * {@link android.net.wifi.aware.AttachCallback AttachCallback}.
 * This value cannot be {@code null}.
 * @param handler The Handler on whose thread to execute the callbacks of the {@code
 * attachCallback} object. If a null is provided then the application's main thread will be
 *                used.
 */

public void attach(@android.annotation.NonNull android.net.wifi.aware.AttachCallback attachCallback, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

/**
 * Return the available resources of the Wi-Fi aware service: a set of parameters which specify
 * limitations on service usage, e.g the number of data-paths which could be created.
 * <p>
 * May return {@code null} if the Wi-Fi Aware service is not initialized. Use
 * {@link #attach(android.net.wifi.aware.AttachCallback,android.os.Handler)} or
 * {@link #attach(android.net.wifi.aware.AttachCallback,android.net.wifi.aware.IdentityChangedListener,android.os.Handler)} to initialize the Wi-Fi
 * Aware service.
 *
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 * @return An object specifying the currently available resource of the Wi-Fi Aware service.
 */

@android.annotation.Nullable
public android.net.wifi.aware.AwareResources getAvailableAwareResources() { throw new RuntimeException("Stub!"); }

/**
 * Returns the characteristics of the Wi-Fi Aware interface: a set of parameters which specify
 * limitations on configurations, e.g.&nbsp;the maximum service name length.
 * <p>
 * May return {@code null} if the Wi-Fi Aware service is not initialized. Use
 * {@link #attach(android.net.wifi.aware.AttachCallback,android.os.Handler)} or
 * {@link #attach(android.net.wifi.aware.AttachCallback,android.net.wifi.aware.IdentityChangedListener,android.os.Handler)} to initialize the Wi-Fi
 * Aware service.
 *
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 * @return An object specifying configuration limitations of Aware.
 */

@android.annotation.Nullable
public android.net.wifi.aware.Characteristics getCharacteristics() { throw new RuntimeException("Stub!"); }

/**
 * Get all the paired devices configured by the calling app.
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 * @param executor The executor on which callback will be invoked.
 * This value cannot be {@code null}.
 * @param resultsCallback An asynchronous callback that will return a list of paired devices'
 *                        alias

 * This value cannot be {@code null}.
 */

public void getPairedDevices(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<java.util.List<java.lang.String>> resultsCallback) { throw new RuntimeException("Stub!"); }

/**
 * Returns the current status of Aware API: whether or not Aware is available. To track
 * changes in the state of Aware API register for the
 * {@link #ACTION_WIFI_AWARE_STATE_CHANGED} broadcast.
 *
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 * @return A boolean indicating whether the app can use the Aware API at this time (true) or
 * not (false).
 */

public boolean isAvailable() { throw new RuntimeException("Stub!"); }

/**
 * Return the current status of the Aware service: whether or not the device is already attached
 * to an Aware cluster. To attach to an Aware cluster, please use
 * {@link #attach(android.net.wifi.aware.AttachCallback,android.os.Handler)} or
 * {@link #attach(android.net.wifi.aware.AttachCallback,android.net.wifi.aware.IdentityChangedListener,android.os.Handler)}.
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 * @return A boolean indicating whether the device is attached to a cluster at this time (true)
 *         or not (false).
 */

public boolean isDeviceAttached() { throw new RuntimeException("Stub!"); }

/**
 * Return the current status of the Wifi Aware instant communication mode.
 * If the device doesn't support this feature, return will always be false.
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 * @see android.net.wifi.aware.Characteristics#isInstantCommunicationModeSupported()
 * @return true if it is enabled, false otherwise.
 */

public boolean isInstantCommunicationModeEnabled() { throw new RuntimeException("Stub!"); }

/**
 * Indicate whether all Wi-Fi Aware sessions created by the calling app are opportunistic as
 * defined and configured by {@link #setOpportunisticModeEnabled(boolean)}
 *
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 * @param executor The executor on which callback will be invoked.
 * This value cannot be {@code null}.
 * Callback and listener events are dispatched through this
 * {@link java.util.concurrent.Executor Executor}, providing an easy way to control which thread is
 * used. To dispatch events through the main thread of your
 * application, you can use
 * {@link android.content.Context#getMainExecutor() Context.getMainExecutor()}.
 * Otherwise, provide an {@link java.util.concurrent.Executor Executor} that dispatches to an appropriate thread.
 * @param resultsCallback An asynchronous callback that will return boolean

 * This value cannot be {@code null}.
 */

public void isOpportunisticModeEnabled(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<java.lang.Boolean> resultsCallback) { throw new RuntimeException("Stub!"); }

/**
 * Return the device support for setting a channel requirement in a data-path request. If true
 * the channel set by
 * {@link android.net.wifi.aware.WifiAwareNetworkSpecifier.Builder#setChannelFrequencyMhz(int,boolean) WifiAwareNetworkSpecifier.Builder.setChannelFrequencyMhz(int, boolean)} will be
 * honored, otherwise it will be ignored.
 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 * @return True is the device support set channel on data-path request, false otherwise.
 */

public boolean isSetChannelOnDataPathSupported() { throw new RuntimeException("Stub!"); }

/**
 * Remove the target paired device setup by the caller by
 * {@link android.net.wifi.aware.DiscoverySession#initiatePairingRequest(android.net.wifi.aware.PeerHandle,java.lang.String,int,java.lang.String) DiscoverySession.initiatePairingRequest(PeerHandle, String, int, String)} and
 * {@link android.net.wifi.aware.DiscoverySession#acceptPairingRequest(int,android.net.wifi.aware.PeerHandle,java.lang.String,int,java.lang.String) DiscoverySession.acceptPairingRequest(int, PeerHandle, String, int, String)}
 * <br>
 * Requires {@link android.Manifest.permission#CHANGE_WIFI_STATE}
 * @param alias The alias set by the caller

 * This value cannot be {@code null}.
 */

public void removePairedDevice(@android.annotation.NonNull java.lang.String alias) { throw new RuntimeException("Stub!"); }

/**
 * Reset all paired devices setup by the caller by
 * {@link android.net.wifi.aware.DiscoverySession#initiatePairingRequest(android.net.wifi.aware.PeerHandle,java.lang.String,int,java.lang.String) DiscoverySession.initiatePairingRequest(PeerHandle, String, int, String)} and
 * {@link android.net.wifi.aware.DiscoverySession#acceptPairingRequest(int,android.net.wifi.aware.PeerHandle,java.lang.String,int,java.lang.String) DiscoverySession.acceptPairingRequest(int, PeerHandle, String, int, String)}

 * <br>
 * Requires {@link android.Manifest.permission#CHANGE_WIFI_STATE}
 */

public void resetPairedDevices() { throw new RuntimeException("Stub!"); }

/**
 *  Set all Wi-Fi Aware sessions created by the calling app to be opportunistic. Opportunistic
 *  Wi-Fi Aware sessions are considered low priority and may be torn down (the sessions or the
 *  Aware interface) if there are resource conflicts.
 *
 * <br>
 * Requires {@link android.Manifest.permission#CHANGE_WIFI_STATE}
 * @param enabled True to configure all Wi-Fi Aware sessions by the calling app as
 *                Opportunistic. False by default.
 */

public void setOpportunisticModeEnabled(boolean enabled) { throw new RuntimeException("Stub!"); }

/**
 * Intent broadcast sent whenever Wi-Fi Aware resource availability has changed. The resources
 * are attached with the {@link #EXTRA_AWARE_RESOURCES} extra. The resources can also be
 * obtained using the {@link #getAvailableAwareResources()} method. To receive this broadcast,
 * apps must hold {@link android.Manifest.permission#ACCESS_WIFI_STATE}.
 * <p>Note: The broadcast is only delivered to registered receivers - no manifest registered
 * components will be launched.

 * <br>
 * Requires {@link android.Manifest.permission#ACCESS_WIFI_STATE}
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_WIFI_AWARE_RESOURCE_CHANGED = "android.net.wifi.aware.action.WIFI_AWARE_RESOURCE_CHANGED";

/**
 * Broadcast intent action to indicate that the state of Wi-Fi Aware availability has changed
 * and all active Aware sessions are no longer usable. Use the {@link #isAvailable()} to query
 * the current status.
 * This broadcast is <b>not</b> sticky, use the {@link #isAvailable()} API after registering
 * the broadcast to check the current state of Wi-Fi Aware.
 * <p>Note: The broadcast is only delivered to registered receivers - no manifest registered
 * components will be launched.
 */

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_WIFI_AWARE_STATE_CHANGED = "android.net.wifi.aware.action.WIFI_AWARE_STATE_CHANGED";

/**
 * Sent as a part of {@link #ACTION_WIFI_AWARE_RESOURCE_CHANGED} that contains an instance of
 * {@link android.net.wifi.aware.AwareResources AwareResources} representing the current Wi-Fi Aware resources.
 */

public static final java.lang.String EXTRA_AWARE_RESOURCES = "android.net.wifi.aware.extra.AWARE_RESOURCES";

/**
 * Connection creation role is that of INITIATOR. Used to create a network specifier string
 * when requesting a Aware network.
 *
 * @see android.net.wifi.aware.WifiAwareSession#createNetworkSpecifierOpen(int, byte[])
 * @see android.net.wifi.aware.WifiAwareSession#createNetworkSpecifierPassphrase(int, byte[], String)
 */

public static final int WIFI_AWARE_DATA_PATH_ROLE_INITIATOR = 0; // 0x0

/**
 * Connection creation role is that of RESPONDER. Used to create a network specifier string
 * when requesting a Aware network.
 *
 * @see android.net.wifi.aware.WifiAwareSession#createNetworkSpecifierOpen(int, byte[])
 * @see android.net.wifi.aware.WifiAwareSession#createNetworkSpecifierPassphrase(int, byte[], String)
 */

public static final int WIFI_AWARE_DATA_PATH_ROLE_RESPONDER = 1; // 0x1

/**
 * Reason code provided in {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceLost(android.net.wifi.aware.PeerHandle,int) DiscoverySessionCallback.onServiceLost(PeerHandle, int)}
 * indicating that the service advertised by the peer is no longer visible. This may be because
 * the peer is out of range or because the peer stopped advertising this service.
 */

public static final int WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE = 1; // 0x1

/**
 * Reason code provided in {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceLost(android.net.wifi.aware.PeerHandle,int) DiscoverySessionCallback.onServiceLost(PeerHandle, int)}
 * indicating that the service was lost for unknown reason.
 */

public static final int WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN = 0; // 0x0
}

