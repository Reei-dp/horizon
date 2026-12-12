/*
 * Copyright (C) 2008 The Android Open Source Project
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


package android.hardware;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class Camera {

@Deprecated
Camera() { throw new RuntimeException("Stub!"); }

@Deprecated
public final void addCallbackBuffer(byte[] callbackBuffer) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void autoFocus(android.hardware.Camera.AutoFocusCallback cb) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void cancelAutoFocus() { throw new RuntimeException("Stub!"); }

@Deprecated
public final boolean enableShutterSound(boolean enabled) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void finalize() { throw new RuntimeException("Stub!"); }

@Deprecated
public static void getCameraInfo(int cameraId, android.hardware.Camera.CameraInfo cameraInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public static int getNumberOfCameras() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.hardware.Camera.Parameters getParameters() { throw new RuntimeException("Stub!"); }

@Deprecated
public final native void lock();

@Deprecated
public static android.hardware.Camera open() { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.hardware.Camera open(int cameraId) { throw new RuntimeException("Stub!"); }

@Deprecated
public final native void reconnect() throws java.io.IOException;

@Deprecated
public final void release() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setAutoFocusMoveCallback(android.hardware.Camera.AutoFocusMoveCallback cb) { throw new RuntimeException("Stub!"); }

@Deprecated
public final native void setDisplayOrientation(int degrees);

@Deprecated
public final void setErrorCallback(android.hardware.Camera.ErrorCallback cb) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setFaceDetectionListener(android.hardware.Camera.FaceDetectionListener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setOneShotPreviewCallback(android.hardware.Camera.PreviewCallback cb) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setParameters(android.hardware.Camera.Parameters params) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setPreviewCallback(android.hardware.Camera.PreviewCallback cb) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setPreviewCallbackWithBuffer(android.hardware.Camera.PreviewCallback cb) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void setPreviewDisplay(android.view.SurfaceHolder holder) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@Deprecated
public final native void setPreviewTexture(android.graphics.SurfaceTexture surfaceTexture) throws java.io.IOException;

@Deprecated
public final void setZoomChangeListener(android.hardware.Camera.OnZoomChangeListener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void startFaceDetection() { throw new RuntimeException("Stub!"); }

@Deprecated
public final native void startPreview();

@Deprecated
public final native void startSmoothZoom(int value);

@Deprecated
public final void stopFaceDetection() { throw new RuntimeException("Stub!"); }

@Deprecated
public final void stopPreview() { throw new RuntimeException("Stub!"); }

@Deprecated
public final native void stopSmoothZoom();

@Deprecated
public final void takePicture(android.hardware.Camera.ShutterCallback shutter, android.hardware.Camera.PictureCallback raw, android.hardware.Camera.PictureCallback jpeg) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void takePicture(android.hardware.Camera.ShutterCallback shutter, android.hardware.Camera.PictureCallback raw, android.hardware.Camera.PictureCallback postview, android.hardware.Camera.PictureCallback jpeg) { throw new RuntimeException("Stub!"); }

@Deprecated
public final native void unlock();

@Deprecated @android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_NEW_PICTURE = "android.hardware.action.NEW_PICTURE";

@Deprecated @android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_NEW_VIDEO = "android.hardware.action.NEW_VIDEO";

@Deprecated public static final int CAMERA_ERROR_EVICTED = 2; // 0x2

@Deprecated public static final int CAMERA_ERROR_SERVER_DIED = 100; // 0x64

@Deprecated public static final int CAMERA_ERROR_UNKNOWN = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Area {

@Deprecated
public Area(android.graphics.Rect rect, int weight) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@Deprecated public android.graphics.Rect rect;

@Deprecated public int weight;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface AutoFocusCallback {

@Deprecated
public void onAutoFocus(boolean success, android.hardware.Camera camera);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface AutoFocusMoveCallback {

@Deprecated
public void onAutoFocusMoving(boolean start, android.hardware.Camera camera);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class CameraInfo {

@Deprecated
public CameraInfo() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int CAMERA_FACING_BACK = 0; // 0x0

@Deprecated public static final int CAMERA_FACING_FRONT = 1; // 0x1

@Deprecated public boolean canDisableShutterSound;

@Deprecated public int facing;

@Deprecated public int orientation;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface ErrorCallback {

@Deprecated
public void onError(int error, android.hardware.Camera camera);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Face {

@Deprecated
public Face() { throw new RuntimeException("Stub!"); }

@Deprecated public int id = -1; // 0xffffffff

@Deprecated public android.graphics.Point leftEye;

@Deprecated public android.graphics.Point mouth;

@Deprecated public android.graphics.Rect rect;

@Deprecated public android.graphics.Point rightEye;

@Deprecated public int score;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface FaceDetectionListener {

@Deprecated
public void onFaceDetection(android.hardware.Camera.Face[] faces, android.hardware.Camera camera);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnZoomChangeListener {

@Deprecated
public void onZoomChange(int zoomValue, boolean stopped, android.hardware.Camera camera);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class Parameters {

@Deprecated
Parameters() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String flatten() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String get(java.lang.String key) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getAntibanding() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getAutoExposureLock() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getAutoWhiteBalanceLock() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getColorEffect() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getExposureCompensation() { throw new RuntimeException("Stub!"); }

@Deprecated
public float getExposureCompensationStep() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getFlashMode() { throw new RuntimeException("Stub!"); }

@Deprecated
public float getFocalLength() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.hardware.Camera.Area> getFocusAreas() { throw new RuntimeException("Stub!"); }

@Deprecated
public void getFocusDistances(float[] output) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getFocusMode() { throw new RuntimeException("Stub!"); }

@Deprecated
public float getHorizontalViewAngle() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getInt(java.lang.String key) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getJpegQuality() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getJpegThumbnailQuality() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.hardware.Camera.Size getJpegThumbnailSize() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMaxExposureCompensation() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMaxNumDetectedFaces() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMaxNumFocusAreas() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMaxNumMeteringAreas() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMaxZoom() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.hardware.Camera.Area> getMeteringAreas() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getMinExposureCompensation() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getPictureFormat() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.hardware.Camera.Size getPictureSize() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.hardware.Camera.Size getPreferredPreviewSizeForVideo() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getPreviewFormat() { throw new RuntimeException("Stub!"); }

@Deprecated
public void getPreviewFpsRange(int[] range) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getPreviewFrameRate() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.hardware.Camera.Size getPreviewSize() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getSceneMode() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.String> getSupportedAntibanding() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.String> getSupportedColorEffects() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.String> getSupportedFlashModes() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.String> getSupportedFocusModes() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.hardware.Camera.Size> getSupportedJpegThumbnailSizes() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.Integer> getSupportedPictureFormats() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.hardware.Camera.Size> getSupportedPictureSizes() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.Integer> getSupportedPreviewFormats() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<int[]> getSupportedPreviewFpsRange() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.Integer> getSupportedPreviewFrameRates() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.hardware.Camera.Size> getSupportedPreviewSizes() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.String> getSupportedSceneModes() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<android.hardware.Camera.Size> getSupportedVideoSizes() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.String> getSupportedWhiteBalance() { throw new RuntimeException("Stub!"); }

@Deprecated
public float getVerticalViewAngle() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getVideoStabilization() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getWhiteBalance() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getZoom() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.util.List<java.lang.Integer> getZoomRatios() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isAutoExposureLockSupported() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isAutoWhiteBalanceLockSupported() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isSmoothZoomSupported() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isVideoSnapshotSupported() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isVideoStabilizationSupported() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isZoomSupported() { throw new RuntimeException("Stub!"); }

@Deprecated
public void remove(java.lang.String key) { throw new RuntimeException("Stub!"); }

@Deprecated
public void removeGpsData() { throw new RuntimeException("Stub!"); }

@Deprecated
public void set(java.lang.String key, int value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void set(java.lang.String key, java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setAntibanding(java.lang.String antibanding) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setAutoExposureLock(boolean toggle) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setAutoWhiteBalanceLock(boolean toggle) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setColorEffect(java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setExposureCompensation(int value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setFlashMode(java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setFocusAreas(java.util.List<android.hardware.Camera.Area> focusAreas) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setFocusMode(java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setGpsAltitude(double altitude) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setGpsLatitude(double latitude) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setGpsLongitude(double longitude) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setGpsProcessingMethod(java.lang.String processing_method) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setGpsTimestamp(long timestamp) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setJpegQuality(int quality) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setJpegThumbnailQuality(int quality) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setJpegThumbnailSize(int width, int height) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setMeteringAreas(java.util.List<android.hardware.Camera.Area> meteringAreas) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPictureFormat(int pixel_format) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPictureSize(int width, int height) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPreviewFormat(int pixel_format) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPreviewFpsRange(int min, int max) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPreviewFrameRate(int fps) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPreviewSize(int width, int height) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setRecordingHint(boolean hint) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setRotation(int rotation) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSceneMode(java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setVideoStabilization(boolean toggle) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setWhiteBalance(java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setZoom(int value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void unflatten(java.lang.String flattened) { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String ANTIBANDING_50HZ = "50hz";

@Deprecated public static final java.lang.String ANTIBANDING_60HZ = "60hz";

@Deprecated public static final java.lang.String ANTIBANDING_AUTO = "auto";

@Deprecated public static final java.lang.String ANTIBANDING_OFF = "off";

@Deprecated public static final java.lang.String EFFECT_AQUA = "aqua";

@Deprecated public static final java.lang.String EFFECT_BLACKBOARD = "blackboard";

@Deprecated public static final java.lang.String EFFECT_MONO = "mono";

@Deprecated public static final java.lang.String EFFECT_NEGATIVE = "negative";

@Deprecated public static final java.lang.String EFFECT_NONE = "none";

@Deprecated public static final java.lang.String EFFECT_POSTERIZE = "posterize";

@Deprecated public static final java.lang.String EFFECT_SEPIA = "sepia";

@Deprecated public static final java.lang.String EFFECT_SOLARIZE = "solarize";

@Deprecated public static final java.lang.String EFFECT_WHITEBOARD = "whiteboard";

@Deprecated public static final java.lang.String FLASH_MODE_AUTO = "auto";

@Deprecated public static final java.lang.String FLASH_MODE_OFF = "off";

@Deprecated public static final java.lang.String FLASH_MODE_ON = "on";

@Deprecated public static final java.lang.String FLASH_MODE_RED_EYE = "red-eye";

@Deprecated public static final java.lang.String FLASH_MODE_TORCH = "torch";

@Deprecated public static final int FOCUS_DISTANCE_FAR_INDEX = 2; // 0x2

@Deprecated public static final int FOCUS_DISTANCE_NEAR_INDEX = 0; // 0x0

@Deprecated public static final int FOCUS_DISTANCE_OPTIMAL_INDEX = 1; // 0x1

@Deprecated public static final java.lang.String FOCUS_MODE_AUTO = "auto";

@Deprecated public static final java.lang.String FOCUS_MODE_CONTINUOUS_PICTURE = "continuous-picture";

@Deprecated public static final java.lang.String FOCUS_MODE_CONTINUOUS_VIDEO = "continuous-video";

@Deprecated public static final java.lang.String FOCUS_MODE_EDOF = "edof";

@Deprecated public static final java.lang.String FOCUS_MODE_FIXED = "fixed";

@Deprecated public static final java.lang.String FOCUS_MODE_INFINITY = "infinity";

@Deprecated public static final java.lang.String FOCUS_MODE_MACRO = "macro";

@Deprecated public static final int PREVIEW_FPS_MAX_INDEX = 1; // 0x1

@Deprecated public static final int PREVIEW_FPS_MIN_INDEX = 0; // 0x0

@Deprecated public static final java.lang.String SCENE_MODE_ACTION = "action";

@Deprecated public static final java.lang.String SCENE_MODE_AUTO = "auto";

@Deprecated public static final java.lang.String SCENE_MODE_BARCODE = "barcode";

@Deprecated public static final java.lang.String SCENE_MODE_BEACH = "beach";

@Deprecated public static final java.lang.String SCENE_MODE_CANDLELIGHT = "candlelight";

@Deprecated public static final java.lang.String SCENE_MODE_FIREWORKS = "fireworks";

@Deprecated public static final java.lang.String SCENE_MODE_HDR = "hdr";

@Deprecated public static final java.lang.String SCENE_MODE_LANDSCAPE = "landscape";

@Deprecated public static final java.lang.String SCENE_MODE_NIGHT = "night";

@Deprecated public static final java.lang.String SCENE_MODE_NIGHT_PORTRAIT = "night-portrait";

@Deprecated public static final java.lang.String SCENE_MODE_PARTY = "party";

@Deprecated public static final java.lang.String SCENE_MODE_PORTRAIT = "portrait";

@Deprecated public static final java.lang.String SCENE_MODE_SNOW = "snow";

@Deprecated public static final java.lang.String SCENE_MODE_SPORTS = "sports";

@Deprecated public static final java.lang.String SCENE_MODE_STEADYPHOTO = "steadyphoto";

@Deprecated public static final java.lang.String SCENE_MODE_SUNSET = "sunset";

@Deprecated public static final java.lang.String SCENE_MODE_THEATRE = "theatre";

@Deprecated public static final java.lang.String WHITE_BALANCE_AUTO = "auto";

@Deprecated public static final java.lang.String WHITE_BALANCE_CLOUDY_DAYLIGHT = "cloudy-daylight";

@Deprecated public static final java.lang.String WHITE_BALANCE_DAYLIGHT = "daylight";

@Deprecated public static final java.lang.String WHITE_BALANCE_FLUORESCENT = "fluorescent";

@Deprecated public static final java.lang.String WHITE_BALANCE_INCANDESCENT = "incandescent";

@Deprecated public static final java.lang.String WHITE_BALANCE_SHADE = "shade";

@Deprecated public static final java.lang.String WHITE_BALANCE_TWILIGHT = "twilight";

@Deprecated public static final java.lang.String WHITE_BALANCE_WARM_FLUORESCENT = "warm-fluorescent";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface PictureCallback {

@Deprecated
public void onPictureTaken(byte[] data, android.hardware.Camera camera);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface PreviewCallback {

@Deprecated
public void onPreviewFrame(byte[] data, android.hardware.Camera camera);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface ShutterCallback {

@Deprecated
public void onShutter();
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class Size {

@Deprecated
public Size(int w, int h) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@Deprecated
public int hashCode() { throw new RuntimeException("Stub!"); }

@Deprecated public int height;

@Deprecated public int width;
}

}

