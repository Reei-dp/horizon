/*
 * Copyright 2017 The Android Open Source Project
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
public class TracingConfig {

TracingConfig() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getCustomIncludedCategories() { throw new RuntimeException("Stub!"); }

public int getPredefinedCategories() { throw new RuntimeException("Stub!"); }

public int getTracingMode() { throw new RuntimeException("Stub!"); }

public static final int CATEGORIES_ALL = 1; // 0x1

public static final int CATEGORIES_ANDROID_WEBVIEW = 2; // 0x2

public static final int CATEGORIES_FRAME_VIEWER = 64; // 0x40

public static final int CATEGORIES_INPUT_LATENCY = 8; // 0x8

public static final int CATEGORIES_JAVASCRIPT_AND_RENDERING = 32; // 0x20

public static final int CATEGORIES_NONE = 0; // 0x0

public static final int CATEGORIES_RENDERING = 16; // 0x10

public static final int CATEGORIES_WEB_DEVELOPER = 4; // 0x4

public static final int RECORD_CONTINUOUSLY = 1; // 0x1

public static final int RECORD_UNTIL_FULL = 0; // 0x0
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public android.webkit.TracingConfig.Builder addCategories(int... predefinedCategories) { throw new RuntimeException("Stub!"); }

public android.webkit.TracingConfig.Builder addCategories(java.lang.String... categories) { throw new RuntimeException("Stub!"); }

public android.webkit.TracingConfig.Builder addCategories(java.util.Collection<java.lang.String> categories) { throw new RuntimeException("Stub!"); }

public android.webkit.TracingConfig build() { throw new RuntimeException("Stub!"); }

public android.webkit.TracingConfig.Builder setTracingMode(int tracingMode) { throw new RuntimeException("Stub!"); }
}

}

