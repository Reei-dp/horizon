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
public final class PrepareGetCredentialResponse {

PrepareGetCredentialResponse() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.credentials.PrepareGetCredentialResponse.PendingGetCredentialHandle getPendingGetCredentialHandle() { throw new RuntimeException("Stub!"); }

public boolean hasAuthenticationResults() { throw new RuntimeException("Stub!"); }

public boolean hasCredentialResults(@android.annotation.NonNull java.lang.String credentialType) { throw new RuntimeException("Stub!"); }

public boolean hasRemoteResults() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class PendingGetCredentialHandle {

PendingGetCredentialHandle() { throw new RuntimeException("Stub!"); }
}

}

