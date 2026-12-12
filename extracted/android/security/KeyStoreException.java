/*
 * Copyright (C) 2015 The Android Open Source Project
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
public class KeyStoreException extends java.lang.Exception {

KeyStoreException() { throw new RuntimeException("Stub!"); }

public int getNumericErrorCode() { throw new RuntimeException("Stub!"); }

public int getRetryPolicy() { throw new RuntimeException("Stub!"); }

public boolean isSystemError() { throw new RuntimeException("Stub!"); }

public boolean isTransientFailure() { throw new RuntimeException("Stub!"); }

public boolean requiresUserAuthentication() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public static final int ERROR_ATTESTATION_CHALLENGE_TOO_LARGE = 9; // 0x9

public static final int ERROR_ATTESTATION_KEYS_UNAVAILABLE = 16; // 0x10

public static final int ERROR_ID_ATTESTATION_FAILURE = 8; // 0x8

public static final int ERROR_INCORRECT_USAGE = 13; // 0xd

public static final int ERROR_INTERNAL_SYSTEM_ERROR = 4; // 0x4

public static final int ERROR_KEYMINT_FAILURE = 10; // 0xa

public static final int ERROR_KEYSTORE_FAILURE = 11; // 0xb

public static final int ERROR_KEYSTORE_UNINITIALIZED = 3; // 0x3

public static final int ERROR_KEY_CORRUPTED = 7; // 0x7

public static final int ERROR_KEY_DOES_NOT_EXIST = 6; // 0x6

public static final int ERROR_KEY_NOT_TEMPORALLY_VALID = 14; // 0xe

public static final int ERROR_KEY_OPERATION_EXPIRED = 15; // 0xf

public static final int ERROR_OTHER = 1; // 0x1

public static final int ERROR_PERMISSION_DENIED = 5; // 0x5

public static final int ERROR_UNIMPLEMENTED = 12; // 0xc

public static final int ERROR_USER_AUTHENTICATION_REQUIRED = 2; // 0x2

public static final int RETRY_AFTER_NEXT_REBOOT = 4; // 0x4

public static final int RETRY_NEVER = 1; // 0x1

public static final int RETRY_WHEN_CONNECTIVITY_AVAILABLE = 3; // 0x3

public static final int RETRY_WITH_EXPONENTIAL_BACKOFF = 2; // 0x2
}

