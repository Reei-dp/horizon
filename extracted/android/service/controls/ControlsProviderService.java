/*
 * Copyright (C) 2019 The Android Open Source Project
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

package android.service.controls;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class ControlsProviderService extends android.app.Service {

public ControlsProviderService() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public abstract java.util.concurrent.Flow.Publisher<android.service.controls.Control> createPublisherFor(@android.annotation.NonNull java.util.List<java.lang.String> controlIds);

@android.annotation.NonNull
public abstract java.util.concurrent.Flow.Publisher<android.service.controls.Control> createPublisherForAllAvailable();

@android.annotation.Nullable
public java.util.concurrent.Flow.Publisher<android.service.controls.Control> createPublisherForSuggested() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final android.os.IBinder onBind(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public final boolean onUnbind(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public abstract void performControlAction(@android.annotation.NonNull java.lang.String controlId, @android.annotation.NonNull android.service.controls.actions.ControlAction action, @android.annotation.NonNull java.util.function.Consumer<java.lang.Integer> consumer);

public static void requestAddControl(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.ComponentName componentName, @android.annotation.NonNull android.service.controls.Control control) { throw new RuntimeException("Stub!"); }

public static final int CONTROLS_SURFACE_ACTIVITY_PANEL = 0; // 0x0

public static final int CONTROLS_SURFACE_DREAM = 1; // 0x1

public static final java.lang.String EXTRA_CONTROLS_SURFACE = "android.service.controls.extra.CONTROLS_SURFACE";

public static final java.lang.String EXTRA_LOCKSCREEN_ALLOW_TRIVIAL_CONTROLS = "android.service.controls.extra.LOCKSCREEN_ALLOW_TRIVIAL_CONTROLS";

public static final java.lang.String META_DATA_PANEL_ACTIVITY = "android.service.controls.META_DATA_PANEL_ACTIVITY";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.SERVICE_ACTION) public static final java.lang.String SERVICE_CONTROLS = "android.service.controls.ControlsProviderService";

@android.annotation.NonNull public static final java.lang.String TAG = "ControlsProviderService";
}

