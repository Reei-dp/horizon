/*
 * Copyright (C) 2020 The Android Open Source Project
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



package android.companion;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class CompanionDeviceService extends android.app.Service {

public CompanionDeviceService() { throw new RuntimeException("Stub!"); }

public final void attachSystemDataTransport(int associationId, @android.annotation.NonNull java.io.InputStream in, @android.annotation.NonNull java.io.OutputStream out) throws android.companion.DeviceNotAssociatedException { throw new RuntimeException("Stub!"); }

public final void detachSystemDataTransport(int associationId) throws android.companion.DeviceNotAssociatedException { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.os.IBinder onBind(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDeviceAppeared(@android.annotation.NonNull android.companion.AssociationInfo associationInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDeviceAppeared(@android.annotation.NonNull java.lang.String address) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDeviceDisappeared(@android.annotation.NonNull android.companion.AssociationInfo associationInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onDeviceDisappeared(@android.annotation.NonNull java.lang.String address) { throw new RuntimeException("Stub!"); }

public void onDevicePresenceEvent(@android.annotation.NonNull android.companion.DevicePresenceEvent event) { throw new RuntimeException("Stub!"); }

public static final java.lang.String SERVICE_INTERFACE = "android.companion.CompanionDeviceService";
}

