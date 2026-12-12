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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class BroadcastOptions {

BroadcastOptions() { throw new RuntimeException("Stub!"); }

public void clearDeferralPolicy() { throw new RuntimeException("Stub!"); }

public void clearDeliveryGroupMatchingKey() { throw new RuntimeException("Stub!"); }

public void clearDeliveryGroupPolicy() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.app.BroadcastOptions fromBundle(@android.annotation.NonNull android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public int getDeferralPolicy() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getDeliveryGroupMatchingKey() { throw new RuntimeException("Stub!"); }

public int getDeliveryGroupPolicy() { throw new RuntimeException("Stub!"); }

public boolean isShareIdentityEnabled() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.app.BroadcastOptions makeBasic() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.BroadcastOptions setDeferralPolicy(int deferralPolicy) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.BroadcastOptions setDeliveryGroupMatchingKey(@android.annotation.NonNull java.lang.String namespace, @android.annotation.NonNull java.lang.String key) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.BroadcastOptions setDeliveryGroupPolicy(int policy) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.BroadcastOptions setShareIdentityEnabled(boolean shareIdentityEnabled) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle toBundle() { throw new RuntimeException("Stub!"); }

public static final int DEFERRAL_POLICY_DEFAULT = 0; // 0x0

public static final int DEFERRAL_POLICY_NONE = 1; // 0x1

public static final int DEFERRAL_POLICY_UNTIL_ACTIVE = 2; // 0x2

public static final int DELIVERY_GROUP_POLICY_ALL = 0; // 0x0

public static final int DELIVERY_GROUP_POLICY_MOST_RECENT = 1; // 0x1
}

