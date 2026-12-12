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
public final class FillResponse implements android.os.Parcelable {

FillResponse() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel parcel, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.autofill.FillResponse> CREATOR;
static { CREATOR = null; }

public static final int FLAG_DELAY_FILL = 4; // 0x4

public static final int FLAG_DISABLE_ACTIVITY_ONLY = 2; // 0x2

public static final int FLAG_TRACK_CONTEXT_COMMITED = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder addDataset(@android.annotation.Nullable android.service.autofill.Dataset dataset) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder disableAutofill(long duration) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setAuthentication(@android.annotation.NonNull android.view.autofill.AutofillId[] ids, @android.annotation.Nullable android.content.IntentSender authentication, @android.annotation.Nullable android.service.autofill.Presentations presentations) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setAuthentication(@android.annotation.NonNull android.view.autofill.AutofillId[] ids, @android.annotation.Nullable android.content.IntentSender authentication, @android.annotation.Nullable android.widget.RemoteViews presentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setAuthentication(@android.annotation.NonNull android.view.autofill.AutofillId[] ids, @android.annotation.Nullable android.content.IntentSender authentication, @android.annotation.Nullable android.widget.RemoteViews presentation, @android.annotation.Nullable android.service.autofill.InlinePresentation inlinePresentation) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setAuthentication(@android.annotation.NonNull android.view.autofill.AutofillId[] ids, @android.annotation.Nullable android.content.IntentSender authentication, @android.annotation.Nullable android.widget.RemoteViews presentation, @android.annotation.Nullable android.service.autofill.InlinePresentation inlinePresentation, @android.annotation.Nullable android.service.autofill.InlinePresentation inlineTooltipPresentation) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setClientState(@android.annotation.Nullable android.os.Bundle clientState) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setDetectedFieldClassifications(@android.annotation.NonNull java.util.Set<android.service.assist.classification.FieldClassification> fieldInfos) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setDialogHeader(@android.annotation.NonNull android.widget.RemoteViews header) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setFieldClassificationIds(@android.annotation.NonNull android.view.autofill.AutofillId... ids) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setFillDialogTriggerIds(@android.annotation.NonNull android.view.autofill.AutofillId... ids) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setFlags(int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setFooter(@android.annotation.NonNull android.widget.RemoteViews footer) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setHeader(@android.annotation.NonNull android.widget.RemoteViews header) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setIconResourceId(int id) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setIgnoredIds(android.view.autofill.AutofillId... ids) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setPresentationCancelIds(@android.annotation.Nullable int[] ids) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setSaveInfo(@android.annotation.NonNull android.service.autofill.SaveInfo saveInfo) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setServiceDisplayNameResourceId(int id) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setShowFillDialogIcon(boolean show) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setShowSaveDialogIcon(boolean show) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.FillResponse.Builder setUserData(@android.annotation.NonNull android.service.autofill.UserData userData) { throw new RuntimeException("Stub!"); }
}

}

