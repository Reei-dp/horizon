/*
 * Copyright (C) 2019 The Android Open Source Project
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


package android.app.admin;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class FactoryResetProtectionPolicy implements android.os.Parcelable {

FactoryResetProtectionPolicy() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.String> getFactoryResetProtectionAccounts() { throw new RuntimeException("Stub!"); }

public boolean isFactoryResetProtectionEnabled() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, @android.annotation.Nullable int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.admin.FactoryResetProtectionPolicy> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.admin.FactoryResetProtectionPolicy build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.admin.FactoryResetProtectionPolicy.Builder setFactoryResetProtectionAccounts(@android.annotation.NonNull java.util.List<java.lang.String> factoryResetProtectionAccounts) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.admin.FactoryResetProtectionPolicy.Builder setFactoryResetProtectionEnabled(boolean factoryResetProtectionEnabled) { throw new RuntimeException("Stub!"); }
}

}

