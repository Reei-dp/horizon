/*
 * Copyright 2020 The Android Open Source Project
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


package android.service.quickaccesswallet;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class QuickAccessWalletService extends android.app.Service {

public QuickAccessWalletService() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.PendingIntent getGestureTargetActivityPendingIntent() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.app.PendingIntent getTargetActivityPendingIntent() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.IBinder onBind(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public abstract void onWalletCardSelected(@android.annotation.NonNull android.service.quickaccesswallet.SelectWalletCardRequest request);

public abstract void onWalletCardsRequested(@android.annotation.NonNull android.service.quickaccesswallet.GetWalletCardsRequest request, @android.annotation.NonNull android.service.quickaccesswallet.GetWalletCardsCallback callback);

public abstract void onWalletDismissed();

public final void sendWalletServiceEvent(@android.annotation.NonNull android.service.quickaccesswallet.WalletServiceEvent serviceEvent) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_VIEW_WALLET = "android.service.quickaccesswallet.action.VIEW_WALLET";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_VIEW_WALLET_SETTINGS = "android.service.quickaccesswallet.action.VIEW_WALLET_SETTINGS";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.SERVICE_ACTION) public static final java.lang.String SERVICE_INTERFACE = "android.service.quickaccesswallet.QuickAccessWalletService";

public static final java.lang.String SERVICE_META_DATA = "android.quickaccesswallet";
}

