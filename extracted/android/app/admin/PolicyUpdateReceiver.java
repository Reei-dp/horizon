/*
 * Copyright (C) 2022 The Android Open Source Project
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


package android.app.admin;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class PolicyUpdateReceiver extends android.content.BroadcastReceiver {

public PolicyUpdateReceiver() { throw new RuntimeException("Stub!"); }

public void onPolicyChanged(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull java.lang.String policyIdentifier, @android.annotation.NonNull android.os.Bundle additionalPolicyParams, @android.annotation.NonNull android.app.admin.TargetUser targetUser, @android.annotation.NonNull android.app.admin.PolicyUpdateResult policyUpdateResult) { throw new RuntimeException("Stub!"); }

public void onPolicySetResult(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull java.lang.String policyIdentifier, @android.annotation.NonNull android.os.Bundle additionalPolicyParams, @android.annotation.NonNull android.app.admin.TargetUser targetUser, @android.annotation.NonNull android.app.admin.PolicyUpdateResult policyUpdateResult) { throw new RuntimeException("Stub!"); }

public final void onReceive(android.content.Context context, android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_DEVICE_POLICY_CHANGED = "android.app.admin.action.DEVICE_POLICY_CHANGED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_DEVICE_POLICY_SET_RESULT = "android.app.admin.action.DEVICE_POLICY_SET_RESULT";

public static final java.lang.String EXTRA_ACCOUNT_TYPE = "android.app.admin.extra.ACCOUNT_TYPE";

public static final java.lang.String EXTRA_INTENT_FILTER = "android.app.admin.extra.INTENT_FILTER";

public static final java.lang.String EXTRA_PACKAGE_NAME = "android.app.admin.extra.PACKAGE_NAME";

public static final java.lang.String EXTRA_PERMISSION_NAME = "android.app.admin.extra.PERMISSION_NAME";
}

