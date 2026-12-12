/*
 * Copyright (C) 2013 The Android Open Source Project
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



package android.hardware.camera2.params;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Face {

Face() { throw new RuntimeException("Stub!"); }

public android.graphics.Rect getBounds() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

public android.graphics.Point getLeftEyePosition() { throw new RuntimeException("Stub!"); }

public android.graphics.Point getMouthPosition() { throw new RuntimeException("Stub!"); }

public android.graphics.Point getRightEyePosition() { throw new RuntimeException("Stub!"); }

public int getScore() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public static final int ID_UNSUPPORTED = -1; // 0xffffffff

public static final int SCORE_MAX = 100; // 0x64

public static final int SCORE_MIN = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull android.hardware.camera2.params.Face current) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.Face build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.Face.Builder setBounds(@android.annotation.NonNull android.graphics.Rect bounds) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.Face.Builder setId(int id) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.Face.Builder setLeftEyePosition(@android.annotation.NonNull android.graphics.Point leftEyePosition) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.Face.Builder setMouthPosition(@android.annotation.NonNull android.graphics.Point mouthPosition) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.Face.Builder setRightEyePosition(@android.annotation.NonNull android.graphics.Point rightEyePosition) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.hardware.camera2.params.Face.Builder setScore(int score) { throw new RuntimeException("Stub!"); }
}

}

