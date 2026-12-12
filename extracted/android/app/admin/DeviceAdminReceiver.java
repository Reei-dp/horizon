/*
 * Copyright (C) 2010 The Android Open Source Project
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
public class DeviceAdminReceiver extends android.content.BroadcastReceiver {

public DeviceAdminReceiver() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.admin.DevicePolicyManager getManager(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.ComponentName getWho(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

public void onBugreportFailed(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, int failureCode) { throw new RuntimeException("Stub!"); }

public void onBugreportShared(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull java.lang.String bugreportHash) { throw new RuntimeException("Stub!"); }

public void onBugreportSharingDeclined(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String onChoosePrivateKeyAlias(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, int uid, @android.annotation.Nullable android.net.Uri uri, @android.annotation.Nullable java.lang.String alias) { throw new RuntimeException("Stub!"); }

public void onComplianceAcknowledgementRequired(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence onDisableRequested(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onDisabled(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onEnabled(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onLockTaskModeEntering(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull java.lang.String pkg) { throw new RuntimeException("Stub!"); }

public void onLockTaskModeExiting(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onNetworkLogsAvailable(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, long batchToken, int networkLogsCount) { throw new RuntimeException("Stub!"); }

public void onOperationSafetyStateChanged(@android.annotation.NonNull android.content.Context context, int reason, boolean isSafe) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPasswordChanged(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onPasswordChanged(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPasswordExpiring(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onPasswordExpiring(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPasswordFailed(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onPasswordFailed(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onPasswordSucceeded(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onPasswordSucceeded(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void onProfileProvisioningComplete(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onReadyForUserInitialization(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onReceive(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onSecurityLogsAvailable(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onSystemUpdatePending(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, long receivedTime) { throw new RuntimeException("Stub!"); }

public void onTransferAffiliatedProfileOwnershipComplete(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public void onTransferOwnershipComplete(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.os.PersistableBundle bundle) { throw new RuntimeException("Stub!"); }

public void onUserAdded(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle addedUser) { throw new RuntimeException("Stub!"); }

public void onUserRemoved(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle removedUser) { throw new RuntimeException("Stub!"); }

public void onUserStarted(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle startedUser) { throw new RuntimeException("Stub!"); }

public void onUserStopped(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle stoppedUser) { throw new RuntimeException("Stub!"); }

public void onUserSwitched(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle switchedUser) { throw new RuntimeException("Stub!"); }

public static final java.lang.String ACTION_CHOOSE_PRIVATE_KEY_ALIAS = "android.app.action.CHOOSE_PRIVATE_KEY_ALIAS";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_DEVICE_ADMIN_DISABLED = "android.app.action.DEVICE_ADMIN_DISABLED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_DEVICE_ADMIN_DISABLE_REQUESTED = "android.app.action.DEVICE_ADMIN_DISABLE_REQUESTED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_DEVICE_ADMIN_ENABLED = "android.app.action.DEVICE_ADMIN_ENABLED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_LOCK_TASK_ENTERING = "android.app.action.LOCK_TASK_ENTERING";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_LOCK_TASK_EXITING = "android.app.action.LOCK_TASK_EXITING";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_NETWORK_LOGS_AVAILABLE = "android.app.action.NETWORK_LOGS_AVAILABLE";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_PASSWORD_CHANGED = "android.app.action.ACTION_PASSWORD_CHANGED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_PASSWORD_EXPIRING = "android.app.action.ACTION_PASSWORD_EXPIRING";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_PASSWORD_FAILED = "android.app.action.ACTION_PASSWORD_FAILED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_PASSWORD_SUCCEEDED = "android.app.action.ACTION_PASSWORD_SUCCEEDED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_PROFILE_PROVISIONING_COMPLETE = "android.app.action.PROFILE_PROVISIONING_COMPLETE";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_SECURITY_LOGS_AVAILABLE = "android.app.action.SECURITY_LOGS_AVAILABLE";

public static final int BUGREPORT_FAILURE_FAILED_COMPLETING = 0; // 0x0

public static final int BUGREPORT_FAILURE_FILE_NO_LONGER_AVAILABLE = 1; // 0x1

public static final java.lang.String DEVICE_ADMIN_META_DATA = "android.app.device_admin";

public static final java.lang.String EXTRA_DISABLE_WARNING = "android.app.extra.DISABLE_WARNING";

public static final java.lang.String EXTRA_LOCK_TASK_PACKAGE = "android.app.extra.LOCK_TASK_PACKAGE";

public static final java.lang.String EXTRA_TRANSFER_OWNERSHIP_ADMIN_EXTRAS_BUNDLE = "android.app.extra.TRANSFER_OWNERSHIP_ADMIN_EXTRAS_BUNDLE";
}

