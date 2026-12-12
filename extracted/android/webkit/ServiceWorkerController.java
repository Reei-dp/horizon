/*
 * Copyright (C) 2016 The Android Open Source Project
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


package android.webkit;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class ServiceWorkerController {

@Deprecated
public ServiceWorkerController() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.webkit.ServiceWorkerController getInstance() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public abstract android.webkit.ServiceWorkerWebSettings getServiceWorkerWebSettings();

public abstract void setServiceWorkerClient(@android.annotation.Nullable android.webkit.ServiceWorkerClient client);
}

