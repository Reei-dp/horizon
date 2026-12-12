/*
 * Copyright (C) 2018 The Android Open Source Project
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
 * limitations under the License
 */


package android.telecom;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class CallRedirectionService extends android.app.Service {

public CallRedirectionService() { throw new RuntimeException("Stub!"); }

public final void cancelCall() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.os.IBinder onBind(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public abstract void onPlaceCall(@android.annotation.NonNull android.net.Uri handle, @android.annotation.NonNull android.telecom.PhoneAccountHandle initialPhoneAccount, boolean allowInteractiveResponse);

public void onRedirectionTimeout() { throw new RuntimeException("Stub!"); }

public final boolean onUnbind(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public final void placeCallUnmodified() { throw new RuntimeException("Stub!"); }

public final void redirectCall(@android.annotation.NonNull android.net.Uri gatewayUri, @android.annotation.NonNull android.telecom.PhoneAccountHandle targetPhoneAccount, boolean confirmFirst) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.SERVICE_ACTION) public static final java.lang.String SERVICE_INTERFACE = "android.telecom.CallRedirectionService";
}

