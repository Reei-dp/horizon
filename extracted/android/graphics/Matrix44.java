/*
 * Copyright 2023 The Android Open Source Project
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
public class Matrix44 {

public Matrix44() { throw new RuntimeException("Stub!"); }

public Matrix44(@android.annotation.NonNull android.graphics.Matrix mat) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Matrix44 concat(@android.annotation.NonNull android.graphics.Matrix44 b) { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

public float get(int row, int col) { throw new RuntimeException("Stub!"); }

public void getValues(@android.annotation.NonNull float[] dst) { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean invert() { throw new RuntimeException("Stub!"); }

public boolean isIdentity() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public float[] map(float x, float y, float z, float w) { throw new RuntimeException("Stub!"); }

public void map(float x, float y, float z, float w, @android.annotation.NonNull float[] dst) { throw new RuntimeException("Stub!"); }

public void reset() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Matrix44 rotate(float deg, float xComp, float yComp, float zComp) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Matrix44 scale(float x, float y, float z) { throw new RuntimeException("Stub!"); }

public void set(int row, int col, float val) { throw new RuntimeException("Stub!"); }

public void setValues(@android.annotation.NonNull float[] src) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.Matrix44 translate(float x, float y, float z) { throw new RuntimeException("Stub!"); }
}

