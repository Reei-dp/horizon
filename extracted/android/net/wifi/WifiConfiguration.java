/*
 * Copyright (C) 2008 The Android Open Source Project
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


package android.net.wifi;

import android.net.IpConfiguration;
import android.net.NetworkSpecifier;
import android.net.ProxyInfo;
import android.os.Parcelable;
import java.util.Set;

/**
 * A class representing a configured Wi-Fi network, including the
 * security configuration.
 *
 * @deprecated Use {@link android.net.wifi.WifiNetworkSpecifier.Builder WifiNetworkSpecifier.Builder} to create {@link android.net.NetworkSpecifier NetworkSpecifier} and
 * {@link android.net.wifi.WifiNetworkSuggestion.Builder WifiNetworkSuggestion.Builder} to create {@link android.net.wifi.WifiNetworkSuggestion WifiNetworkSuggestion}. This class can
 * still be used with privileged APIs such as
 * {@link android.net.wifi.WifiManager#addNetwork(android.net.wifi.WifiConfiguration) WifiManager.addNetwork(WifiConfiguration)}.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class WifiConfiguration implements android.os.Parcelable {

@Deprecated
public WifiConfiguration() { throw new RuntimeException("Stub!"); }

/**
 * Copy constructor
 * @param source This value cannot be {@code null}.
 */

@Deprecated
public WifiConfiguration(@android.annotation.NonNull android.net.wifi.WifiConfiguration source) { throw new RuntimeException("Stub!"); }

/** Implement the Parcelable interface {@hide} */

@Deprecated
public int describeContents() { throw new RuntimeException("Stub!"); }

/**
 * Returns the HTTP proxy used by this object.
 * @return a {@link android.net.ProxyInfo httpProxy} representing the proxy specified by this
 *                  WifiConfiguration, or {@code null} if no proxy is specified.
 */

@Deprecated
public android.net.ProxyInfo getHttpProxy() { throw new RuntimeException("Stub!"); }

/**
 * Return a String that can be used to uniquely identify this WifiConfiguration.
 * <br />
 * Note: Do not persist this value! This value is not guaranteed to remain backwards compatible.

 * @return This value cannot be {@code null}.
 */

@Deprecated
@android.annotation.NonNull
public java.lang.String getKey() { throw new RuntimeException("Stub!"); }

/**
 * Get the MAC randomization setting for this network.

 * @return Value is {@link android.net.wifi.WifiConfiguration#RANDOMIZATION_NONE}, {@link android.net.wifi.WifiConfiguration#RANDOMIZATION_PERSISTENT}, {@link android.net.wifi.WifiConfiguration#RANDOMIZATION_NON_PERSISTENT}, or {@link android.net.wifi.WifiConfiguration#RANDOMIZATION_AUTO}
 */

@Deprecated
public int getMacRandomizationSetting() { throw new RuntimeException("Stub!"); }

/**
 * Returns MAC address set to be the local randomized MAC address.
 * Depending on user preference, the device may or may not use the returned MAC address for
 * connections to this network.
 * <p>
 * Information is restricted to Device Owner, Profile Owner, and Carrier apps
 * (which will only obtain addresses for configurations which they create). Other callers
 * will receive a default "02:00:00:00:00:00" MAC address.

 * @return This value cannot be {@code null}.
 */

@Deprecated
@android.annotation.NonNull
public android.net.MacAddress getRandomizedMacAddress() { throw new RuntimeException("Stub!"); }

/**
 * To check if this WifiConfiguration supports configuring a peer Enrollee device with
 * SECURITY_TYPE_DPP
 */

@Deprecated
public boolean isDppConfigurator() { throw new RuntimeException("Stub!"); }

/**
 * Identify if this configuration represents a Passpoint network
 */

@Deprecated
public boolean isPasspoint() { throw new RuntimeException("Stub!"); }

/**
 * Set the {@link android.net.ProxyInfo ProxyInfo} for this WifiConfiguration. This method should only be used by a
 * device owner or profile owner. When other apps attempt to save a {@link android.net.wifi.WifiConfiguration WifiConfiguration}
 * with modified proxy settings, the methods {@link android.net.wifi.WifiManager#addNetwork WifiManager.addNetwork} and
 * {@link android.net.wifi.WifiManager#updateNetwork WifiManager.updateNetwork} fail and return {@code -1}.
 *
 * @param httpProxy {@link android.net.ProxyInfo ProxyInfo} representing the httpProxy to be used by this
 *                  WifiConfiguration. Setting this to {@code null} will explicitly set no
 *                  proxy, removing any proxy that was previously set.
 */

@Deprecated
public void setHttpProxy(android.net.ProxyInfo httpProxy) { throw new RuntimeException("Stub!"); }

/**
 * Set the {@link android.net.IpConfiguration IpConfiguration} for this network.
 *
 * @param ipConfiguration a {@link android.net.IpConfiguration IpConfiguration} to use for this Wi-Fi configuration, or
 *                        {@code null} to use the default configuration.
 */

@Deprecated
public void setIpConfiguration(@android.annotation.Nullable android.net.IpConfiguration ipConfiguration) { throw new RuntimeException("Stub!"); }

/**
 * Set the MAC randomization setting for this network.
 * <p>
 * Caller must satify one of the following conditions:
 * </p>
 * <ul>
 * <li>Have {@code android.Manifest.permission#NETWORK_SETTINGS} permission.</li>
 * <li>Have {@code android.Manifest.permission#NETWORK_SETUP_WIZARD} permission.</li>
 * <li>Be in Demo Mode.</li>
 * <li>Be the creator adding or updating a passpoint network.</li>
 * <li>Be an admin updating their own network.</li>
 * </ul>

 * @param macRandomizationSetting Value is {@link android.net.wifi.WifiConfiguration#RANDOMIZATION_NONE}, {@link android.net.wifi.WifiConfiguration#RANDOMIZATION_PERSISTENT}, {@link android.net.wifi.WifiConfiguration#RANDOMIZATION_NON_PERSISTENT}, or {@link android.net.wifi.WifiConfiguration#RANDOMIZATION_AUTO}
 */

@Deprecated
public void setMacRandomizationSetting(int macRandomizationSetting) { throw new RuntimeException("Stub!"); }

/**
 * Set the various security params to correspond to the provided security type.
 * This is accomplished by setting the various BitSets exposed in WifiConfiguration.
 * <br>
 * This API would clear existing security types and add a default one.
 *
 * Before calling this API with {@link #SECURITY_TYPE_DPP} as securityType,
 * call {@link android.net.wifi.WifiManager#isEasyConnectDppAkmSupported() }}
 */

@Deprecated
public void setSecurityParams(int securityType) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/** Implement the Parcelable interface {@hide} */

@Deprecated
public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

/**
 * When set, this network configuration entry should only be used when
 * associating with the AP having the specified BSSID. The value is
 * a string in the format of an Ethernet MAC address, e.g.,
 * <code>XX:XX:XX:XX:XX:XX</code> where each <code>X</code> is a hex digit.
 */

@Deprecated public java.lang.String BSSID;

/**
 * Fully qualified domain name of a Passpoint configuration
 */

@Deprecated public java.lang.String FQDN;

/**
 * Let the wifi framework automatically decide the MAC randomization strategy.
 */

@Deprecated public static final int RANDOMIZATION_AUTO = 3; // 0x3

/**
 * Use factory MAC when connecting to this network
 */

@Deprecated public static final int RANDOMIZATION_NONE = 0; // 0x0

/**
 * Use a randomly generated MAC address for connections to this network.
 * This option does not persist the randomized MAC address.
 */

@Deprecated public static final int RANDOMIZATION_NON_PERSISTENT = 2; // 0x2

/**
 * Generate a randomized MAC once and reuse it for all connections to this network
 */

@Deprecated public static final int RANDOMIZATION_PERSISTENT = 1; // 0x1

/** Security type for Easy Connect (DPP) network */

@Deprecated public static final int SECURITY_TYPE_DPP = 13; // 0xd

/** Security type for an EAP network. */

@Deprecated public static final int SECURITY_TYPE_EAP = 3; // 0x3

/**
 * Security type for a WPA3-Enterprise in 192-bit security network.
 * @deprecated Use the {@link #SECURITY_TYPE_EAP_WPA3_ENTERPRISE_192_BIT} constant
 * (which is the same value).
 */

@Deprecated public static final int SECURITY_TYPE_EAP_SUITE_B = 5; // 0x5

/** Security type for a WPA3-Enterprise network. */

@Deprecated public static final int SECURITY_TYPE_EAP_WPA3_ENTERPRISE = 9; // 0x9

/**
 * Security type for a WPA3-Enterprise in 192-bit security network.
 * This is the same as {@link #SECURITY_TYPE_EAP_SUITE_B} and uses the same value.
 */

@Deprecated public static final int SECURITY_TYPE_EAP_WPA3_ENTERPRISE_192_BIT = 5; // 0x5

/** Security type for an open network. */

@Deprecated public static final int SECURITY_TYPE_OPEN = 0; // 0x0

/** Security type for an OWE network. */

@Deprecated public static final int SECURITY_TYPE_OWE = 6; // 0x6

/** Security type for a PSK network. */

@Deprecated public static final int SECURITY_TYPE_PSK = 2; // 0x2

/** Security type for an SAE network. */

@Deprecated public static final int SECURITY_TYPE_SAE = 4; // 0x4

/** Security type for a WAPI Certificate network. */

@Deprecated public static final int SECURITY_TYPE_WAPI_CERT = 8; // 0x8

/** Security type for a WAPI PSK network. */

@Deprecated public static final int SECURITY_TYPE_WAPI_PSK = 7; // 0x7

/** Security type for a WEP network. */

@Deprecated public static final int SECURITY_TYPE_WEP = 1; // 0x1

/**
 * The network's SSID. Can either be a UTF-8 string,
 * which must be enclosed in double quotation marks
 * (e.g., {@code "MyNetwork"}), or a string of
 * hex digits, which are not enclosed in quotes
 * (e.g., {@code 01a243f405}).
 */

@Deprecated public java.lang.String SSID;

/**
 * The set of authentication protocols supported by this configuration.
 * See {@link android.net.wifi.WifiConfiguration.AuthAlgorithm AuthAlgorithm} for descriptions of the values.
 * Defaults to automatic selection.
 */

@Deprecated @android.annotation.NonNull public java.util.BitSet allowedAuthAlgorithms;

/**
 * The set of group ciphers supported by this configuration.
 * See {@link android.net.wifi.WifiConfiguration.GroupCipher GroupCipher} for descriptions of the values.
 * Defaults to CCMP TKIP WEP104 WEP40.
 */

@Deprecated @android.annotation.NonNull public java.util.BitSet allowedGroupCiphers;

/**
 * The set of group management ciphers supported by this configuration.
 * See {@link android.net.wifi.WifiConfiguration.GroupMgmtCipher GroupMgmtCipher} for descriptions of the values.
 */

@Deprecated @android.annotation.NonNull public java.util.BitSet allowedGroupManagementCiphers;

/**
 * The set of key management protocols supported by this configuration.
 * See {@link android.net.wifi.WifiConfiguration.KeyMgmt KeyMgmt} for descriptions of the values.
 * Defaults to WPA-PSK WPA-EAP.
 */

@Deprecated @android.annotation.NonNull public java.util.BitSet allowedKeyManagement;

/**
 * The set of pairwise ciphers for WPA supported by this configuration.
 * See {@link android.net.wifi.WifiConfiguration.PairwiseCipher PairwiseCipher} for descriptions of the values.
 * Defaults to CCMP TKIP.
 */

@Deprecated @android.annotation.NonNull public java.util.BitSet allowedPairwiseCiphers;

/**
 * The set of security protocols supported by this configuration.
 * See {@link android.net.wifi.WifiConfiguration.Protocol Protocol} for descriptions of the values.
 * Defaults to WPA RSN.
 */

@Deprecated @android.annotation.NonNull public java.util.BitSet allowedProtocols;

/**
 * The set of SuiteB ciphers supported by this configuration.
 * To be used for WPA3-Enterprise mode. Set automatically by the framework based on the
 * certificate type that is used in this configuration.
 */

@Deprecated @android.annotation.NonNull public java.util.BitSet allowedSuiteBCiphers;

/**
 * The enterprise configuration details specifying the EAP method,
 * certificates and other settings associated with the EAP.
 */

@Deprecated public android.net.wifi.WifiEnterpriseConfig enterpriseConfig;

/**
 * This is a network that does not broadcast its SSID, so an
 * SSID-specific probe request must be used for scans.
 */

@Deprecated public boolean hiddenSSID;

/**
 * Flag indicating if this network is provided by a home Passpoint provider or a roaming
 * Passpoint provider.  This flag will be {@code true} if this network is provided by
 * a home Passpoint provider and {@code false} if is provided by a roaming Passpoint provider
 * or is a non-Passpoint network.
 */

@Deprecated public boolean isHomeProviderNetwork;

/**
 * The ID number that the supplicant uses to identify this
 * network configuration entry. This must be passed as an argument
 * to most calls into the supplicant.
 */

@Deprecated public int networkId;

/**
 * Pre-shared key for use with WPA-PSK. Either an ASCII string enclosed in
 * double quotation marks (e.g., {@code "abcdefghij"} for PSK passphrase or
 * a string of 64 hex digits for raw PSK.
 * <p/>
 * When the value of this key is read, the actual key is
 * not returned, just a "*" if the key has a value, or the null
 * string otherwise.
 */

@Deprecated public java.lang.String preSharedKey;

/**
 * Priority determines the preference given to a network by {@code wpa_supplicant}
 * when choosing an access point with which to associate.
 * @deprecated This field does not exist anymore.
 */

@Deprecated public int priority;

/**
 * Name of Passpoint credential provider
 */

@Deprecated public java.lang.String providerFriendlyName;

/**
 * Roaming Consortium Id list for Passpoint credential; identifies a set of networks where
 * Passpoint credential will be considered valid
 */

@Deprecated public long[] roamingConsortiumIds;

/**
 * The current status of this network configuration entry.
 * @see android.net.wifi.WifiConfiguration.Status
 */

@Deprecated public int status;

/**
 * Four WEP keys. For each of the four values, provide either an ASCII
 * string enclosed in double quotation marks (e.g., {@code "abcdef"})
 * or a string of hex digits (e.g., {@code 0102030405}).
 * <p/>
 * When the value of one of these keys is read, the actual key is
 * not returned, just a "*" if the key has a value, or the null
 * string otherwise.
 * @deprecated Due to security and performance limitations, use of WEP networks
 * is discouraged.
 */

@Deprecated public java.lang.String[] wepKeys;

/** Default WEP key index, ranging from 0 to 3.
 * @deprecated Due to security and performance limitations, use of WEP networks
 * is discouraged. */

@Deprecated public int wepTxKeyIndex;
/**
 * Recognized IEEE 802.11 authentication algorithms.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class AuthAlgorithm {

@Deprecated
AuthAlgorithm() { throw new RuntimeException("Stub!"); }

/** LEAP/Network EAP (only used with LEAP) */

@Deprecated public static final int LEAP = 2; // 0x2

/** Open System authentication (required for WPA/WPA2) */

@Deprecated public static final int OPEN = 0; // 0x0

/** SAE (Used only for WPA3-Personal) */

@Deprecated public static final int SAE = 3; // 0x3

/** Shared Key authentication (requires static WEP keys)
 * @deprecated Due to security and performance limitations, use of WEP networks
 * is discouraged. */

@Deprecated public static final int SHARED = 1; // 0x1

@Deprecated public static final java.lang.String[] strings;
static { strings = null; }

@Deprecated public static final java.lang.String varName = "auth_alg";
}

/**
 * Recognized group ciphers.
 * <pre>
 * CCMP = AES in Counter mode with CBC-MAC [RFC 3610, IEEE 802.11i/D7.0]
 * TKIP = Temporal Key Integrity Protocol [IEEE 802.11i/D7.0]
 * WEP104 = WEP (Wired Equivalent Privacy) with 104-bit key
 * WEP40 = WEP (Wired Equivalent Privacy) with 40-bit key (original 802.11)
 * GCMP_256 = AES in Galois/Counter Mode
 * </pre>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class GroupCipher {

@Deprecated
GroupCipher() { throw new RuntimeException("Stub!"); }

/** AES in Counter mode with CBC-MAC [RFC 3610, IEEE 802.11i/D7.0] */

@Deprecated public static final int CCMP = 3; // 0x3

/**
 * AES in Galois/Counter Mode with a 128-bit integrity key
 */

@Deprecated public static final int GCMP_128 = 7; // 0x7

/**
 * AES in Galois/Counter Mode
 */

@Deprecated public static final int GCMP_256 = 5; // 0x5

/**
 * SMS4 cipher for WAPI
 */

@Deprecated public static final int SMS4 = 6; // 0x6

/** Temporal Key Integrity Protocol [IEEE 802.11i/D7.0] */

@Deprecated public static final int TKIP = 2; // 0x2

/** WEP104 = WEP (Wired Equivalent Privacy) with 104-bit key
 * @deprecated Due to security and performance limitations, use of WEP networks
 * is discouraged. */

@Deprecated public static final int WEP104 = 1; // 0x1

/** WEP40 = WEP (Wired Equivalent Privacy) with 40-bit key (original 802.11)
 * @deprecated Due to security and performance limitations, use of WEP networks
 * is discouraged. */

@Deprecated public static final int WEP40 = 0; // 0x0

@Deprecated public static final java.lang.String[] strings;
static { strings = null; }

@Deprecated public static final java.lang.String varName = "group";
}

/**
 * Recognized group management ciphers.
 * <pre>
 * BIP_CMAC_256 = Cipher-based Message Authentication Code 256 bits
 * BIP_GMAC_128 = Galois Message Authentication Code 128 bits
 * BIP_GMAC_256 = Galois Message Authentication Code 256 bits
 * </pre>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class GroupMgmtCipher {

@Deprecated
GroupMgmtCipher() { throw new RuntimeException("Stub!"); }

/** CMAC-256 = Cipher-based Message Authentication Code */

@Deprecated public static final int BIP_CMAC_256 = 0; // 0x0

/** GMAC-128 = Galois Message Authentication Code */

@Deprecated public static final int BIP_GMAC_128 = 1; // 0x1

/** GMAC-256 = Galois Message Authentication Code */

@Deprecated public static final int BIP_GMAC_256 = 2; // 0x2
}

/**
 * Recognized key management schemes.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class KeyMgmt {

@Deprecated
KeyMgmt() { throw new RuntimeException("Stub!"); }

/**
 * Easy Connect - AKA Device Provisioning Protocol (DPP)
 * For more details, visit <a href="https://www.wi-fi.org/">https://www.wi-fi.org/</a> and
 * search for "Easy Connect" or "Device Provisioning Protocol specification".
 */

@Deprecated public static final int DPP = 17; // 0x11

/**
 * IEEE 802.11ai FILS SK with SHA256
 */

@Deprecated public static final int FILS_SHA256 = 15; // 0xf

/**
 * IEEE 802.11ai FILS SK with SHA384:
 */

@Deprecated public static final int FILS_SHA384 = 16; // 0x10

/**
 * IEEE 802.11r Fast BSS Transition with EAP authentication.
 */

@Deprecated public static final int FT_EAP = 7; // 0x7

/**
 * IEEE 802.11r Fast BSS Transition with PSK authentication.
 */

@Deprecated public static final int FT_PSK = 6; // 0x6

/**
 * IEEE 802.1X using EAP authentication and (optionally) dynamically
 * generated WEP keys.
 */

@Deprecated public static final int IEEE8021X = 3; // 0x3

/** WPA is not used; plaintext or static WEP could be used. */

@Deprecated public static final int NONE = 0; // 0x0

/**
 * Hotspot 2.0 r2 OSEN:
 */

@Deprecated public static final int OSEN = 5; // 0x5

/**
 * Opportunististic Wireless Encryption
 */

@Deprecated public static final int OWE = 9; // 0x9

/**
 * Simultaneous Authentication of Equals
 */

@Deprecated public static final int SAE = 8; // 0x8

/**
 * SUITE_B_192 192 bit level
 */

@Deprecated public static final int SUITE_B_192 = 10; // 0xa

/**
 * WAPI certificate to be specified.
 */

@Deprecated public static final int WAPI_CERT = 14; // 0xe

/**
 * WAPI pre-shared key (requires {@code preSharedKey} to be specified).
 */

@Deprecated public static final int WAPI_PSK = 13; // 0xd

/**
 * WPA2 pre-shared key for use with soft access point
 * (requires {@code preSharedKey} to be specified).
 */

@Deprecated public static final int WPA2_PSK = 4; // 0x4

/** WPA using EAP authentication. Generally used with an external authentication server. */

@Deprecated public static final int WPA_EAP = 2; // 0x2

/**
 * WPA using EAP authentication with stronger SHA256-based algorithms.
 */

@Deprecated public static final int WPA_EAP_SHA256 = 12; // 0xc

/** WPA pre-shared key (requires {@code preSharedKey} to be specified). */

@Deprecated public static final int WPA_PSK = 1; // 0x1

/**
 * WPA pre-shared key with stronger SHA256-based algorithms.
 */

@Deprecated public static final int WPA_PSK_SHA256 = 11; // 0xb

@Deprecated public static final java.lang.String[] strings;
static { strings = null; }

@Deprecated public static final java.lang.String varName = "key_mgmt";
}

/**
 * Recognized pairwise ciphers for WPA.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class PairwiseCipher {

@Deprecated
PairwiseCipher() { throw new RuntimeException("Stub!"); }

/** AES in Counter mode with CBC-MAC [RFC 3610, IEEE 802.11i/D7.0] */

@Deprecated public static final int CCMP = 2; // 0x2

/**
 * AES in Galois/Counter Mode with a 128-bit integrity key
 */

@Deprecated public static final int GCMP_128 = 5; // 0x5

/**
 * AES in Galois/Counter Mode
 */

@Deprecated public static final int GCMP_256 = 3; // 0x3

/** Use only Group keys (deprecated) */

@Deprecated public static final int NONE = 0; // 0x0

/**
 * SMS4 cipher for WAPI
 */

@Deprecated public static final int SMS4 = 4; // 0x4

/** Temporal Key Integrity Protocol [IEEE 802.11i/D7.0]
 * @deprecated Due to security and performance limitations, use of WPA-1 networks
 * is discouraged. WPA-2 (RSN) should be used instead. */

@Deprecated public static final int TKIP = 1; // 0x1

@Deprecated public static final java.lang.String[] strings;
static { strings = null; }

@Deprecated public static final java.lang.String varName = "pairwise";
}

/**
 * Recognized security protocols.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Protocol {

@Deprecated
Protocol() { throw new RuntimeException("Stub!"); }

/** RSN WPA2/WPA3/IEEE 802.11i */

@Deprecated public static final int RSN = 1; // 0x1

/**
 * WAPI Protocol
 */

@Deprecated public static final int WAPI = 3; // 0x3

/** WPA/IEEE 802.11i/D3.0
 * @deprecated Due to security and performance limitations, use of WPA-1 networks
 * is discouraged. WPA-2 (RSN) should be used instead. */

@Deprecated public static final int WPA = 0; // 0x0

@Deprecated public static final java.lang.String[] strings;
static { strings = null; }

@Deprecated public static final java.lang.String varName = "proto";
}

/** Possible status of a network configuration. */

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Status {

@Deprecated
Status() { throw new RuntimeException("Stub!"); }

/** this is the network we are currently connected to */

@Deprecated public static final int CURRENT = 0; // 0x0

/** supplicant will not attempt to use this network */

@Deprecated public static final int DISABLED = 1; // 0x1

/** supplicant will consider this network available for association */

@Deprecated public static final int ENABLED = 2; // 0x2

@Deprecated public static final java.lang.String[] strings;
static { strings = null; }
}

}

