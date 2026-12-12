/*
 * Copyright (C) 2022 The Android Open Source Project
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
public final class Field {

Field() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.util.regex.Pattern getFilter() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.service.autofill.Presentations getPresentations() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.autofill.AutofillValue getValue() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Field build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Field.Builder setFilter(@android.annotation.Nullable java.util.regex.Pattern value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Field.Builder setPresentations(@android.annotation.NonNull android.service.autofill.Presentations value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Field.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillValue value) { throw new RuntimeException("Stub!"); }
}

}

