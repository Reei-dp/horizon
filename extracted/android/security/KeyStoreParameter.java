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


package android.security;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public final class KeyStoreParameter implements java.security.KeyStore.ProtectionParameter {

@Deprecated
KeyStoreParameter() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isEncryptionRequired() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Builder {

@Deprecated
public Builder(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyStoreParameter build() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyStoreParameter.Builder setEncryptionRequired(boolean required) { throw new RuntimeException("Stub!"); }
}

}

