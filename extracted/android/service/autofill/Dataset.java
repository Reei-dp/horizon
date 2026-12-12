/*
 * Copyright (C) 2016 The Android Open Source Project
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
public final class Dataset implements android.os.Parcelable {

Dataset() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel parcel, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.autofill.Dataset> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull android.service.autofill.Presentations presentations) { throw new RuntimeException("Stub!"); }

@Deprecated
public Builder(@android.annotation.NonNull android.widget.RemoteViews presentation) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Dataset build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setAuthentication(@android.annotation.Nullable android.content.IntentSender authentication) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setField(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.service.autofill.Field field) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setField(@android.annotation.NonNull java.lang.String hint, @android.annotation.NonNull android.service.autofill.Field field) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setFieldForAllHints(@android.annotation.NonNull android.service.autofill.Field field) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setId(@android.annotation.Nullable java.lang.String id) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setInlinePresentation(@android.annotation.NonNull android.service.autofill.InlinePresentation inlinePresentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setInlinePresentation(@android.annotation.NonNull android.service.autofill.InlinePresentation inlinePresentation, @android.annotation.NonNull android.service.autofill.InlinePresentation inlineTooltipPresentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.view.autofill.AutofillValue value) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.view.autofill.AutofillValue value, @android.annotation.NonNull android.widget.RemoteViews presentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.view.autofill.AutofillValue value, @android.annotation.NonNull android.widget.RemoteViews presentation, @android.annotation.NonNull android.service.autofill.InlinePresentation inlinePresentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.view.autofill.AutofillValue value, @android.annotation.NonNull android.widget.RemoteViews presentation, @android.annotation.NonNull android.service.autofill.InlinePresentation inlinePresentation, @android.annotation.NonNull android.service.autofill.InlinePresentation inlineTooltipPresentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.view.autofill.AutofillValue value, @android.annotation.Nullable java.util.regex.Pattern filter) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.view.autofill.AutofillValue value, @android.annotation.Nullable java.util.regex.Pattern filter, @android.annotation.NonNull android.widget.RemoteViews presentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.view.autofill.AutofillValue value, @android.annotation.Nullable java.util.regex.Pattern filter, @android.annotation.NonNull android.widget.RemoteViews presentation, @android.annotation.NonNull android.service.autofill.InlinePresentation inlinePresentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.Dataset.Builder setValue(@android.annotation.NonNull android.view.autofill.AutofillId id, @android.annotation.Nullable android.view.autofill.AutofillValue value, @android.annotation.Nullable java.util.regex.Pattern filter, @android.annotation.NonNull android.widget.RemoteViews presentation, @android.annotation.NonNull android.service.autofill.InlinePresentation inlinePresentation, @android.annotation.NonNull android.service.autofill.InlinePresentation inlineTooltipPresentation) { throw new RuntimeException("Stub!"); }
}

}

