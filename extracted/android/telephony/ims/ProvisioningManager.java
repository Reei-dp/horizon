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
public class ProvisioningManager {

ProvisioningManager() { throw new RuntimeException("Stub!"); }

public boolean getProvisioningStatusForCapability(int capability, int tech) { throw new RuntimeException("Stub!"); }

public boolean getRcsProvisioningStatusForCapability(int capability, int tech) { throw new RuntimeException("Stub!"); }

public boolean isProvisioningRequiredForCapability(int capability, int tech) { throw new RuntimeException("Stub!"); }

public boolean isRcsProvisioningRequiredForCapability(int capability, int tech) { throw new RuntimeException("Stub!"); }

public void registerFeatureProvisioningChangedCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.telephony.ims.ProvisioningManager.FeatureProvisioningCallback callback) throws android.telephony.ims.ImsException { throw new RuntimeException("Stub!"); }

public void setProvisioningStatusForCapability(int capability, int tech, boolean isProvisioned) { throw new RuntimeException("Stub!"); }

public void setRcsProvisioningStatusForCapability(int capability, int tech, boolean isProvisioned) { throw new RuntimeException("Stub!"); }

public void unregisterFeatureProvisioningChangedCallback(@android.annotation.NonNull android.telephony.ims.ProvisioningManager.FeatureProvisioningCallback callback) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class FeatureProvisioningCallback {

public FeatureProvisioningCallback() { throw new RuntimeException("Stub!"); }

public abstract void onFeatureProvisioningChanged(int capability, int tech, boolean isProvisioned);

public abstract void onRcsFeatureProvisioningChanged(int capability, int tech, boolean isProvisioned);
}

}

