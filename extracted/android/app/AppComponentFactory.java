/*
 * Copyright (C) 2017 The Android Open Source Project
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

package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class AppComponentFactory {

public AppComponentFactory() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Activity instantiateActivity(@android.annotation.NonNull java.lang.ClassLoader cl, @android.annotation.NonNull java.lang.String className, @android.annotation.Nullable android.content.Intent intent) throws java.lang.ClassNotFoundException, java.lang.IllegalAccessException, java.lang.InstantiationException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Application instantiateApplication(@android.annotation.NonNull java.lang.ClassLoader cl, @android.annotation.NonNull java.lang.String className) throws java.lang.ClassNotFoundException, java.lang.IllegalAccessException, java.lang.InstantiationException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.ClassLoader instantiateClassLoader(@android.annotation.NonNull java.lang.ClassLoader cl, @android.annotation.NonNull android.content.pm.ApplicationInfo aInfo) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.ContentProvider instantiateProvider(@android.annotation.NonNull java.lang.ClassLoader cl, @android.annotation.NonNull java.lang.String className) throws java.lang.ClassNotFoundException, java.lang.IllegalAccessException, java.lang.InstantiationException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.BroadcastReceiver instantiateReceiver(@android.annotation.NonNull java.lang.ClassLoader cl, @android.annotation.NonNull java.lang.String className, @android.annotation.Nullable android.content.Intent intent) throws java.lang.ClassNotFoundException, java.lang.IllegalAccessException, java.lang.InstantiationException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Service instantiateService(@android.annotation.NonNull java.lang.ClassLoader cl, @android.annotation.NonNull java.lang.String className, @android.annotation.Nullable android.content.Intent intent) throws java.lang.ClassNotFoundException, java.lang.IllegalAccessException, java.lang.InstantiationException { throw new RuntimeException("Stub!"); }
}

