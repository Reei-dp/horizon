/*
 * Copyright (C) 2018 The Android Open Source Project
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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Person implements android.os.Parcelable {

Person() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.drawable.Icon getIcon() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getKey() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getName() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getUri() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isBot() { throw new RuntimeException("Stub!"); }

public boolean isImportant() { throw new RuntimeException("Stub!"); }

public android.app.Person.Builder toBuilder() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.Person> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Person build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Person.Builder setBot(boolean isBot) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Person.Builder setIcon(@android.annotation.Nullable android.graphics.drawable.Icon icon) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Person.Builder setImportant(boolean isImportant) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Person.Builder setKey(@android.annotation.Nullable java.lang.String key) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Person.Builder setName(@android.annotation.Nullable java.lang.CharSequence name) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.Person.Builder setUri(@android.annotation.Nullable java.lang.String uri) { throw new RuntimeException("Stub!"); }
}

}

