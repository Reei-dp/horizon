/*
 * Copyright 2022 The Android Open Source Project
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


package android.credentials;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class CreateCredentialException extends java.lang.Exception {

public CreateCredentialException(@android.annotation.NonNull java.lang.String type) { throw new RuntimeException("Stub!"); }

public CreateCredentialException(@android.annotation.NonNull java.lang.String type, @android.annotation.Nullable java.lang.String message) { throw new RuntimeException("Stub!"); }

public CreateCredentialException(@android.annotation.NonNull java.lang.String type, @android.annotation.Nullable java.lang.String message, @android.annotation.Nullable java.lang.Throwable cause) { throw new RuntimeException("Stub!"); }

public CreateCredentialException(@android.annotation.NonNull java.lang.String type, @android.annotation.Nullable java.lang.Throwable cause) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getType() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final java.lang.String TYPE_INTERRUPTED = "android.credentials.CreateCredentialException.TYPE_INTERRUPTED";

@android.annotation.NonNull public static final java.lang.String TYPE_NO_CREATE_OPTIONS = "android.credentials.CreateCredentialException.TYPE_NO_CREATE_OPTIONS";

@android.annotation.NonNull public static final java.lang.String TYPE_UNKNOWN = "android.credentials.CreateCredentialException.TYPE_UNKNOWN";

@android.annotation.NonNull public static final java.lang.String TYPE_USER_CANCELED = "android.credentials.CreateCredentialException.TYPE_USER_CANCELED";
}

