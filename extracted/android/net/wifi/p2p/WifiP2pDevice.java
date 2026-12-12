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
 * A class representing a Wi-Fi p2p device
 *
 * Note that the operations are not thread safe
 * {@see WifiP2pManager}
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class WifiP2pDevice implements android.os.Parcelable {

public WifiP2pDevice() { throw new RuntimeException("Stub!"); }

/** copy constructor */

public WifiP2pDevice(android.net.wifi.p2p.WifiP2pDevice source) { throw new RuntimeException("Stub!"); }

/** Implement the Parcelable interface */

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

/**
 * Get the IP address of the connected client device.
 * The application should listen to {@link android.net.wifi.p2p.WifiP2pManager#WIFI_P2P_CONNECTION_CHANGED_ACTION WifiP2pManager.WIFI_P2P_CONNECTION_CHANGED_ACTION}
 * broadcast to obtain the IP address of the connected client. When system assigns the IP
 * address, the connected P2P device information ({@link android.net.wifi.p2p.WifiP2pGroup#getClientList() WifiP2pGroup.getClientList()}) in the
 * group is updated with the IP address and broadcast the group information using
 * {@link android.net.wifi.p2p.WifiP2pManager#EXTRA_WIFI_P2P_GROUP WifiP2pManager.EXTRA_WIFI_P2P_GROUP} extra of the
 * {@link android.net.wifi.p2p.WifiP2pManager#WIFI_P2P_CONNECTION_CHANGED_ACTION WifiP2pManager.WIFI_P2P_CONNECTION_CHANGED_ACTION} broadcast intent.
 *
 * Alternatively, the application can request for the group details with
 * {@link android.net.wifi.p2p.WifiP2pManager#requestGroupInfo WifiP2pManager.requestGroupInfo} and use ({@link android.net.wifi.p2p.WifiP2pGroup#getClientList() WifiP2pGroup.getClientList()}) to
 * obtain the connected client details.
 *
 * @return the IP address if the device is a part of the group; otherwise null.
 */

@android.annotation.Nullable
public java.net.InetAddress getIpAddress() { throw new RuntimeException("Stub!"); }

/**
 * Get the vendor-specific information elements received as part of the discovery
 * of the peer device.
 *
 * @return the list of vendor-specific information elements
 *         The information element format is defined in the IEEE 802.11-2016 spec
 *         Table 9-77.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.List<android.net.wifi.ScanResult.InformationElement> getVendorElements() { throw new RuntimeException("Stub!"); }

/** The Wifi Display information for this device, or null if unavailable. */

@android.annotation.Nullable
public android.net.wifi.p2p.WifiP2pWfdInfo getWfdInfo() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

/** Returns true if the device is a group owner */

public boolean isGroupOwner() { throw new RuntimeException("Stub!"); }

/**
 * Returns true if opportunistic bootstrapping method is supported.
 * Defined in Wi-Fi Alliance Wi-Fi Direct R2 Specification Table 10 - Bootstrapping Methods.
 */

public boolean isOpportunisticBootstrappingMethodSupported() { throw new RuntimeException("Stub!"); }

/**
 * Returns true if passphrase display bootstrapping method is supported.
 * Defined in Wi-Fi Alliance Wi-Fi Direct R2 Specification Table 10 - Bootstrapping Methods.
 */

public boolean isPassphraseDisplayBootstrappingMethodSupported() { throw new RuntimeException("Stub!"); }

/**
 * Returns true if passphrase keypad bootstrapping method is supported.
 * Defined in Wi-Fi Alliance Wi-Fi Direct R2 Specification Table 10 - Bootstrapping Methods.
 */

public boolean isPassphraseKeypadBootstrappingMethodSupported() { throw new RuntimeException("Stub!"); }

/**
 * Returns true if pin-code display bootstrapping method is supported.
 * Defined in Wi-Fi Alliance Wi-Fi Direct R2 Specification Table 10 - Bootstrapping Methods.
 */

public boolean isPinCodeDisplayBootstrappingMethodSupported() { throw new RuntimeException("Stub!"); }

/**
 * Returns true if pin-code keypad bootstrapping method is supported.
 * Defined in Wi-Fi Alliance Wi-Fi Direct R2 Specification Table 10 - Bootstrapping Methods.
 */

public boolean isPinCodeKeypadBootstrappingMethodSupported() { throw new RuntimeException("Stub!"); }

/** Returns true if the device is capable of service discovery */

public boolean isServiceDiscoveryCapable() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/**
 * Update this device's details using another {@link android.net.wifi.p2p.WifiP2pDevice WifiP2pDevice} instance.
 * This will throw an exception if the device address does not match.
 *
 * @param device another instance of {@link android.net.wifi.p2p.WifiP2pDevice WifiP2pDevice} used to update this instance.
 * This value cannot be {@code null}.
 * @throws java.lang.IllegalArgumentException if the device is null or the device address does not match
 */

public void update(@android.annotation.NonNull android.net.wifi.p2p.WifiP2pDevice device) { throw new RuntimeException("Stub!"); }

/** Returns true if WPS display configuration is supported */

public boolean wpsDisplaySupported() { throw new RuntimeException("Stub!"); }

/** Returns true if WPS keypad configuration is supported */

public boolean wpsKeypadSupported() { throw new RuntimeException("Stub!"); }

/** Returns true if WPS push button configuration is supported */

public boolean wpsPbcSupported() { throw new RuntimeException("Stub!"); }

/** Implement the Parcelable interface */

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final int AVAILABLE = 3; // 0x3

public static final int CONNECTED = 0; // 0x0

/** Implement the Parcelable interface */

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.net.wifi.p2p.WifiP2pDevice> CREATOR;
static { CREATOR = null; }

public static final int FAILED = 2; // 0x2

public static final int INVITED = 1; // 0x1

public static final int UNAVAILABLE = 4; // 0x4

/**
 * The device MAC address uniquely identifies a Wi-Fi p2p device
 */

public java.lang.String deviceAddress = "";

/**
 * The device name is a user friendly string to identify a Wi-Fi p2p device
 */

public java.lang.String deviceName = "";

/**
 * Primary device type identifies the type of device. For example, an application
 * could filter the devices discovered to only display printers if the purpose is to
 * enable a printing action from the user. See the Wi-Fi Direct technical specification
 * for the full list of standard device types supported.
 */

public java.lang.String primaryDeviceType;

/**
 * Secondary device type is an optional attribute that can be provided by a device in
 * addition to the primary device type.
 */

public java.lang.String secondaryDeviceType;

/** Device connection status */

public int status = 4; // 0x4
}

