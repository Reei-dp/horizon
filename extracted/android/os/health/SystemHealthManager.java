/*
 * Copyright (C) 2016 The Android Open Source Project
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


package android.os.health;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class SystemHealthManager {

SystemHealthManager() { throw new RuntimeException("Stub!"); }

public float getCpuHeadroom(@android.annotation.Nullable android.os.CpuHeadroomParams params) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.util.Pair<java.lang.Integer,java.lang.Integer> getCpuHeadroomCalculationWindowRange() { throw new RuntimeException("Stub!"); }

public long getCpuHeadroomMinIntervalMillis() { throw new RuntimeException("Stub!"); }

public float getGpuHeadroom(@android.annotation.Nullable android.os.GpuHeadroomParams params) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.util.Pair<java.lang.Integer,java.lang.Integer> getGpuHeadroomCalculationWindowRange() { throw new RuntimeException("Stub!"); }

public long getGpuHeadroomMinIntervalMillis() { throw new RuntimeException("Stub!"); }

public int getMaxCpuHeadroomTidsSize() { throw new RuntimeException("Stub!"); }

public void getPowerMonitorReadings(@android.annotation.NonNull java.util.List<android.os.PowerMonitor> powerMonitors, @android.annotation.Nullable java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.os.PowerMonitorReadings,java.lang.RuntimeException> onResult) { throw new RuntimeException("Stub!"); }

public void getSupportedPowerMonitors(@android.annotation.Nullable java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<java.util.List<android.os.PowerMonitor>> onResult) { throw new RuntimeException("Stub!"); }

public android.os.health.HealthStats takeMyUidSnapshot() { throw new RuntimeException("Stub!"); }

public android.os.health.HealthStats takeUidSnapshot(int uid) { throw new RuntimeException("Stub!"); }

public android.os.health.HealthStats[] takeUidSnapshots(int[] uids) { throw new RuntimeException("Stub!"); }
}

