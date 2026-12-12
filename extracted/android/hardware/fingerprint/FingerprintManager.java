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


package android.hardware.fingerprint;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class FingerprintManager {

@Deprecated
FingerprintManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public void authenticate(@android.annotation.Nullable android.hardware.fingerprint.FingerprintManager.CryptoObject crypto, @android.annotation.Nullable android.os.CancellationSignal cancel, int flags, @android.annotation.NonNull android.hardware.fingerprint.FingerprintManager.AuthenticationCallback callback, @android.annotation.Nullable android.os.Handler handler) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean hasEnrolledFingerprints() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isHardwareDetected() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int FINGERPRINT_ACQUIRED_GOOD = 0; // 0x0

@Deprecated public static final int FINGERPRINT_ACQUIRED_IMAGER_DIRTY = 3; // 0x3

@Deprecated public static final int FINGERPRINT_ACQUIRED_INSUFFICIENT = 2; // 0x2

@Deprecated public static final int FINGERPRINT_ACQUIRED_PARTIAL = 1; // 0x1

@Deprecated public static final int FINGERPRINT_ACQUIRED_TOO_FAST = 5; // 0x5

@Deprecated public static final int FINGERPRINT_ACQUIRED_TOO_SLOW = 4; // 0x4

@Deprecated public static final int FINGERPRINT_ERROR_CANCELED = 5; // 0x5

@Deprecated public static final int FINGERPRINT_ERROR_HW_NOT_PRESENT = 12; // 0xc

@Deprecated public static final int FINGERPRINT_ERROR_HW_UNAVAILABLE = 1; // 0x1

@Deprecated public static final int FINGERPRINT_ERROR_LOCKOUT = 7; // 0x7

@Deprecated public static final int FINGERPRINT_ERROR_LOCKOUT_PERMANENT = 9; // 0x9

@Deprecated public static final int FINGERPRINT_ERROR_NO_FINGERPRINTS = 11; // 0xb

@Deprecated public static final int FINGERPRINT_ERROR_NO_SPACE = 4; // 0x4

@Deprecated public static final int FINGERPRINT_ERROR_TIMEOUT = 3; // 0x3

@Deprecated public static final int FINGERPRINT_ERROR_UNABLE_TO_PROCESS = 2; // 0x2

@Deprecated public static final int FINGERPRINT_ERROR_USER_CANCELED = 10; // 0xa

@Deprecated public static final int FINGERPRINT_ERROR_VENDOR = 8; // 0x8
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public abstract static class AuthenticationCallback {

@Deprecated
public AuthenticationCallback() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onAuthenticationError(int errorCode, java.lang.CharSequence errString) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onAuthenticationFailed() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onAuthenticationHelp(int helpCode, java.lang.CharSequence helpString) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onAuthenticationSucceeded(android.hardware.fingerprint.FingerprintManager.AuthenticationResult result) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class AuthenticationResult {

@Deprecated
AuthenticationResult() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.hardware.fingerprint.FingerprintManager.CryptoObject getCryptoObject() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class CryptoObject {

@Deprecated
public CryptoObject(@android.annotation.NonNull java.security.Signature signature) { throw new RuntimeException("Stub!"); }

@Deprecated
public CryptoObject(@android.annotation.NonNull javax.crypto.Cipher cipher) { throw new RuntimeException("Stub!"); }

@Deprecated
public CryptoObject(@android.annotation.NonNull javax.crypto.Mac mac) { throw new RuntimeException("Stub!"); }

@Deprecated
public javax.crypto.Cipher getCipher() { throw new RuntimeException("Stub!"); }

@Deprecated
public javax.crypto.Mac getMac() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.security.Signature getSignature() { throw new RuntimeException("Stub!"); }
}

}

