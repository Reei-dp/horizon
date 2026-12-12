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
 * limitations under the License.
 */


package android.telephony.ims;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ImsMmTelManager implements android.telephony.ims.RegistrationManager {

ImsMmTelManager() { throw new RuntimeException("Stub!"); }

public void getRegistrationState(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<java.lang.Integer> stateCallback) { throw new RuntimeException("Stub!"); }

public void getRegistrationTransportType(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<java.lang.Integer> transportTypeCallback) { throw new RuntimeException("Stub!"); }

public int getVoWiFiModeSetting() { throw new RuntimeException("Stub!"); }

public boolean isAdvancedCallingSettingEnabled() { throw new RuntimeException("Stub!"); }

public boolean isCrossSimCallingEnabled() throws android.telephony.ims.ImsException { throw new RuntimeException("Stub!"); }

public boolean isTtyOverVolteEnabled() { throw new RuntimeException("Stub!"); }

public boolean isVoWiFiRoamingSettingEnabled() { throw new RuntimeException("Stub!"); }

public boolean isVoWiFiSettingEnabled() { throw new RuntimeException("Stub!"); }

public boolean isVtSettingEnabled() { throw new RuntimeException("Stub!"); }

public void registerImsRegistrationCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.telephony.ims.RegistrationManager.RegistrationCallback c) throws android.telephony.ims.ImsException { throw new RuntimeException("Stub!"); }

public void registerImsStateCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.telephony.ims.ImsStateCallback callback) throws android.telephony.ims.ImsException { throw new RuntimeException("Stub!"); }

public void registerMmTelCapabilityCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.telephony.ims.ImsMmTelManager.CapabilityCallback c) throws android.telephony.ims.ImsException { throw new RuntimeException("Stub!"); }

public void unregisterImsRegistrationCallback(@android.annotation.NonNull android.telephony.ims.RegistrationManager.RegistrationCallback c) { throw new RuntimeException("Stub!"); }

public void unregisterImsStateCallback(@android.annotation.NonNull android.telephony.ims.ImsStateCallback callback) { throw new RuntimeException("Stub!"); }

public void unregisterMmTelCapabilityCallback(@android.annotation.NonNull android.telephony.ims.ImsMmTelManager.CapabilityCallback c) { throw new RuntimeException("Stub!"); }

public static final int WIFI_MODE_CELLULAR_PREFERRED = 1; // 0x1

public static final int WIFI_MODE_WIFI_ONLY = 0; // 0x0

public static final int WIFI_MODE_WIFI_PREFERRED = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class CapabilityCallback {

public CapabilityCallback() { throw new RuntimeException("Stub!"); }

public void onCapabilitiesStatusChanged(@android.annotation.NonNull android.telephony.ims.feature.MmTelFeature.MmTelCapabilities capabilities) { throw new RuntimeException("Stub!"); }
}

}

