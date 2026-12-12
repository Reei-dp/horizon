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


package android.service.autofill;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class CustomDescription implements android.os.Parcelable {

CustomDescription() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.autofill.CustomDescription> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Builder {

public Builder(@android.annotation.NonNull android.widget.RemoteViews parentPresentation) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.CustomDescription.Builder addChild(int id, @android.annotation.NonNull android.service.autofill.Transformation transformation) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.CustomDescription.Builder addOnClickAction(int id, @android.annotation.NonNull android.service.autofill.OnClickAction action) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.CustomDescription.Builder batchUpdate(@android.annotation.NonNull android.service.autofill.Validator condition, @android.annotation.NonNull android.service.autofill.BatchUpdates updates) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.CustomDescription build() { throw new RuntimeException("Stub!"); }
}

}

