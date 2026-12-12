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
public final class ExecuteAppFunctionRequest implements android.os.Parcelable {

ExecuteAppFunctionRequest() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle getExtras() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getFunctionIdentifier() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.appsearch.GenericDocument getParameters() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getTargetPackageName() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.appfunctions.ExecuteAppFunctionRequest> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull java.lang.String targetPackageName, @android.annotation.NonNull java.lang.String functionIdentifier) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.appfunctions.ExecuteAppFunctionRequest build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.appfunctions.ExecuteAppFunctionRequest.Builder setExtras(@android.annotation.NonNull android.os.Bundle extras) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.appfunctions.ExecuteAppFunctionRequest.Builder setParameters(@android.annotation.NonNull android.app.appsearch.GenericDocument parameters) { throw new RuntimeException("Stub!"); }
}

}

