/*
 * Copyright (C) 2013 The Android Open Source Project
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

import java.security.PrivateKey;
import java.security.cert.X509Certificate;

/**
 * Enterprise configuration details for Wi-Fi. Stores details about the EAP method
 * and any associated credentials.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class WifiEnterpriseConfig implements android.os.Parcelable {

public WifiEnterpriseConfig() { throw new RuntimeException("Stub!"); }

/**
 * Copy constructor.
 * This copies over all the fields verbatim (does not ignore masked password fields).
 *
 * @param source Source WifiEnterpriseConfig object.
 */

public WifiEnterpriseConfig(android.net.wifi.WifiEnterpriseConfig source) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

/**
 * Enable Trust On First Use.
 *
 * Trust On First Use (TOFU) simplifies manual or partial configurations
 * of TLS-based EAP networks. TOFU operates by installing the Root CA cert
 * which is received from the server during an initial connection to a new network.
 * Such installation is gated by user approval.
 * Use only when it is not possible to configure the Root CA cert for the server.
 * <br>
 * Note: If a Root CA cert is already configured, this option is ignored,
 * e.g. if {@link #setCaCertificate(java.security.cert.X509Certificate)}, or
 * {@link #setCaCertificates(java.security.cert.X509Certificate[])} is called.
 *
 * @param enable true to enable; false otherwise (the default if the method is not called).
 */

public void enableTrustOnFirstUse(boolean enable) { throw new RuntimeException("Stub!"); }

/**
 * Get alternate subject match
 * @return the alternate subject match string
 */

public java.lang.String getAltSubjectMatch() { throw new RuntimeException("Stub!"); }

/**
 * Get the anonymous identity
 * @return anonymous identity
 */

public java.lang.String getAnonymousIdentity() { throw new RuntimeException("Stub!"); }

/**
 * Get CA certificate. If multiple CA certificates are configured previously,
 * return the first one.
 * @return X.509 CA certificate

 * This value may be {@code null}.
 */

@android.annotation.Nullable
public java.security.cert.X509Certificate getCaCertificate() { throw new RuntimeException("Stub!"); }

/**
 * Get CA certificates.

 * @return This value may be {@code null}.
 */

@android.annotation.Nullable
public java.security.cert.X509Certificate[] getCaCertificates() { throw new RuntimeException("Stub!"); }

/**
 * Get client certificate
 *
 * @return X.509 client certificate
 */

public java.security.cert.X509Certificate getClientCertificate() { throw new RuntimeException("Stub!"); }

/**
 * Get the complete client certificate chain in the same order as it was last supplied.
 *
 * <p>If the chain was last supplied by a call to
 * {@link #setClientKeyEntry(java.security.PrivateKey,java.security.cert.X509Certificate)}
 * with a non-null * certificate instance, a single-element array containing the certificate
 * will be * returned. If {@link #setClientKeyEntryWithCertificateChain(java.security.PrivateKey,java.security.cert.X509Certificate[])} was last called with a
 * non-empty array, this array will be returned in the same order as it was supplied.
 * Otherwise, {@code null} will be returned.
 *
 * @return X.509 client certificates
 */

@android.annotation.Nullable
public java.security.cert.X509Certificate[] getClientCertificateChain() { throw new RuntimeException("Stub!"); }

/**
 * Get KeyChain alias to use for client authentication.

 * @return This value may be {@code null}.
 */

@android.annotation.Nullable
public java.lang.String getClientKeyPairAlias() { throw new RuntimeException("Stub!"); }

/**
 * Get the client private key as supplied in {@link #setClientKeyEntryWithCertificateChain}, or
 * null if unset.
 */

@android.annotation.Nullable
public java.security.PrivateKey getClientPrivateKey() { throw new RuntimeException("Stub!"); }

/**
 * Get the decorated identity prefix.
 *
 * @return The decorated identity prefix

 * This value may be {@code null}.
 */

@android.annotation.Nullable
public java.lang.String getDecoratedIdentityPrefix() { throw new RuntimeException("Stub!"); }

/**
 * Get the domain_suffix_match value. See setDomSuffixMatch.
 * @return The domain value.
 */

public java.lang.String getDomainSuffixMatch() { throw new RuntimeException("Stub!"); }

/**
 * Get the eap method.
 * @return eap method configured
 */

public int getEapMethod() { throw new RuntimeException("Stub!"); }

/**
 * Get the identity
 * @return the identity
 */

public java.lang.String getIdentity() { throw new RuntimeException("Stub!"); }

/**
 * Get the minimum TLS version for TLS-based EAP methods.
 *
 * @return the TLS version

 * Value is {@link android.net.wifi.WifiEnterpriseConfig#TLS_V1_0}, {@link android.net.wifi.WifiEnterpriseConfig#TLS_V1_1}, {@link android.net.wifi.WifiEnterpriseConfig#TLS_V1_2}, or {@link android.net.wifi.WifiEnterpriseConfig#TLS_V1_3}
 */

public int getMinimumTlsVersion() { throw new RuntimeException("Stub!"); }

/**
 * Get the password.
 *
 * Returns locally set password value. For networks fetched from
 * framework, returns "*".
 */

public java.lang.String getPassword() { throw new RuntimeException("Stub!"); }

/**
 * Get the phase 2 authentication method.
 * @return a phase 2 method defined at {@link android.net.wifi.WifiEnterpriseConfig.Phase2 Phase2}
 * */

public int getPhase2Method() { throw new RuntimeException("Stub!"); }

/**
 * Get plmn (Public Land Mobile Network) for Passpoint credential; see {@link #setPlmn
 * (java.lang.String)} for more information
 * @return the plmn
 */

public java.lang.String getPlmn() { throw new RuntimeException("Stub!"); }

/**
 * Get realm for Passpoint credential; see {@link #setRealm(java.lang.String)} for more information
 * @return the realm
 */

public java.lang.String getRealm() { throw new RuntimeException("Stub!"); }

/**
 * Get subject match (deprecated)
 * @return the subject match string
 * @deprecated in favor of altSubjectMatch
 */

@Deprecated
public java.lang.String getSubjectMatch() { throw new RuntimeException("Stub!"); }

/**
 * Indicates whether or not this enterprise config has a CA certificate configured.
 */

public boolean hasCaCertificate() { throw new RuntimeException("Stub!"); }

/**
 * Utility method to determine whether the configuration's authentication method is SIM-based.
 *
 * @return true if the credential information requires SIM card for current authentication
 * method, otherwise it returns false.
 */

public boolean isAuthenticationSimBased() { throw new RuntimeException("Stub!"); }

/**
 * Determines whether an Enterprise configuration's EAP method requires a Root CA certification
 * to validate the authentication server i.e. PEAP, TLS, UNAUTH_TLS, or TTLS.
 * @return True if configuration requires a CA certification, false otherwise.
 */

public boolean isEapMethodServerCertUsed() { throw new RuntimeException("Stub!"); }

/**
 * Determines whether an Enterprise configuration enables server certificate validation.
 * <p>
 * The caller can determine, along with {@link #isEapMethodServerCertUsed()}, if an
 * Enterprise configuration enables server certificate validation, which is a mandatory
 * requirement for networks that use TLS based EAP methods. A configuration that does not
 * enable server certificate validation will be ignored and will not be considered for
 * network selection. A network suggestion with such a configuration will cause an
 * IllegalArgumentException to be thrown when suggested.
 * Server validation is achieved by the following:
 * - Either certificate or CA path is configured.
 * - Either alternative subject match or domain suffix match is set.
 * @return True for server certificate validation is enabled, false otherwise.
 * @throws java.lang.IllegalStateException on configuration which doesn't use server certificate.
 * @see #isEapMethodServerCertUsed()
 */

public boolean isServerCertValidationEnabled() { throw new RuntimeException("Stub!"); }

/**
 * Indicates whether or not Trust On First Use (TOFU) is enabled.
 *
 * @return Trust On First Use is enabled or not.
 */

public boolean isTrustOnFirstUseEnabled() { throw new RuntimeException("Stub!"); }

/**
 * Set alternate subject match. This is the substring to be matched against the
 * alternate subject of the authentication server certificate.
 *
 * Note: If no alternate subject is set for an Enterprise configuration, either by not calling
 * this API, or by calling it with null, or not setting domain suffix match using the
 * {@link #setDomainSuffixMatch(java.lang.String)}, then the server certificate validation is incomplete -
 * which means that the connection is not secure.
 *
 * @param altSubjectMatch substring to be matched, for example
 *                     DNS:server.example.com;EMAIL:server@example.com
 */

public void setAltSubjectMatch(java.lang.String altSubjectMatch) { throw new RuntimeException("Stub!"); }

/**
 * Set anonymous identity. This is used as the unencrypted identity with
 * certain EAP types
 * @param anonymousIdentity the anonymous identity
 */

public void setAnonymousIdentity(java.lang.String anonymousIdentity) { throw new RuntimeException("Stub!"); }

/**
 * Specify a X.509 certificate that identifies the server.
 *
 * <p>A default name is automatically assigned to the certificate and used
 * with this configuration. The framework takes care of installing the
 * certificate when the config is saved and removing the certificate when
 * the config is removed.
 *
 * Note: If no certificate is set for an Enterprise configuration, either by not calling this
 * API (or the {@link #setCaCertificates(java.security.cert.X509Certificate[])}, or by calling it with null, then
 * the server certificate validation is skipped - which means that the connection is not secure.
 *
 * @param cert X.509 CA certificate
 * This value may be {@code null}.
 * @throws java.lang.IllegalArgumentException if not a CA certificate
 */

public void setCaCertificate(@android.annotation.Nullable java.security.cert.X509Certificate cert) { throw new RuntimeException("Stub!"); }

/**
 * Specify a list of X.509 certificates that identifies the server. The validation
 * passes if the CA of server certificate matches one of the given certificates.
 
 * <p>Default names are automatically assigned to the certificates and used
 * with this configuration. The framework takes care of installing the
 * certificates when the config is saved and removing the certificates when
 * the config is removed.
 *
 * Note: If no certificates are set for an Enterprise configuration, either by not calling this
 * API (or the {@link #setCaCertificate(java.security.cert.X509Certificate)}, or by calling it with null, then the
 * server certificate validation is skipped - which means that the
 * connection is not secure.
 *
 * @param certs X.509 CA certificates
 * This value may be {@code null}.
 * @throws java.lang.IllegalArgumentException if any of the provided certificates is
 *     not a CA certificate, or if too many CA certificates are provided
 */

public void setCaCertificates(@android.annotation.Nullable java.security.cert.X509Certificate[] certs) { throw new RuntimeException("Stub!"); }

/**
 * Specify a private key and client certificate for client authorization.
 *
 * <p>A default name is automatically assigned to the key entry and used
 * with this configuration.  The framework takes care of installing the
 * key entry when the config is saved and removing the key entry when
 * the config is removed.
 
 * @param privateKey a PrivateKey instance for the end certificate.
 * @param clientCertificate an X509Certificate representing the end certificate.
 * @throws java.lang.IllegalArgumentException for an invalid key or certificate.
 */

public void setClientKeyEntry(java.security.PrivateKey privateKey, java.security.cert.X509Certificate clientCertificate) { throw new RuntimeException("Stub!"); }

/**
 * Specify a private key and client certificate chain for client authorization.
 *
 * <p>A default name is automatically assigned to the key entry and used
 * with this configuration.  The framework takes care of installing the
 * key entry when the config is saved and removing the key entry when
 * the config is removed.
 *
 * @param privateKey a PrivateKey instance for the end certificate.
 * @param clientCertificateChain an array of X509Certificate instances which starts with
 *         end certificate and continues with additional CA certificates necessary to
 *         link the end certificate with some root certificate known by the authenticator.
 * @throws java.lang.IllegalArgumentException for an invalid key or certificate.
 */

public void setClientKeyEntryWithCertificateChain(java.security.PrivateKey privateKey, java.security.cert.X509Certificate[] clientCertificateChain) { throw new RuntimeException("Stub!"); }

/**
 * Specify a key pair via KeyChain alias for client authentication.
 *
 * The alias should refer to a key pair in KeyChain that is allowed for WiFi authentication.
 *
 * @param alias key pair alias
 * This value cannot be {@code null}.
 * @see android.app.admin.DevicePolicyManager#grantKeyPairToWifiAuth(String)
 */

public void setClientKeyPairAlias(@android.annotation.NonNull java.lang.String alias) { throw new RuntimeException("Stub!"); }

/**
 * Set a prefix for a decorated identity as per RFC 7542.
 * This prefix must contain a list of realms (could be a list of 1) delimited by a '!'
 * character. e.g. homerealm.example.org! or proxyrealm.example.net!homerealm.example.org!
 * A prefix of "homerealm.example.org!" will generate a decorated identity that
 * looks like: homerealm.example.org!user@otherrealm.example.net
 * Calling with a null parameter will clear the decorated prefix.
 * Note: Caller must verify that the device supports this feature by calling
 * {@link android.net.wifi.WifiManager#isDecoratedIdentitySupported() WifiManager.isDecoratedIdentitySupported()}
 *
 * @param decoratedIdentityPrefix The prefix to add to the outer/anonymous identity

 * This value may be {@code null}.
 */

public void setDecoratedIdentityPrefix(@android.annotation.Nullable java.lang.String decoratedIdentityPrefix) { throw new RuntimeException("Stub!"); }

/**
 * Set the domain_suffix_match directive on wpa_supplicant. This is the parameter to use
 * for Hotspot 2.0 defined matching of AAA server certs per WFA HS2.0 spec, section 7.3.3.2,
 * second paragraph.
 *
 * <p>From wpa_supplicant documentation:
 * <p>Constraint for server domain name. If set, this FQDN is used as a suffix match requirement
 * for the AAAserver certificate in SubjectAltName dNSName element(s). If a matching dNSName is
 * found, this constraint is met.
 * <p>Suffix match here means that the host/domain name is compared one label at a time starting
 * from the top-level domain and all the labels in domain_suffix_match shall be included in the
 * certificate. The certificate may include additional sub-level labels in addition to the
 * required labels.
 * <p>More than one match string can be provided by using semicolons to separate the strings
 * (e.g., example.org;example.com). When multiple strings are specified, a match with any one of
 * the values is considered a sufficient match for the certificate, i.e., the conditions are
 * ORed ogether.
 * <p>For example, domain_suffix_match=example.com would match test.example.com but would not
 * match test-example.com.
 *
 * Note: If no domain suffix is set for an Enterprise configuration, either by not calling this
 * API, or by calling it with null, or not setting alternate subject match using the
 * {@link #setAltSubjectMatch(java.lang.String)}, then the server certificate
 * validation is incomplete - which means that the connection is not secure.
 *
 * @param domain The domain value
 */

public void setDomainSuffixMatch(java.lang.String domain) { throw new RuntimeException("Stub!"); }

/**
 * Set the EAP authentication method.
 * @param  eapMethod is one of {@link android.net.wifi.WifiEnterpriseConfig.Eap Eap}, except for {@link android.net.wifi.WifiEnterpriseConfig.Eap#NONE Eap.NONE}
 * @throws java.lang.IllegalArgumentException on an invalid eap method
 */

public void setEapMethod(int eapMethod) { throw new RuntimeException("Stub!"); }

/**
 * Set the identity
 * @param identity
 */

public void setIdentity(java.lang.String identity) { throw new RuntimeException("Stub!"); }

/**
 * Set the minimum TLS version for TLS-based EAP methods.
 *
 * {@link android.net.wifi.WifiManager#isTlsMinimumVersionSupported() WifiManager.isTlsMinimumVersionSupported()} indicates whether or not a minimum
 * TLS version can be set. If not supported, the minimum TLS version is always TLS v1.0.
 * <p>
 * {@link android.net.wifi.WifiManager#isTlsV13Supported() WifiManager.isTlsV13Supported()} indicates whether or not TLS v1.3 is supported.
 * If requested minimum is not supported, it will default to the maximum supported version.
 *
 * @param tlsVersion the TLS version
 * Value is {@link android.net.wifi.WifiEnterpriseConfig#TLS_V1_0}, {@link android.net.wifi.WifiEnterpriseConfig#TLS_V1_1}, {@link android.net.wifi.WifiEnterpriseConfig#TLS_V1_2}, or {@link android.net.wifi.WifiEnterpriseConfig#TLS_V1_3}
 * @throws java.lang.IllegalArgumentException if the TLS version is invalid.
 */

public void setMinimumTlsVersion(int tlsVersion) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

/**
 * Set the password.
 * @param password the password
 */

public void setPassword(java.lang.String password) { throw new RuntimeException("Stub!"); }

/**
 * Set Phase 2 authentication method. Sets the inner authentication method to be used in
 * phase 2 after setting up a secure channel
 * @param phase2Method is the inner authentication method and can be one of {@link android.net.wifi.WifiEnterpriseConfig.Phase2 Phase2}
 * @throws java.lang.IllegalArgumentException on an invalid phase2 method
 */

public void setPhase2Method(int phase2Method) { throw new RuntimeException("Stub!"); }

/**
 * Set plmn (Public Land Mobile Network) of the provider of Passpoint credential
 * @param plmn the plmn value derived from mcc (mobile country code) & mnc (mobile network code)
 */

public void setPlmn(java.lang.String plmn) { throw new RuntimeException("Stub!"); }

/**
 * Set realm for Passpoint credential; realm identifies a set of networks where your
 * Passpoint credential can be used
 * @param realm the realm
 */

public void setRealm(java.lang.String realm) { throw new RuntimeException("Stub!"); }

/**
 * Set subject match (deprecated). This is the substring to be matched against the subject of
 * the authentication server certificate.
 * @param subjectMatch substring to be matched
 * @deprecated in favor of altSubjectMatch
 */

@Deprecated
public void setSubjectMatch(java.lang.String subjectMatch) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.net.wifi.WifiEnterpriseConfig> CREATOR;
static { CREATOR = null; }

/**
 * Intent extra: data for WAPI AS certificates
 */

public static final java.lang.String EXTRA_WAPI_AS_CERTIFICATE_DATA = "android.net.wifi.extra.WAPI_AS_CERTIFICATE_DATA";

/**
 * Intent extra: name for WAPI AS certificates
 */

public static final java.lang.String EXTRA_WAPI_AS_CERTIFICATE_NAME = "android.net.wifi.extra.WAPI_AS_CERTIFICATE_NAME";

/**
 * Intent extra: data for WAPI USER certificates
 */

public static final java.lang.String EXTRA_WAPI_USER_CERTIFICATE_DATA = "android.net.wifi.extra.WAPI_USER_CERTIFICATE_DATA";

/**
 * Intent extra: name for WAPI USER certificates
 */

public static final java.lang.String EXTRA_WAPI_USER_CERTIFICATE_NAME = "android.net.wifi.extra.WAPI_USER_CERTIFICATE_NAME";

/** Constant definition for TLS v1.0 which is used in {@link #setMinimumTlsVersion(int)} */

public static final int TLS_V1_0 = 0; // 0x0

/** Constant definition for TLS v1.1 which is used in {@link #setMinimumTlsVersion(int)} */

public static final int TLS_V1_1 = 1; // 0x1

/** Constant definition for TLS v1.2 which is used in {@link #setMinimumTlsVersion(int)} */

public static final int TLS_V1_2 = 2; // 0x2

/** Constant definition for TLS v1.3 which is used in {@link #setMinimumTlsVersion(int)} */

public static final int TLS_V1_3 = 3; // 0x3

/** Key prefix for WAPI AS certificates. */

public static final java.lang.String WAPI_AS_CERTIFICATE = "WAPIAS_";

/** Key prefix for WAPI user certificates. */

public static final java.lang.String WAPI_USER_CERTIFICATE = "WAPIUSR_";
/** The Extensible Authentication Protocol method used */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Eap {

Eap() { throw new RuntimeException("Stub!"); }

/** EAP-Authentication and Key Agreement [RFC-4187] */

public static final int AKA = 5; // 0x5

/** EAP-Authentication and Key Agreement Prime [RFC-5448] */

public static final int AKA_PRIME = 6; // 0x6

/** No EAP method used. Represents an empty config */

public static final int NONE = -1; // 0xffffffff

/** Protected EAP */

public static final int PEAP = 0; // 0x0

/** EAP-Password */

public static final int PWD = 3; // 0x3

/** EAP-Subscriber Identity Module [RFC-4186] */

public static final int SIM = 4; // 0x4

/** EAP-Transport Layer Security */

public static final int TLS = 1; // 0x1

/** EAP-Tunneled Transport Layer Security */

public static final int TTLS = 2; // 0x2

/** Hotspot 2.0 r2 OSEN */

public static final int UNAUTH_TLS = 7; // 0x7

/** WAPI Certificate */

public static final int WAPI_CERT = 8; // 0x8
}

/** The inner authentication method used */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Phase2 {

Phase2() { throw new RuntimeException("Stub!"); }

/** EAP-Authentication and Key Agreement [RFC-4187] */

public static final int AKA = 6; // 0x6

/** EAP-Authentication and Key Agreement Prime [RFC-5448] */

public static final int AKA_PRIME = 7; // 0x7

/** Generic Token Card */

public static final int GTC = 4; // 0x4

/** Microsoft Challenge Handshake Authentication Protocol */

public static final int MSCHAP = 2; // 0x2

/** Microsoft Challenge Handshake Authentication Protocol v2 */

public static final int MSCHAPV2 = 3; // 0x3

public static final int NONE = 0; // 0x0

/** Password Authentication Protocol */

public static final int PAP = 1; // 0x1

/** EAP-Subscriber Identity Module [RFC-4186] */

public static final int SIM = 5; // 0x5
}

}

