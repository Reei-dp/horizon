/*
 * Copyright (C) 2017 The Android Open Source Project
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
/*
 * Copyright (c) 2015-2017, The Linux Foundation. All rights reserved.
 */
/*
 * Contributed by: Giesecke & Devrient GmbH.
 */


package android.se.omapi;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class SEService {

public SEService(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.se.omapi.SEService.OnConnectedListener listener) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.se.omapi.Reader[] getReaders() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.se.omapi.Reader getUiccReader(int slotNumber) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getVersion() { throw new RuntimeException("Stub!"); }

public boolean isConnected() { throw new RuntimeException("Stub!"); }

public void shutdown() { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_SECURE_ELEMENT_STATE_CHANGED = "android.se.omapi.action.SECURE_ELEMENT_STATE_CHANGED";

public static final java.lang.String EXTRA_READER_NAME = "android.se.omapi.extra.READER_NAME";

public static final java.lang.String EXTRA_READER_STATE = "android.se.omapi.extra.READER_STATE";
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnConnectedListener {

public void onConnected();
}

}

