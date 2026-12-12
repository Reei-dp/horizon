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


package android.window;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class SurfaceSyncGroup {

public SurfaceSyncGroup(@android.annotation.NonNull java.lang.String name) { throw new RuntimeException("Stub!"); }

public boolean add(@android.annotation.Nullable android.view.AttachedSurfaceControl attachedSurfaceControl, @android.annotation.Nullable java.lang.Runnable runnable) { throw new RuntimeException("Stub!"); }

public boolean add(@android.annotation.NonNull android.view.SurfaceControlViewHost.SurfacePackage surfacePackage, @android.annotation.Nullable java.lang.Runnable runnable) { throw new RuntimeException("Stub!"); }

public void addTransaction(@android.annotation.NonNull android.view.SurfaceControl.Transaction transaction) { throw new RuntimeException("Stub!"); }

public void markSyncReady() { throw new RuntimeException("Stub!"); }
}

