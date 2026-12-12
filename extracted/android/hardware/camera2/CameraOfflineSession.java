/*
 * Copyright 2019 The Android Open Source Project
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


package android.hardware.camera2;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class CameraOfflineSession extends android.hardware.camera2.CameraCaptureSession {

public CameraOfflineSession() { throw new RuntimeException("Stub!"); }

public abstract void close();
@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract static class CameraOfflineSessionCallback {

public CameraOfflineSessionCallback() { throw new RuntimeException("Stub!"); }

public abstract void onClosed(@android.annotation.NonNull android.hardware.camera2.CameraOfflineSession session);

public abstract void onError(@android.annotation.NonNull android.hardware.camera2.CameraOfflineSession session, int status);

public abstract void onIdle(@android.annotation.NonNull android.hardware.camera2.CameraOfflineSession session);

public abstract void onReady(@android.annotation.NonNull android.hardware.camera2.CameraOfflineSession session);

public abstract void onSwitchFailed(@android.annotation.NonNull android.hardware.camera2.CameraOfflineSession session);

public static final int STATUS_INTERNAL_ERROR = 0; // 0x0
}

}

