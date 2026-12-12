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


package android.content.res.loader;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ResourcesProvider implements java.lang.AutoCloseable, java.io.Closeable {

ResourcesProvider() { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.res.loader.ResourcesProvider empty(@android.annotation.NonNull android.content.res.loader.AssetsProvider assetsProvider) { throw new RuntimeException("Stub!"); }

protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.res.loader.ResourcesProvider loadFromApk(@android.annotation.NonNull android.os.ParcelFileDescriptor fileDescriptor) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.res.loader.ResourcesProvider loadFromApk(@android.annotation.NonNull android.os.ParcelFileDescriptor fileDescriptor, @android.annotation.Nullable android.content.res.loader.AssetsProvider assetsProvider) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.res.loader.ResourcesProvider loadFromDirectory(@android.annotation.NonNull java.lang.String path, @android.annotation.Nullable android.content.res.loader.AssetsProvider assetsProvider) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.res.loader.ResourcesProvider loadFromSplit(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull java.lang.String splitName) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.res.loader.ResourcesProvider loadFromTable(@android.annotation.NonNull android.os.ParcelFileDescriptor fileDescriptor, @android.annotation.Nullable android.content.res.loader.AssetsProvider assetsProvider) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.res.loader.ResourcesProvider loadOverlay(@android.annotation.NonNull android.content.om.OverlayInfo overlayInfo) throws java.io.IOException { throw new RuntimeException("Stub!"); }
}

