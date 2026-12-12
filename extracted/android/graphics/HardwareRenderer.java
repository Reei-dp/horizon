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


package android.graphics;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class HardwareRenderer {

public HardwareRenderer() { throw new RuntimeException("Stub!"); }

public void clearContent() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.HardwareRenderer.FrameRenderRequest createRenderRequest() { throw new RuntimeException("Stub!"); }

public void destroy() { throw new RuntimeException("Stub!"); }

public static boolean isDrawingEnabled() { throw new RuntimeException("Stub!"); }

public boolean isOpaque() { throw new RuntimeException("Stub!"); }

public void notifyFramePending() { throw new RuntimeException("Stub!"); }

public void setContentRoot(@android.annotation.Nullable android.graphics.RenderNode content) { throw new RuntimeException("Stub!"); }

public static void setDrawingEnabled(boolean drawingEnabled) { throw new RuntimeException("Stub!"); }

public void setLightSourceAlpha(float ambientShadowAlpha, float spotShadowAlpha) { throw new RuntimeException("Stub!"); }

public void setLightSourceGeometry(float lightX, float lightY, float lightZ, float lightRadius) { throw new RuntimeException("Stub!"); }

public void setName(@android.annotation.NonNull java.lang.String name) { throw new RuntimeException("Stub!"); }

public void setOpaque(boolean opaque) { throw new RuntimeException("Stub!"); }

public void setSurface(@android.annotation.Nullable android.view.Surface surface) { throw new RuntimeException("Stub!"); }

public void start() { throw new RuntimeException("Stub!"); }

public void stop() { throw new RuntimeException("Stub!"); }

public static final int SYNC_CONTEXT_IS_STOPPED = 4; // 0x4

public static final int SYNC_FRAME_DROPPED = 8; // 0x8

public static final int SYNC_LOST_SURFACE_REWARD_IF_FOUND = 2; // 0x2

public static final int SYNC_OK = 0; // 0x0

public static final int SYNC_REDRAW_REQUESTED = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class FrameRenderRequest {

FrameRenderRequest() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.HardwareRenderer.FrameRenderRequest setFrameCommitCallback(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.lang.Runnable frameCommitCallback) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.HardwareRenderer.FrameRenderRequest setVsyncTime(long vsyncTime) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.HardwareRenderer.FrameRenderRequest setWaitForPresent(boolean shouldWait) { throw new RuntimeException("Stub!"); }

public int syncAndDraw() { throw new RuntimeException("Stub!"); }
}

}

