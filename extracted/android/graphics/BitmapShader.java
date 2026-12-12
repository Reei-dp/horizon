/*
 * Copyright (C) 2007 The Android Open Source Project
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
public class BitmapShader extends android.graphics.Shader {

public BitmapShader(@android.annotation.NonNull android.graphics.Bitmap bitmap, @android.annotation.NonNull android.graphics.Shader.TileMode tileX, @android.annotation.NonNull android.graphics.Shader.TileMode tileY) { throw new RuntimeException("Stub!"); }

public int getFilterMode() { throw new RuntimeException("Stub!"); }

public int getMaxAnisotropy() { throw new RuntimeException("Stub!"); }

public void setFilterMode(int mode) { throw new RuntimeException("Stub!"); }

public void setMaxAnisotropy(int maxAnisotropy) { throw new RuntimeException("Stub!"); }

public void setOverrideGainmap(@android.annotation.Nullable android.graphics.Gainmap overrideGainmap) { throw new RuntimeException("Stub!"); }

public static final int FILTER_MODE_DEFAULT = 0; // 0x0

public static final int FILTER_MODE_LINEAR = 2; // 0x2

public static final int FILTER_MODE_NEAREST = 1; // 0x1
}

