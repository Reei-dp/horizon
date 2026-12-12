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


package android.net;

import android.net.ConnectivityManager.NetworkCallback;
import android.os.Build;
import java.util.Set;

/**
 * Representation of the capabilities of an active network.
 *
 * <p>@see <a href="https://developer.android.com/training/basics/network-ops/reading-network-state>
 * this general guide</a> on how to use NetworkCapabilities and related classes.
 *
 * <p>NetworkCapabilities represent what a network can do and what its
 * characteristics are like. The principal attribute of NetworkCapabilities
 * is in the capabilities bits, which are checked with
 * {@link #hasCapability(int)}. See the list of capabilities and each
 * capability for a description of what it means.
 *
 * <p>Some prime examples include {@code NET_CAPABILITY_MMS}, which means that the
 * network is capable of sending MMS. A network without this capability
 * is not capable of sending MMS.
 * <p>The {@code NET_CAPABILITY_INTERNET} capability means that the network is
 * configured to reach the general Internet. It may or may not actually
 * provide connectivity ; the {@code NET_CAPABILITY_VALIDATED} bit indicates that
 * the system found actual connectivity to the general Internet the last
 * time it checked. Apps interested in actual connectivity should usually
 * look at both these capabilities.
 * <p>The {@code NET_CAPABILITY_NOT_METERED} capability is set for networks that
 * do not bill the user for consumption of bytes. Applications are
 * encouraged to consult this to determine appropriate usage, and to
 * limit usage of metered network where possible, including deferring
 * big downloads until such a time that an unmetered network is connected.
 * Also see {@link android.app.job.JobScheduler} to help with scheduling such
 * downloads, in particular
 * {@link android.app.job.JobInfo.Builder#setRequiredNetwork(NetworkRequest)}.
 * <p>NetworkCapabilities contain a number of other capabilities that
 * represent what modern networks can and can't do. Look up the individual
 * capabilities in this class to learn about each of them.
 *
 * <p>NetworkCapabilities typically represent attributes that can apply to
 * any network. The attributes that apply only to specific transports like
 * cellular or Wi-Fi can be found in the specifier (for requestable attributes)
 * or in the transport info (for non-requestable ones). See
 * {@link #getNetworkSpecifier} and {@link #getTransportInfo}. An app would
 * downcast these to the specific class for the transport they need if they
 * are interested in transport-specific attributes. Also see
 * {@link android.net.wifi.WifiNetworkSpecifier} or
 * {@link android.net.wifi.WifiInfo} for some examples of each of these.
 *
 * <p>NetworkCapabilities also contains other attributes like the estimated
 * upstream and downstream bandwidth and the specific transport of that
 * network (e.g. {@link #TRANSPORT_CELLULAR}). Generally, apps should normally
 * have little reason to check for the type of transport ; for example, to
 * query whether a network costs money to the user, do not look at the
 * transport, but instead look at the absence or presence of
 * {@link #NET_CAPABILITY_NOT_METERED} which will correctly account for
 * metered Wi-Fis and free of charge cell connections.
 *
 * <p>The system communicates with apps about connected networks and uses
 * NetworkCapabilities to express these capabilities about these networks.
 * Apps should register callbacks with the {@link android.net.ConnectivityManager#requestNetwork ConnectivityManager.requestNetwork}
 * or {@link android.net.ConnectivityManager#registerNetworkCallback ConnectivityManager.registerNetworkCallback} family of methods
 * to learn about the capabilities of a network on a continuous basis
 * and be able to react to changes to capabilities. For quick debugging Android also
 * provides {@link android.net.ConnectivityManager#getNetworkCapabilities(android.net.Network) ConnectivityManager.getNetworkCapabilities(Network)},
 * but the dynamic nature of networking makes this ill-suited to production
 * code since capabilities obtained in this way can go stale immediately.
 *
 * <p>Also see {@link android.net.NetworkRequest NetworkRequest} which uses the same capabilities
 * together with {@link android.net.ConnectivityManager#requestNetwork ConnectivityManager.requestNetwork} for how to
 * request the system brings up the kind of network your application needs.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class NetworkCapabilities implements android.os.Parcelable {

public NetworkCapabilities() { throw new RuntimeException("Stub!"); }

public NetworkCapabilities(android.net.NetworkCapabilities nc) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

/**
 * {@inheritDoc}

 * @param obj This value may be {@code null}.
 */

public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

/**
 * Gets all the capabilities set on this {@code NetworkCapability} instance.
 *
 * @return an array of capability values for this instance.
 
 * This value cannot be {@code null}.

 * Value is {@link android.net.NetworkCapabilities#NET_CAPABILITY_MMS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_SUPL}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_DUN}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_FOTA}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_IMS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_CBS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_WIFI_P2P}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_IA}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_RCS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_XCAP}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_EIMS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_METERED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_INTERNET}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_RESTRICTED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_TRUSTED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_VPN}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_VALIDATED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_CAPTIVE_PORTAL}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_ROAMING}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_FOREGROUND}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_CONGESTED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_SUSPENDED}, android.net.NetworkCapabilities.NET_CAPABILITY_OEM_PAID, {@link android.net.NetworkCapabilities#NET_CAPABILITY_MCX}, android.net.NetworkCapabilities.NET_CAPABILITY_PARTIAL_CONNECTIVITY, {@link android.net.NetworkCapabilities#NET_CAPABILITY_TEMPORARILY_NOT_METERED}, android.net.NetworkCapabilities.NET_CAPABILITY_OEM_PRIVATE, android.net.NetworkCapabilities.NET_CAPABILITY_VEHICLE_INTERNAL, android.net.NetworkCapabilities.NET_CAPABILITY_NOT_VCN_MANAGED, {@link android.net.NetworkCapabilities#NET_CAPABILITY_ENTERPRISE}, android.net.NetworkCapabilities.NET_CAPABILITY_VSIM, android.net.NetworkCapabilities.NET_CAPABILITY_BIP, {@link android.net.NetworkCapabilities#NET_CAPABILITY_HEAD_UNIT}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_MMTEL}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_PRIORITIZE_LATENCY}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_PRIORITIZE_BANDWIDTH}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_LOCAL_NETWORK}, or {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_BANDWIDTH_CONSTRAINED}
 */

@android.annotation.NonNull
public int[] getCapabilities() { throw new RuntimeException("Stub!"); }

/**
 * Get enteprise identifiers set.
 *
 * Get all the enterprise capabilities identifier set on this {@code NetworkCapability}
 * If NET_CAPABILITY_ENTERPRISE is set and no enterprise ID is set, it is
 * considered to have NET_CAPABILITY_ENTERPRISE by default.
 * @return all the enterprise capabilities identifier set.
 *
 
 * This value cannot be {@code null}.

 * Value is {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_1}, {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_2}, {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_3}, {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_4}, or {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_5}
 */

@android.annotation.NonNull
public int[] getEnterpriseIds() { throw new RuntimeException("Stub!"); }

/**
 * Retrieves the downstream bandwidth for this network in Kbps.  This always only refers to
 * the estimated first hop transport bandwidth.
 *
 * @return The estimated first hop downstream (network to device) bandwidth.
 */

public int getLinkDownstreamBandwidthKbps() { throw new RuntimeException("Stub!"); }

/**
 * Retrieves the upstream bandwidth for this network in Kbps.  This always only refers to
 * the estimated first hop transport bandwidth.
 *
 * @return The estimated first hop upstream (device to network) bandwidth.
 */

public int getLinkUpstreamBandwidthKbps() { throw new RuntimeException("Stub!"); }

/**
 * Gets the optional bearer specific network specifier. May be {@code null} if not set.
 *
 * @return The optional {@link android.net.NetworkSpecifier NetworkSpecifier} specifying the bearer specific network
 *         specifier or {@code null}.
 */

@android.annotation.Nullable
public android.net.NetworkSpecifier getNetworkSpecifier() { throw new RuntimeException("Stub!"); }

/**
 * Retrieves the UID of the app that owns this network.
 *
 * <p>For user privacy reasons, this field will only be populated if the following conditions
 * are met:
 *
 * <p>The caller is the network owner, AND one of the following sets of requirements is met:
 *
 * <ol>
 *   <li>The described Network is a VPN
 * </ol>
 *
 * <p>OR:
 *
 * <ol>
 *   <li>The calling app is the network owner
 *   <li>The calling app has the ACCESS_FINE_LOCATION permission granted
 *   <li>The user's location toggle is on
 * </ol>
 *
 * Instances of NetworkCapabilities sent to apps without the appropriate permissions will have
 * this field cleared out.
 *
 * <p>
 * This field will only be populated for VPN and wifi network suggestor apps (i.e using
 * {@link android.net.wifi.WifiNetworkSuggestion WifiNetworkSuggestion}), and only for the
 * network they own. In the case of wifi network suggestors apps, this field is also location
 * sensitive, so the app needs to hold {@link android.Manifest.permission#ACCESS_FINE_LOCATION}
 * permission. If the app targets SDK version greater than or equal to
 * {@link android.os.Build.VERSION_CODES#S Build.VERSION_CODES.S}, then they also need to use
 * {@link android.net.ConnectivityManager.NetworkCallback#FLAG_INCLUDE_LOCATION_INFO NetworkCallback.FLAG_INCLUDE_LOCATION_INFO} to get the info in their callback. If the
 * apps targets SDK version equal to {{@link android.os.Build.VERSION_CODES#R Build.VERSION_CODES.R}, this field will always be
 * included. The app will be blamed for location access if this field is included.
 * </p>
 */

public int getOwnerUid() { throw new RuntimeException("Stub!"); }

/**
 * Retrieves the signal strength.
 *
 * @return The bearer-specific signal strength.
 */

public int getSignalStrength() { throw new RuntimeException("Stub!"); }

/**
 * Gets the subscription ID set that associated to this network or request.
 *
 * <p>Instances of NetworkCapabilities will only have this field populated by the system if the
 * receiver holds the NETWORK_FACTORY permission. In all other cases, it will be the empty set.
 *
 * @return

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.Set<java.lang.Integer> getSubscriptionIds() { throw new RuntimeException("Stub!"); }

/**
 * Returns a transport-specific information container. The application may cast this
 * container to a concrete sub-class based on its knowledge of the network request. The
 * application should be able to deal with a {@code null} return value or an invalid case,
 * e.g. use {@code instanceof} operator to verify expected type.
 *
 * @return A concrete implementation of the {@link android.net.TransportInfo TransportInfo} class or null if not
 * available for the network.
 */

@android.annotation.Nullable
public android.net.TransportInfo getTransportInfo() { throw new RuntimeException("Stub!"); }

/**
 * Tests for the presence of a capability on this instance.
 *
 * @param capability the capability to be tested for.
 * Value is {@link android.net.NetworkCapabilities#NET_CAPABILITY_MMS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_SUPL}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_DUN}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_FOTA}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_IMS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_CBS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_WIFI_P2P}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_IA}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_RCS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_XCAP}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_EIMS}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_METERED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_INTERNET}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_RESTRICTED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_TRUSTED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_VPN}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_VALIDATED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_CAPTIVE_PORTAL}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_ROAMING}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_FOREGROUND}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_CONGESTED}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_SUSPENDED}, android.net.NetworkCapabilities.NET_CAPABILITY_OEM_PAID, {@link android.net.NetworkCapabilities#NET_CAPABILITY_MCX}, android.net.NetworkCapabilities.NET_CAPABILITY_PARTIAL_CONNECTIVITY, {@link android.net.NetworkCapabilities#NET_CAPABILITY_TEMPORARILY_NOT_METERED}, android.net.NetworkCapabilities.NET_CAPABILITY_OEM_PRIVATE, android.net.NetworkCapabilities.NET_CAPABILITY_VEHICLE_INTERNAL, android.net.NetworkCapabilities.NET_CAPABILITY_NOT_VCN_MANAGED, {@link android.net.NetworkCapabilities#NET_CAPABILITY_ENTERPRISE}, android.net.NetworkCapabilities.NET_CAPABILITY_VSIM, android.net.NetworkCapabilities.NET_CAPABILITY_BIP, {@link android.net.NetworkCapabilities#NET_CAPABILITY_HEAD_UNIT}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_MMTEL}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_PRIORITIZE_LATENCY}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_PRIORITIZE_BANDWIDTH}, {@link android.net.NetworkCapabilities#NET_CAPABILITY_LOCAL_NETWORK}, or {@link android.net.NetworkCapabilities#NET_CAPABILITY_NOT_BANDWIDTH_CONSTRAINED}
 * @return {@code true} if set on this instance.
 */

public boolean hasCapability(int capability) { throw new RuntimeException("Stub!"); }

/**
 * Tests for the presence of an enterprise capability identifier on this instance.
 *
 * If NET_CAPABILITY_ENTERPRISE is set and no enterprise ID is set, it is
 * considered to have NET_CAPABILITY_ENTERPRISE by default.
 * @param enterpriseId the enterprise capability identifier to be tested for.
 * Value is {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_1}, {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_2}, {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_3}, {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_4}, or {@link android.net.NetworkCapabilities#NET_ENTERPRISE_ID_5}
 * @return {@code true} if set on this instance.
 */

public boolean hasEnterpriseId(int enterpriseId) { throw new RuntimeException("Stub!"); }

/**
 * Tests for the presence of a transport on this instance.
 *
 * @param transportType the transport type to be tested for.
 * Value is {@link android.net.NetworkCapabilities#TRANSPORT_CELLULAR}, {@link android.net.NetworkCapabilities#TRANSPORT_WIFI}, {@link android.net.NetworkCapabilities#TRANSPORT_BLUETOOTH}, {@link android.net.NetworkCapabilities#TRANSPORT_ETHERNET}, {@link android.net.NetworkCapabilities#TRANSPORT_VPN}, {@link android.net.NetworkCapabilities#TRANSPORT_WIFI_AWARE}, {@link android.net.NetworkCapabilities#TRANSPORT_LOWPAN}, android.net.NetworkCapabilities.TRANSPORT_TEST, {@link android.net.NetworkCapabilities#TRANSPORT_USB}, {@link android.net.NetworkCapabilities#TRANSPORT_THREAD}, or {@link android.net.NetworkCapabilities#TRANSPORT_SATELLITE}
 * @return {@code true} if set on this instance.
 */

public boolean hasTransport(int transportType) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

/**
 * {@inheritDoc}

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.net.NetworkCapabilities> CREATOR;
static { CREATOR = null; }

/**
 * Indicates that this network was found to have a captive portal in place last time it was
 * probed.
 */

public static final int NET_CAPABILITY_CAPTIVE_PORTAL = 17; // 0x11

/**
 * Indicates this is a network that has the ability to reach the carrier's
 * CBS servers, used for carrier specific services.
 */

public static final int NET_CAPABILITY_CBS = 5; // 0x5

/**
 * Indicates this is a network that has the ability to reach the carrier's
 * DUN or tethering gateway.
 */

public static final int NET_CAPABILITY_DUN = 2; // 0x2

/**
 * Indicates this is a network that has the ability to reach a carrier's
 * Emergency IMS servers or other services, used for network signaling
 * during emergency calls.
 */

public static final int NET_CAPABILITY_EIMS = 10; // 0xa

/**
 * Indicates that this network is intended for enterprise use.
 * <p>
 * 5G URSP rules may indicate that all data should use a connection dedicated for enterprise
 * use. If the enterprise capability is requested, all enterprise traffic will be routed over
 * the connection with this capability.
 */

public static final int NET_CAPABILITY_ENTERPRISE = 29; // 0x1d

/**
 * Indicates that this network is available for use by apps, and not a network that is being
 * kept up in the background to facilitate fast network switching.
 */

public static final int NET_CAPABILITY_FOREGROUND = 19; // 0x13

/**
 * Indicates this is a network that has the ability to reach the carrier's
 * FOTA portal, used for over the air updates.
 */

public static final int NET_CAPABILITY_FOTA = 3; // 0x3

/**
 * Indicates that this network is connected to an automotive head unit.
 */

public static final int NET_CAPABILITY_HEAD_UNIT = 32; // 0x20

/**
 * Indicates this is a network that has the ability to reach a carrier's
 * Initial Attach servers.
 */

public static final int NET_CAPABILITY_IA = 7; // 0x7

/**
 * Indicates this is a network that has the ability to reach the carrier's
 * IMS servers, used for network registration and signaling.
 */

public static final int NET_CAPABILITY_IMS = 4; // 0x4

/**
 * Indicates that this network should be able to reach the internet.
 */

public static final int NET_CAPABILITY_INTERNET = 12; // 0xc

/**
 * Indicates that this network is a local network.
 *
 * Local networks are networks where the device is not obtaining IP addresses from the
 * network, but advertising IP addresses itself. Examples of local networks are:
 * <ul>
 * <li>USB tethering or Wi-Fi hotspot networks to which the device is sharing its Internet
 * connectivity.
 * <li>Thread networks where the current device is the Thread Border Router.
 * <li>Wi-Fi P2P networks where the current device is the Group Owner.
 * </ul>
 *
 * Networks used to obtain Internet access are never local networks.
 *
 * Apps that target an SDK before {@link Build.VERSION_CODES.VANILLA_ICE_CREAM} will not see
 * networks with this capability unless they explicitly set the NET_CAPABILITY_LOCAL_NETWORK
 * in their NetworkRequests.
 */

public static final int NET_CAPABILITY_LOCAL_NETWORK = 36; // 0x24

/**
 * Indicates this is a network that has the ability to reach a carrier's Mission Critical
 * servers.
 */

public static final int NET_CAPABILITY_MCX = 23; // 0x17

/**
 * Indicates this is a network that has the ability to reach the
 * carrier's MMSC for sending and receiving MMS messages.
 */

public static final int NET_CAPABILITY_MMS = 0; // 0x0

/**
 * Indicates that this network has ability to support MMTEL (Multimedia Telephony service).
 */

public static final int NET_CAPABILITY_MMTEL = 33; // 0x21

/**
 * Indicates that this is not a bandwidth-constrained network.
 *
 * Starting from {@link Build.VERSION_CODES.VANILLA_ICE_CREAM}, this capability is by default
 * set in {@link android.net.NetworkRequest NetworkRequest}s and true for most networks.
 *
 * If a network lacks this capability, it is bandwidth-constrained. Bandwidth constrained
 * networks cannot support high-bandwidth data transfers and applications that request and use
 * them must ensure that they limit bandwidth usage to below the values returned by
 * {@link #getLinkDownstreamBandwidthKbps()} and {@link #getLinkUpstreamBandwidthKbps()} and
 * limit the frequency of their network usage. If applications perform high-bandwidth data
 * transfers on constrained networks or perform network access too frequently, the system may
 * block the app's access to the network. The system may take other measures to reduce network
 * usage on constrained networks, such as disabling network access to apps that are not in the
 * foreground.
 */

public static final int NET_CAPABILITY_NOT_BANDWIDTH_CONSTRAINED = 37; // 0x25

/**
 * Indicates that this network is not congested.
 * <p>
 * When a network is congested, applications should defer network traffic
 * that can be done at a later time, such as uploading analytics.
 */

public static final int NET_CAPABILITY_NOT_CONGESTED = 20; // 0x14

/**
 * Indicates that this network is unmetered.
 */

public static final int NET_CAPABILITY_NOT_METERED = 11; // 0xb

/**
 * Indicates that this network is available for general use.  If this is not set
 * applications should not attempt to communicate on this network.  Note that this
 * is simply informative and not enforcement - enforcement is handled via other means.
 * Set by default.
 */

public static final int NET_CAPABILITY_NOT_RESTRICTED = 13; // 0xd

/**
 * Indicates that this network is not roaming.
 */

public static final int NET_CAPABILITY_NOT_ROAMING = 18; // 0x12

/**
 * Indicates that this network is not currently suspended.
 * <p>
 * When a network is suspended, the network's IP addresses and any connections
 * established on the network remain valid, but the network is temporarily unable
 * to transfer data. This can happen, for example, if a cellular network experiences
 * a temporary loss of signal, such as when driving through a tunnel, etc.
 * A network with this capability is not suspended, so is expected to be able to
 * transfer data.
 */

public static final int NET_CAPABILITY_NOT_SUSPENDED = 21; // 0x15

/**
 * Indicates that this network is not a VPN.  This capability is set by default and should be
 * explicitly cleared for VPN networks.
 */

public static final int NET_CAPABILITY_NOT_VPN = 15; // 0xf

/**
 * Indicates that this network should be able to prioritize bandwidth for the internet.
 *
 * Starting with {@link android.os.Build.VERSION_CODES#UPSIDE_DOWN_CAKE Build.VERSION_CODES.UPSIDE_DOWN_CAKE}, requesting this capability with
 * {@link android.net.ConnectivityManager#requestNetwork ConnectivityManager.requestNetwork} requires declaration in the self-certified
 * network capabilities. See {@link android.net.NetworkRequest NetworkRequest} for the self-certification documentation.
 */

public static final int NET_CAPABILITY_PRIORITIZE_BANDWIDTH = 35; // 0x23

/**
 * Indicates that this network should be able to prioritize latency for the internet.
 *
 * Starting with {@link android.os.Build.VERSION_CODES#UPSIDE_DOWN_CAKE Build.VERSION_CODES.UPSIDE_DOWN_CAKE}, requesting this capability with
 * {@link android.net.ConnectivityManager#requestNetwork ConnectivityManager.requestNetwork} requires declaration in the self-certified
 * network capabilities. See {@link android.net.NetworkRequest NetworkRequest} for the self-certification documentation.
 */

public static final int NET_CAPABILITY_PRIORITIZE_LATENCY = 34; // 0x22

/**
 * Indicates this is a network that has the ability to reach a carrier's
 * RCS servers, used for Rich Communication Services.
 */

public static final int NET_CAPABILITY_RCS = 8; // 0x8

/**
 * Indicates this is a network that has the ability to reach the carrier's
 * SUPL server, used to retrieve GPS information.
 */

public static final int NET_CAPABILITY_SUPL = 1; // 0x1

/**
 * Indicates that this network is temporarily unmetered.
 * <p>
 * This capability will be set for networks that are generally metered, but are currently
 * unmetered, e.g., because the user is in a particular area. This capability can be changed at
 * any time. When it is removed, applications are responsible for stopping any data transfer
 * that should not occur on a metered network.
 * Note that most apps should use {@link #NET_CAPABILITY_NOT_METERED} instead. For more
 * information, see https://developer.android.com/about/versions/11/features/5g#meteredness.
 */

public static final int NET_CAPABILITY_TEMPORARILY_NOT_METERED = 25; // 0x19

/**
 * Indicates that the user has indicated implicit trust of this network.  This
 * generally means it's a sim-selected carrier, a plugged in ethernet, a paired
 * BT device or a wifi the user asked to connect to.  Untrusted networks
 * are probably limited to unknown wifi AP.  Set by default.
 */

public static final int NET_CAPABILITY_TRUSTED = 14; // 0xe

/**
 * Indicates that connectivity on this network was successfully validated. For example, for a
 * network with NET_CAPABILITY_INTERNET, it means that Internet connectivity was successfully
 * detected.
 */

public static final int NET_CAPABILITY_VALIDATED = 16; // 0x10

/**
 * Indicates this is a network that has the ability to reach a Wi-Fi direct
 * peer.
 */

public static final int NET_CAPABILITY_WIFI_P2P = 6; // 0x6

/**
 * Indicates this is a network that has the ability to reach a carrier's
 * XCAP servers, used for configuration and control.
 */

public static final int NET_CAPABILITY_XCAP = 9; // 0x9

/**
 * Enterprise capability identifier 1. It will be used to uniquely identify specific
 * enterprise network.
 */

public static final int NET_ENTERPRISE_ID_1 = 1; // 0x1

/**
 * Enterprise capability identifier 2. It will be used to uniquely identify specific
 * enterprise network.
 */

public static final int NET_ENTERPRISE_ID_2 = 2; // 0x2

/**
 * Enterprise capability identifier 3. It will be used to uniquely identify specific
 * enterprise network.
 */

public static final int NET_ENTERPRISE_ID_3 = 3; // 0x3

/**
 * Enterprise capability identifier 4. It will be used to uniquely identify specific
 * enterprise network.
 */

public static final int NET_ENTERPRISE_ID_4 = 4; // 0x4

/**
 * Enterprise capability identifier 5. It will be used to uniquely identify specific
 * enterprise network.
 */

public static final int NET_ENTERPRISE_ID_5 = 5; // 0x5

/**
 * Magic value that indicates no signal strength provided. A request specifying this value is
 * always satisfied.
 */

public static final int SIGNAL_STRENGTH_UNSPECIFIED = -2147483648; // 0x80000000

/**
 * Indicates this network uses a Bluetooth transport.
 */

public static final int TRANSPORT_BLUETOOTH = 2; // 0x2

/**
 * Indicates this network uses a Cellular transport.
 */

public static final int TRANSPORT_CELLULAR = 0; // 0x0

/**
 * Indicates this network uses an Ethernet transport.
 */

public static final int TRANSPORT_ETHERNET = 3; // 0x3

/**
 * Indicates this network uses a LoWPAN transport.
 */

public static final int TRANSPORT_LOWPAN = 6; // 0x6

/**
 * Indicates this network uses a Satellite transport.
 */

public static final int TRANSPORT_SATELLITE = 10; // 0xa

/**
 * Indicates this network uses a Thread transport.
 */

public static final int TRANSPORT_THREAD = 9; // 0x9

/**
 * Indicates this network uses a USB transport.
 */

public static final int TRANSPORT_USB = 8; // 0x8

/**
 * Indicates this network uses a VPN transport.
 */

public static final int TRANSPORT_VPN = 4; // 0x4

/**
 * Indicates this network uses a Wi-Fi transport.
 */

public static final int TRANSPORT_WIFI = 1; // 0x1

/**
 * Indicates this network uses a Wi-Fi Aware transport.
 */

public static final int TRANSPORT_WIFI_AWARE = 5; // 0x5
}

