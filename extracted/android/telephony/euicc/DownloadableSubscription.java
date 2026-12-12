/*
 * Copyright (C) 2017 The Android Open Source Project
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

package android.telephony.euicc;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class DownloadableSubscription implements android.os.Parcelable {

DownloadableSubscription() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public static android.telephony.euicc.DownloadableSubscription forActivationCode(java.lang.String encodedActivationCode) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getConfirmationCode() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getEncodedActivationCode() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.euicc.DownloadableSubscription> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder(@android.annotation.NonNull android.telephony.euicc.DownloadableSubscription baseSubscription) { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull java.lang.String encodedActivationCode) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.euicc.DownloadableSubscription build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.euicc.DownloadableSubscription.Builder setConfirmationCode(@android.annotation.NonNull java.lang.String value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.telephony.euicc.DownloadableSubscription.Builder setEncodedActivationCode(@android.annotation.NonNull java.lang.String value) { throw new RuntimeException("Stub!"); }
}

}

