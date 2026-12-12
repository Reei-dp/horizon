/*
 * Copyright (C) 2024 The Android Open Source Project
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


package android.app.appfunctions;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class AppFunctionService extends android.app.Service {

public AppFunctionService() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final android.os.IBinder onBind(@android.annotation.Nullable android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public abstract void onExecuteFunction(@android.annotation.NonNull android.app.appfunctions.ExecuteAppFunctionRequest request, @android.annotation.NonNull java.lang.String callingPackage, @android.annotation.NonNull android.content.pm.SigningInfo callingPackageSigningInfo, @android.annotation.NonNull android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull android.os.OutcomeReceiver<android.app.appfunctions.ExecuteAppFunctionResponse,android.app.appfunctions.AppFunctionException> callback);

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.SERVICE_ACTION) @android.annotation.NonNull public static final java.lang.String SERVICE_INTERFACE = "android.app.appfunctions.AppFunctionService";
}

