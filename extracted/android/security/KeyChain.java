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

package android.security;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class KeyChain {

public KeyChain() { throw new RuntimeException("Stub!"); }

public static void choosePrivateKeyAlias(@android.annotation.NonNull android.app.Activity activity, @android.annotation.NonNull android.security.KeyChainAliasCallback response, @android.annotation.Nullable java.lang.String[] keyTypes, @android.annotation.Nullable java.security.Principal[] issuers, @android.annotation.Nullable android.net.Uri uri, @android.annotation.Nullable java.lang.String alias) { throw new RuntimeException("Stub!"); }

public static void choosePrivateKeyAlias(@android.annotation.NonNull android.app.Activity activity, @android.annotation.NonNull android.security.KeyChainAliasCallback response, @android.annotation.Nullable java.lang.String[] keyTypes, @android.annotation.Nullable java.security.Principal[] issuers, @android.annotation.Nullable java.lang.String host, int port, @android.annotation.Nullable java.lang.String alias) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.Intent createInstallIntent() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.Intent createManageCredentialsIntent(@android.annotation.NonNull android.security.AppUriAuthenticationPolicy policy) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public static java.security.cert.X509Certificate[] getCertificateChain(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull java.lang.String alias) throws java.lang.InterruptedException, android.security.KeyChainException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.security.AppUriAuthenticationPolicy getCredentialManagementAppPolicy(@android.annotation.NonNull android.content.Context context) throws java.lang.SecurityException { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public static java.security.PrivateKey getPrivateKey(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull java.lang.String alias) throws java.lang.InterruptedException, android.security.KeyChainException { throw new RuntimeException("Stub!"); }

@Deprecated
public static boolean isBoundKeyAlgorithm(@android.annotation.NonNull java.lang.String algorithm) { throw new RuntimeException("Stub!"); }

public static boolean isCredentialManagementApp(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

public static boolean isKeyAlgorithmSupported(@android.annotation.NonNull java.lang.String algorithm) { throw new RuntimeException("Stub!"); }

public static boolean removeCredentialManagementApp(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_KEYCHAIN_CHANGED = "android.security.action.KEYCHAIN_CHANGED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_KEY_ACCESS_CHANGED = "android.security.action.KEY_ACCESS_CHANGED";

@Deprecated @android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_STORAGE_CHANGED = "android.security.STORAGE_CHANGED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_TRUST_STORE_CHANGED = "android.security.action.TRUST_STORE_CHANGED";

public static final java.lang.String EXTRA_CERTIFICATE = "CERT";

public static final java.lang.String EXTRA_KEY_ACCESSIBLE = "android.security.extra.KEY_ACCESSIBLE";

public static final java.lang.String EXTRA_KEY_ALIAS = "android.security.extra.KEY_ALIAS";

public static final java.lang.String EXTRA_NAME = "name";

public static final java.lang.String EXTRA_PKCS12 = "PKCS12";

public static final java.lang.String KEY_ALIAS_SELECTION_DENIED = "android:alias-selection-denied";
}

