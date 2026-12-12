/*
 * Copyright (C) 2011 The Android Open Source Project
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


package android.net.wifi.p2p;

import android.os.Parcelable;

/**
 * A class representing a Wi-Fi P2p group. A p2p group consists of a single group
 * owner and one or more clients. In the case of a group with only two devices, one
 * will be the group owner and the other will be a group client.
 *
 * {@see WifiP2pManager}
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class WifiP2pGroup implements android.os.Parcelable {

public WifiP2pGroup() { throw new RuntimeException("Stub!"); }

/** copy constructor */

public WifiP2pGroup(android.net.wifi.p2p.WifiP2pGroup source) { throw new RuntimeException("Stub!"); }

/** Implement the Parcelable interface */

public int describeContents() { throw new RuntimeException("Stub!"); }

/** Get the list of clients currently part of the p2p group */

public java.util.Collection<android.net.wifi.p2p.WifiP2pDevice> getClientList() { throw new RuntimeException("Stub!"); }

/** Get the operating frequency (in MHz) of the p2p group */

public int getFrequency() { throw new RuntimeException("Stub!"); }

/**
 * Returns the BSSID, if this device is the group owner of the P2P group supporting Wi-Fi
 * Direct R2 protocol.
 * <p>
 * The interface address of a Wi-Fi Direct R2 supported device is randomized. So for every
 * group owner session a randomized interface address will be returned.
 * <p>
 * The BSSID returned will be {@code null}, if this device is a client device or a group owner
 * which doesn't support Wi-Fi Direct R2 protocol.
 * @return the BSSID.
 */

@android.annotation.Nullable
public android.net.MacAddress getGroupOwnerBssid() { throw new RuntimeException("Stub!"); }

/** Get the interface name on which the group is created */

public java.lang.String getInterface() { throw new RuntimeException("Stub!"); }

/** The network ID of the P2P group in wpa_supplicant. */

public int getNetworkId() { throw new RuntimeException("Stub!"); }

/**
 * Get the network name (SSID) of the group. Legacy Wi-Fi clients will discover
 * the p2p group using the network name.
 */

public java.lang.String getNetworkName() { throw new RuntimeException("Stub!"); }

/** Get the details of the group owner as a {@link android.net.wifi.p2p.WifiP2pDevice WifiP2pDevice} object */

public android.net.wifi.p2p.WifiP2pDevice getOwner() { throw new RuntimeException("Stub!"); }

/**
 * Get the passphrase of the group. This function will return a valid passphrase only
 * at the group owner. Legacy Wi-Fi clients will need this passphrase alongside
 * network name obtained from {@link #getNetworkName()} to join the group
 */

public java.lang.String getPassphrase() { throw new RuntimeException("Stub!"); }

/**
 * Get the security type of the group.
 *
 * @return One of the {@code SECURITY_TYPE_*}.

 * Value is {@link android.net.wifi.p2p.WifiP2pGroup#SECURITY_TYPE_UNKNOWN}, {@link android.net.wifi.p2p.WifiP2pGroup#SECURITY_TYPE_WPA2_PSK}, {@link android.net.wifi.p2p.WifiP2pGroup#SECURITY_TYPE_WPA3_COMPATIBILITY}, or {@link android.net.wifi.p2p.WifiP2pGroup#SECURITY_TYPE_WPA3_SAE}
 */

public int getSecurityType() { throw new RuntimeException("Stub!"); }

/** Check whether this device is the group owner of the created p2p group */

public boolean isGroupOwner() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/** Implement the Parcelable interface */

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

/** Implement the Parcelable interface */

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.net.wifi.p2p.WifiP2pGroup> CREATOR;
static { CREATOR = null; }

/**
 * The persistent network id.
 * If a matching persistent profile is found, use it.
 * Otherwise, create a new persistent profile.
 * @see #getNetworkId()
 */

public static final int NETWORK_ID_PERSISTENT = -2; // 0xfffffffe

/**
 * The temporary network id.
 * @see #getNetworkId()
 */

public static final int NETWORK_ID_TEMPORARY = -1; // 0xffffffff

/**
 * The definition of security type unknown. It is set when framework fails to derive the
 * security type from the authentication key management provided by wpa_supplicant.
 */

public static final int SECURITY_TYPE_UNKNOWN = -1; // 0xffffffff

/**
 * The definition of security type WPA2-PSK.
 */

public static final int SECURITY_TYPE_WPA2_PSK = 0; // 0x0

/**
 * The definition of security type WPA3-Compatibility Mode.
 */

public static final int SECURITY_TYPE_WPA3_COMPATIBILITY = 1; // 0x1

/**
 * The definition of security type WPA3-SAE.
 */

public static final int SECURITY_TYPE_WPA3_SAE = 2; // 0x2
}

