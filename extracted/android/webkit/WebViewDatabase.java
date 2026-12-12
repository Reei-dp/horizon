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


package android.webkit;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class WebViewDatabase {

@Deprecated
public WebViewDatabase() { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract void clearFormData();

public abstract void clearHttpAuthUsernamePassword();

@Deprecated
public abstract void clearUsernamePassword();

@android.annotation.Nullable
public abstract java.lang.String[] getHttpAuthUsernamePassword(java.lang.String host, java.lang.String realm);

public static android.webkit.WebViewDatabase getInstance(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract boolean hasFormData();

public abstract boolean hasHttpAuthUsernamePassword();

@Deprecated
public abstract boolean hasUsernamePassword();

public abstract void setHttpAuthUsernamePassword(java.lang.String host, java.lang.String realm, java.lang.String username, java.lang.String password);
}

