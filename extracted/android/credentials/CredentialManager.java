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
public final class CredentialManager {

CredentialManager() { throw new RuntimeException("Stub!"); }

public void clearCredentialState(@android.annotation.NonNull android.credentials.ClearCredentialStateRequest request, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<java.lang.Void,android.credentials.ClearCredentialStateException> callback) { throw new RuntimeException("Stub!"); }

public void createCredential(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.credentials.CreateCredentialRequest request, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.credentials.CreateCredentialResponse,android.credentials.CreateCredentialException> callback) { throw new RuntimeException("Stub!"); }

public void getCredential(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.credentials.GetCredentialRequest request, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.credentials.GetCredentialResponse,android.credentials.GetCredentialException> callback) { throw new RuntimeException("Stub!"); }

public void getCredential(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.credentials.PrepareGetCredentialResponse.PendingGetCredentialHandle pendingGetCredentialHandle, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.credentials.GetCredentialResponse,android.credentials.GetCredentialException> callback) { throw new RuntimeException("Stub!"); }

public boolean isEnabledCredentialProviderService(@android.annotation.NonNull android.content.ComponentName componentName) { throw new RuntimeException("Stub!"); }

public void prepareGetCredential(@android.annotation.NonNull android.credentials.GetCredentialRequest request, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.os.OutcomeReceiver<android.credentials.PrepareGetCredentialResponse,android.credentials.GetCredentialException> callback) { throw new RuntimeException("Stub!"); }

public void registerCredentialDescription(@android.annotation.NonNull android.credentials.RegisterCredentialDescriptionRequest request) { throw new RuntimeException("Stub!"); }

public void unregisterCredentialDescription(@android.annotation.NonNull android.credentials.UnregisterCredentialDescriptionRequest request) { throw new RuntimeException("Stub!"); }
}

