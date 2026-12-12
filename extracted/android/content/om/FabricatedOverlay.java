/*
 * Copyright (C) 2021 The Android Open Source Project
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


package android.content.om;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class FabricatedOverlay {

public FabricatedOverlay(@android.annotation.NonNull java.lang.String overlayName, @android.annotation.NonNull java.lang.String targetPackage) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.om.OverlayIdentifier getIdentifier() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public void setNinePatchResourceValue(@android.annotation.NonNull java.lang.String resourceName, @android.annotation.NonNull android.os.ParcelFileDescriptor value, @android.annotation.Nullable java.lang.String configuration) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public void setResourceValue(@android.annotation.NonNull java.lang.String resourceName, @android.annotation.NonNull android.content.res.AssetFileDescriptor value, @android.annotation.Nullable java.lang.String configuration) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public void setResourceValue(@android.annotation.NonNull java.lang.String resourceName, @android.annotation.NonNull android.os.ParcelFileDescriptor value, @android.annotation.Nullable java.lang.String configuration) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public void setResourceValue(@android.annotation.NonNull java.lang.String resourceName, int dataType, int value, @android.annotation.Nullable java.lang.String configuration) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public void setResourceValue(@android.annotation.NonNull java.lang.String resourceName, int dataType, @android.annotation.NonNull java.lang.String value, @android.annotation.Nullable java.lang.String configuration) { throw new RuntimeException("Stub!"); }

public void setTargetOverlayable(@android.annotation.Nullable java.lang.String targetOverlayable) { throw new RuntimeException("Stub!"); }
}

