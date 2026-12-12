/*
 * Copyright (C) 2019 The Android Open Source Project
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

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class PlatformVpnProfile {

PlatformVpnProfile() { throw new RuntimeException("Stub!"); }

public final boolean areLocalRoutesExcluded() { throw new RuntimeException("Stub!"); }

public final int getType() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final java.lang.String getTypeString() { throw new RuntimeException("Stub!"); }

public final boolean isInternetValidationRequired() { throw new RuntimeException("Stub!"); }

public static final int TYPE_IKEV2_IPSEC_PSK = 7; // 0x7

public static final int TYPE_IKEV2_IPSEC_RSA = 8; // 0x8

public static final int TYPE_IKEV2_IPSEC_USER_PASS = 6; // 0x6
}

