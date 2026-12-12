/*
 * Copyright (C) 2010 The Android Open Source Project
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
public final class RenderNode {

public RenderNode(@android.annotation.Nullable java.lang.String name) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.RecordingCanvas beginRecording() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.RecordingCanvas beginRecording(int width, int height) { throw new RuntimeException("Stub!"); }

public long computeApproximateMemoryUsage() { throw new RuntimeException("Stub!"); }

public void discardDisplayList() { throw new RuntimeException("Stub!"); }

public void endRecording() { throw new RuntimeException("Stub!"); }

public float getAlpha() { throw new RuntimeException("Stub!"); }

public int getAmbientShadowColor() { throw new RuntimeException("Stub!"); }

public int getBottom() { throw new RuntimeException("Stub!"); }

public float getCameraDistance() { throw new RuntimeException("Stub!"); }

public boolean getClipToBounds() { throw new RuntimeException("Stub!"); }

public boolean getClipToOutline() { throw new RuntimeException("Stub!"); }

public float getElevation() { throw new RuntimeException("Stub!"); }

public int getHeight() { throw new RuntimeException("Stub!"); }

public void getInverseMatrix(@android.annotation.NonNull android.graphics.Matrix outMatrix) { throw new RuntimeException("Stub!"); }

public int getLeft() { throw new RuntimeException("Stub!"); }

public void getMatrix(@android.annotation.NonNull android.graphics.Matrix outMatrix) { throw new RuntimeException("Stub!"); }

public float getPivotX() { throw new RuntimeException("Stub!"); }

public float getPivotY() { throw new RuntimeException("Stub!"); }

public int getRight() { throw new RuntimeException("Stub!"); }

public float getRotationX() { throw new RuntimeException("Stub!"); }

public float getRotationY() { throw new RuntimeException("Stub!"); }

public float getRotationZ() { throw new RuntimeException("Stub!"); }

public float getScaleX() { throw new RuntimeException("Stub!"); }

public float getScaleY() { throw new RuntimeException("Stub!"); }

public int getSpotShadowColor() { throw new RuntimeException("Stub!"); }

public int getTop() { throw new RuntimeException("Stub!"); }

public float getTranslationX() { throw new RuntimeException("Stub!"); }

public float getTranslationY() { throw new RuntimeException("Stub!"); }

public float getTranslationZ() { throw new RuntimeException("Stub!"); }

public long getUniqueId() { throw new RuntimeException("Stub!"); }

public boolean getUseCompositingLayer() { throw new RuntimeException("Stub!"); }

public int getWidth() { throw new RuntimeException("Stub!"); }

public boolean hasDisplayList() { throw new RuntimeException("Stub!"); }

public boolean hasIdentityMatrix() { throw new RuntimeException("Stub!"); }

public boolean hasOverlappingRendering() { throw new RuntimeException("Stub!"); }

public boolean hasShadow() { throw new RuntimeException("Stub!"); }

public boolean isForceDarkAllowed() { throw new RuntimeException("Stub!"); }

public boolean isPivotExplicitlySet() { throw new RuntimeException("Stub!"); }

public boolean offsetLeftAndRight(int offset) { throw new RuntimeException("Stub!"); }

public boolean offsetTopAndBottom(int offset) { throw new RuntimeException("Stub!"); }

public boolean resetPivot() { throw new RuntimeException("Stub!"); }

public boolean setAlpha(float alpha) { throw new RuntimeException("Stub!"); }

public boolean setAmbientShadowColor(int color) { throw new RuntimeException("Stub!"); }

public boolean setCameraDistance(float distance) { throw new RuntimeException("Stub!"); }

public boolean setClipRect(@android.annotation.Nullable android.graphics.Rect rect) { throw new RuntimeException("Stub!"); }

public boolean setClipToBounds(boolean clipToBounds) { throw new RuntimeException("Stub!"); }

public boolean setClipToOutline(boolean clipToOutline) { throw new RuntimeException("Stub!"); }

public boolean setElevation(float lift) { throw new RuntimeException("Stub!"); }

public boolean setForceDarkAllowed(boolean allow) { throw new RuntimeException("Stub!"); }

public boolean setHasOverlappingRendering(boolean hasOverlappingRendering) { throw new RuntimeException("Stub!"); }

public boolean setOutline(@android.annotation.Nullable android.graphics.Outline outline) { throw new RuntimeException("Stub!"); }

public boolean setPivotX(float pivotX) { throw new RuntimeException("Stub!"); }

public boolean setPivotY(float pivotY) { throw new RuntimeException("Stub!"); }

public boolean setPosition(@android.annotation.NonNull android.graphics.Rect position) { throw new RuntimeException("Stub!"); }

public boolean setPosition(int left, int top, int right, int bottom) { throw new RuntimeException("Stub!"); }

public boolean setProjectBackwards(boolean shouldProject) { throw new RuntimeException("Stub!"); }

public boolean setProjectionReceiver(boolean shouldReceive) { throw new RuntimeException("Stub!"); }

public boolean setRenderEffect(@android.annotation.Nullable android.graphics.RenderEffect renderEffect) { throw new RuntimeException("Stub!"); }

public boolean setRotationX(float rotationX) { throw new RuntimeException("Stub!"); }

public boolean setRotationY(float rotationY) { throw new RuntimeException("Stub!"); }

public boolean setRotationZ(float rotation) { throw new RuntimeException("Stub!"); }

public boolean setScaleX(float scaleX) { throw new RuntimeException("Stub!"); }

public boolean setScaleY(float scaleY) { throw new RuntimeException("Stub!"); }

public boolean setSpotShadowColor(int color) { throw new RuntimeException("Stub!"); }

public boolean setTranslationX(float translationX) { throw new RuntimeException("Stub!"); }

public boolean setTranslationY(float translationY) { throw new RuntimeException("Stub!"); }

public boolean setTranslationZ(float translationZ) { throw new RuntimeException("Stub!"); }

public boolean setUseCompositingLayer(boolean forceToLayer, @android.annotation.Nullable android.graphics.Paint paint) { throw new RuntimeException("Stub!"); }
}

