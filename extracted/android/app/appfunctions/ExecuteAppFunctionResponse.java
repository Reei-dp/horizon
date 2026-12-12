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
public final class ExecuteAppFunctionResponse implements android.os.Parcelable {

public ExecuteAppFunctionResponse(@android.annotation.NonNull android.app.appsearch.GenericDocument resultDocument) { throw new RuntimeException("Stub!"); }

public ExecuteAppFunctionResponse(@android.annotation.NonNull android.app.appsearch.GenericDocument resultDocument, @android.annotation.NonNull android.os.Bundle extras) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle getExtras() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.appsearch.GenericDocument getResultDocument() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.appfunctions.ExecuteAppFunctionResponse> CREATOR;
static { CREATOR = null; }

public static final java.lang.String PROPERTY_RETURN_VALUE = "androidAppfunctionsReturnValue";
}

