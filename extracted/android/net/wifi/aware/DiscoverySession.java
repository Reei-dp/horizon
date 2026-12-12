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

import android.net.NetworkSpecifier;

/**
 * A class representing a single publish or subscribe Aware session. This object
 * will not be created directly - only its child classes are available:
 * {@link android.net.wifi.aware.PublishDiscoverySession PublishDiscoverySession} and {@link android.net.wifi.aware.SubscribeDiscoverySession SubscribeDiscoverySession}. This
 * class provides functionality common to both publish and subscribe discovery sessions:
 * <ul>
 *      <li>Sending messages: {@link #sendMessage(android.net.wifi.aware.PeerHandle,int,byte[])} method.
 *      <li>Creating a network-specifier when requesting a Aware connection using
 *      {@link android.net.wifi.aware.WifiAwareNetworkSpecifier.Builder WifiAwareNetworkSpecifier.Builder}.
 * </ul>
 * <p>
 * The {@link #close()} method must be called to destroy discovery sessions once they are
 * no longer needed.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class DiscoverySession implements java.lang.AutoCloseable {

DiscoverySession() { throw new RuntimeException("Stub!"); }

/**
 * Accept and respond to a Wi-Fi Aware Pairing setup request received from peer. This is the
 * response to the
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onPairingSetupRequestReceived(android.net.wifi.aware.PeerHandle,int) DiscoverySessionCallback.onPairingSetupRequestReceived(PeerHandle, int)}
 * When the Aware Pairing setup is finished, both sides will receive
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onPairingSetupSucceeded(android.net.wifi.aware.PeerHandle,java.lang.String) DiscoverySessionCallback.onPairingSetupSucceeded(PeerHandle, String)}
 *
 * @param requestId       Id to identify the received pairing session, obtained by
 *                        {@link android.net.wifi.aware.DiscoverySessionCallback#onPairingSetupRequestReceived(android.net.wifi.aware.PeerHandle,int)                         }
 * @param peerHandle      The peer's handle for the pairing request. Must be a result of a
 *                        {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.ServiceDiscoveryInfo)                         }
 *                        or
 *                        {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageReceived(android.net.wifi.aware.PeerHandle,byte[]) DiscoverySessionCallback.onMessageReceived(PeerHandle, byte[])}
 *                        events.
 * This value cannot be {@code null}.
 * @param peerDeviceAlias The alias of paired device set by caller, will help caller to identify
 *                        the paired device.
 * This value cannot be {@code null}.
 * @param cipherSuite     The cipher suite to be used to encrypt the link.
 * Value is either <code>0</code> or a combination of {@link android.net.wifi.aware.Characteristics#WIFI_AWARE_CIPHER_SUITE_NCS_PK_PASN_128}, and {@link android.net.wifi.aware.Characteristics#WIFI_AWARE_CIPHER_SUITE_NCS_PK_PASN_256}
 * @param password        The password is used for the pairing setup. If set to empty or null,
 *                        opportunistic pairing will be used.
 */

public void acceptPairingRequest(int requestId, @android.annotation.NonNull android.net.wifi.aware.PeerHandle peerHandle, @android.annotation.NonNull java.lang.String peerDeviceAlias, int cipherSuite, @android.annotation.Nullable java.lang.String password) { throw new RuntimeException("Stub!"); }

/**
 * Destroy the publish or subscribe session - free any resources, and stop
 * transmitting packets on-air (for an active session) or listening for
 * matches (for a passive session). The session may not be used for any
 * additional operations after its destruction.
 * <p>
 *     This operation must be done on a session which is no longer needed. Otherwise system
 *     resources will continue to be utilized until the application exits. The only
 *     exception is a session for which we received a termination callback,
 *     {@link android.net.wifi.aware.DiscoverySessionCallback#onSessionTerminated() DiscoverySessionCallback.onSessionTerminated()}.
 */

public void close() { throw new RuntimeException("Stub!"); }

/**
 * Create a {@link android.net.NetworkRequest.Builder#setNetworkSpecifier(NetworkSpecifier)} for
 * an unencrypted WiFi Aware connection (link) to the specified peer. The
 * {@link android.net.NetworkRequest.Builder#addTransportType(int)} should be set to
 * {@link android.net.NetworkCapabilities#TRANSPORT_WIFI_AWARE}.
 * <p>
 * This method should be used when setting up a connection with a peer discovered through Aware
 * discovery or communication (in such scenarios the MAC address of the peer is shielded by
 * an opaque peer ID handle). If an Aware connection is needed to a peer discovered using other
 * OOB (out-of-band) mechanism then use the alternative
 * {@link android.net.wifi.aware.WifiAwareSession#createNetworkSpecifierOpen(int,byte[]) WifiAwareSession.createNetworkSpecifierOpen(int, byte[])} method - which uses the
 * peer's MAC address.
 * <p>
 * Note: per the Wi-Fi Aware specification the roles are fixed - a Subscriber is an INITIATOR
 * and a Publisher is a RESPONDER.
 * <p>
 * To set up an encrypted link use the
 * {@link #createNetworkSpecifierPassphrase(android.net.wifi.aware.PeerHandle,java.lang.String)} API.
 * @deprecated Use the replacement {@link android.net.wifi.aware.WifiAwareNetworkSpecifier.Builder WifiAwareNetworkSpecifier.Builder}.
 *
 * @param peerHandle The peer's handle obtained through
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.PeerHandle,byte[],java.util.List) DiscoverySessionCallback.onServiceDiscovered(PeerHandle, byte[], java.util.List)}
 *                   or
 *                   {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageReceived(android.net.wifi.aware.PeerHandle,byte[]) DiscoverySessionCallback.onMessageReceived(PeerHandle, byte[])}.
 *                   On a RESPONDER this value is used to gate the acceptance of a connection
 *                   request from only that peer.
 *
 * This value cannot be {@code null}.
 * @return A {@link android.net.NetworkSpecifier NetworkSpecifier} to be used to construct
 * {@link android.net.NetworkRequest.Builder#setNetworkSpecifier(NetworkSpecifier)} to pass to
 * {@link android.net.ConnectivityManager#requestNetwork(android.net.NetworkRequest,
 * android.net.ConnectivityManager.NetworkCallback)}
 * [or other varieties of that API].
 */

@Deprecated
public android.net.NetworkSpecifier createNetworkSpecifierOpen(@android.annotation.NonNull android.net.wifi.aware.PeerHandle peerHandle) { throw new RuntimeException("Stub!"); }

/**
 * Create a {@link android.net.NetworkRequest.Builder#setNetworkSpecifier(NetworkSpecifier)} for
 * an encrypted WiFi Aware connection (link) to the specified peer. The
 * {@link android.net.NetworkRequest.Builder#addTransportType(int)} should be set to
 * {@link android.net.NetworkCapabilities#TRANSPORT_WIFI_AWARE}.
 * <p>
 * This method should be used when setting up a connection with a peer discovered through Aware
 * discovery or communication (in such scenarios the MAC address of the peer is shielded by
 * an opaque peer ID handle). If an Aware connection is needed to a peer discovered using other
 * OOB (out-of-band) mechanism then use the alternative
 * {@link android.net.wifi.aware.WifiAwareSession#createNetworkSpecifierPassphrase(int,byte[],java.lang.String) WifiAwareSession.createNetworkSpecifierPassphrase(int, byte[], String)} method -
 * which uses the peer's MAC address.
 * <p>
 * Note: per the Wi-Fi Aware specification the roles are fixed - a Subscriber is an INITIATOR
 * and a Publisher is a RESPONDER.
 * @deprecated Use the replacement {@link android.net.wifi.aware.WifiAwareNetworkSpecifier.Builder WifiAwareNetworkSpecifier.Builder}.
 *
 * @param peerHandle The peer's handle obtained through
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.PeerHandle,byte[],java.util.List) DiscoverySessionCallback.onServiceDiscovered(PeerHandle,
 * byte[], java.util.List)} or
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageReceived(android.net.wifi.aware.PeerHandle,byte[]) DiscoverySessionCallback.onMessageReceived(PeerHandle,
 * byte[])}. On a RESPONDER this value is used to gate the acceptance of a connection request
 *                   from only that peer.
 * This value cannot be {@code null}.
 * @param passphrase The passphrase to be used to encrypt the link. The PMK is generated from
 *                   the passphrase. Use the
 *                   {@link #createNetworkSpecifierOpen(android.net.wifi.aware.PeerHandle)} API to
 *                   specify an open (unencrypted) link.
 *
 * This value cannot be {@code null}.
 * @return A {@link android.net.NetworkSpecifier NetworkSpecifier} to be used to construct
 * {@link android.net.NetworkRequest.Builder#setNetworkSpecifier(NetworkSpecifier)} to pass to
 * {@link android.net.ConnectivityManager#requestNetwork(android.net.NetworkRequest,
 * android.net.ConnectivityManager.NetworkCallback)}
 * [or other varieties of that API].
 */

@Deprecated
public android.net.NetworkSpecifier createNetworkSpecifierPassphrase(@android.annotation.NonNull android.net.wifi.aware.PeerHandle peerHandle, @android.annotation.NonNull java.lang.String passphrase) { throw new RuntimeException("Stub!"); }

/** @hide */

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

/**
 * Initiate a Wi-Fi Aware bootstrapping setup request to create a pairing with the target peer.
 * The Aware bootstrapping request should be done in the context of a discovery session -
 * after a publish/subscribe
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.ServiceDiscoveryInfo) DiscoverySessionCallback.onServiceDiscovered(ServiceDiscoveryInfo)} event is received.
 * The peer will check if the method can be fulfilled by
 * {@link android.net.wifi.aware.AwarePairingConfig.Builder#setBootstrappingMethods(int) AwarePairingConfig.Builder.setBootstrappingMethods(int)}
 * When the Aware Bootstrapping setup finished, both side will receive
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onBootstrappingSucceeded(android.net.wifi.aware.PeerHandle,int) DiscoverySessionCallback.onBootstrappingSucceeded(PeerHandle, int)}
 * @param peerHandle The peer's handle for the pairing request. Must be a result of an
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.ServiceDiscoveryInfo) DiscoverySessionCallback.onServiceDiscovered(ServiceDiscoveryInfo)} or
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageReceived(android.net.wifi.aware.PeerHandle,byte[]) DiscoverySessionCallback.onMessageReceived(PeerHandle, byte[])} events.
 * This value cannot be {@code null}.
 * @param method one of the AwarePairingConfig#PAIRING_BOOTSTRAPPING_ values, should be one of
 *               the methods received from {@link android.net.wifi.aware.ServiceDiscoveryInfo#getPairingConfig() ServiceDiscoveryInfo.getPairingConfig()}
 *               {@link android.net.wifi.aware.AwarePairingConfig#getBootstrappingMethods() AwarePairingConfig.getBootstrappingMethods()}

 * Value is either <code>0</code> or a combination of {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_OPPORTUNISTIC}, {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_PIN_CODE_DISPLAY}, {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_PASSPHRASE_DISPLAY}, {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_QR_DISPLAY}, {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_NFC_TAG}, {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_PIN_CODE_KEYPAD}, {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_PASSPHRASE_KEYPAD}, {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_QR_SCAN}, and {@link android.net.wifi.aware.AwarePairingConfig#PAIRING_BOOTSTRAPPING_NFC_READER}
 */

public void initiateBootstrappingRequest(@android.annotation.NonNull android.net.wifi.aware.PeerHandle peerHandle, int method) { throw new RuntimeException("Stub!"); }

/**
 * Initiate a Wi-Fi Aware Pairing setup request to create a pairing with the target peer.
 * The Aware pairing request should be done in the context of a discovery session -
 * after a publish/subscribe
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.ServiceDiscoveryInfo) DiscoverySessionCallback.onServiceDiscovered(ServiceDiscoveryInfo)} event is received.
 * The peer will get a callback indicating a message was received using
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onPairingSetupRequestReceived(android.net.wifi.aware.PeerHandle,int) DiscoverySessionCallback.onPairingSetupRequestReceived(PeerHandle, int)}.
 * When the Aware Pairing setup is finished, both sides will receive
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onPairingSetupSucceeded(android.net.wifi.aware.PeerHandle,java.lang.String) DiscoverySessionCallback.onPairingSetupSucceeded(PeerHandle, String)}
 *
 * @param peerHandle      The peer's handle for the pairing request. Must be a result of a
 *                        {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.ServiceDiscoveryInfo)                         }
 *                        or
 *                        {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageReceived(android.net.wifi.aware.PeerHandle,byte[]) DiscoverySessionCallback.onMessageReceived(PeerHandle, byte[])}
 *                        events.
 * This value cannot be {@code null}.
 * @param peerDeviceAlias The alias of paired device set by caller, will help caller to identify
 *                        the paired device.
 * This value cannot be {@code null}.
 * @param cipherSuite     The cipher suite to be used to encrypt the link.
 * Value is either <code>0</code> or a combination of {@link android.net.wifi.aware.Characteristics#WIFI_AWARE_CIPHER_SUITE_NCS_PK_PASN_128}, and {@link android.net.wifi.aware.Characteristics#WIFI_AWARE_CIPHER_SUITE_NCS_PK_PASN_256}
 * @param password        The password used for the pairing setup. If set to empty or null,
 *                        opportunistic pairing will be used.
 */

public void initiatePairingRequest(@android.annotation.NonNull android.net.wifi.aware.PeerHandle peerHandle, @android.annotation.NonNull java.lang.String peerDeviceAlias, int cipherSuite, @android.annotation.Nullable java.lang.String password) { throw new RuntimeException("Stub!"); }

/**
 * Reject a Wi-Fi Aware Pairing setup request received from peer. This is the
 * response to the
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onPairingSetupRequestReceived(android.net.wifi.aware.PeerHandle,int) DiscoverySessionCallback.onPairingSetupRequestReceived(PeerHandle, int)}
 *
 * @param requestId       Id to identify the received pairing session, get by
 *                        {@link android.net.wifi.aware.DiscoverySessionCallback#onPairingSetupRequestReceived(android.net.wifi.aware.PeerHandle,int)                         }
 * @param peerHandle      The peer's handle for the pairing request. Must be a result of a
 *                        {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.ServiceDiscoveryInfo)                         }
 *                        or
 *                        {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageReceived(android.net.wifi.aware.PeerHandle,byte[]) DiscoverySessionCallback.onMessageReceived(PeerHandle, byte[])}
 *                        events.

 * This value cannot be {@code null}.
 */

public void rejectPairingRequest(int requestId, @android.annotation.NonNull android.net.wifi.aware.PeerHandle peerHandle) { throw new RuntimeException("Stub!"); }

/**
 * Sends a message to the specified destination. Aware messages are transmitted in the context
 * of a discovery session - executed subsequent to a publish/subscribe
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.PeerHandle,byte[],java.util.List) DiscoverySessionCallback.onServiceDiscovered(PeerHandle,
 * byte[], java.util.List)} event.
 * <p>
 *     Aware messages are not guaranteed delivery. Callbacks on
 *     {@link android.net.wifi.aware.DiscoverySessionCallback DiscoverySessionCallback} indicate message was transmitted successfully,
 *     {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageSendSucceeded(int) DiscoverySessionCallback.onMessageSendSucceeded(int)}, or transmission
 *     failed (possibly after several retries) -
 *     {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageSendFailed(int) DiscoverySessionCallback.onMessageSendFailed(int)}.
 * <p>
 * The peer will get a callback indicating a message was received using
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageReceived(android.net.wifi.aware.PeerHandle,byte[]) DiscoverySessionCallback.onMessageReceived(PeerHandle,
 * byte[])}.
 *
 * @param peerHandle The peer's handle for the message. Must be a result of an
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onServiceDiscovered(android.net.wifi.aware.PeerHandle,byte[],java.util.List) DiscoverySessionCallback.onServiceDiscovered(PeerHandle,
 * byte[], java.util.List)} or
 * {@link android.net.wifi.aware.DiscoverySessionCallback#onMessageReceived(android.net.wifi.aware.PeerHandle,byte[]) DiscoverySessionCallback.onMessageReceived(PeerHandle,
 * byte[])} events.
 * This value cannot be {@code null}.
 * @param messageId An arbitrary integer used by the caller to identify the message. The same
 *            integer ID will be returned in the callbacks indicating message send success or
 *            failure. The {@code messageId} is not used internally by the Aware service - it
 *                  can be arbitrary and non-unique.
 * @param message The message to be transmitted.

 * This value may be {@code null}.
 */

public void sendMessage(@android.annotation.NonNull android.net.wifi.aware.PeerHandle peerHandle, int messageId, @android.annotation.Nullable byte[] message) { throw new RuntimeException("Stub!"); }
}

