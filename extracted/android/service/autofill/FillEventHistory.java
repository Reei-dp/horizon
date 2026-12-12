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
public final class FillEventHistory implements android.os.Parcelable {

FillEventHistory() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public android.os.Bundle getClientState() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.util.List<android.service.autofill.FillEventHistory.Event> getEvents() { throw new RuntimeException("Stub!"); }

public int getSessionId() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel parcel, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.autofill.FillEventHistory> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Event {

Event() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Map<android.view.autofill.AutofillId,java.lang.String> getChangedFields() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.Bundle getClientState() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getDatasetId() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Map<android.view.autofill.AutofillId,android.service.autofill.FieldClassification> getFieldsClassification() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.view.autofill.AutofillId getFocusedId() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> getIgnoredDatasetIds() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Map<android.view.autofill.AutofillId,java.util.Set<java.lang.String>> getManuallyEnteredField() { throw new RuntimeException("Stub!"); }

public int getNoSaveUiReason() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> getSelectedDatasetIds() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Set<java.lang.String> getShownDatasetIds() { throw new RuntimeException("Stub!"); }

public int getType() { throw new RuntimeException("Stub!"); }

public int getUiType() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public static final int NO_SAVE_UI_REASON_DATASET_MATCH = 6; // 0x6

public static final int NO_SAVE_UI_REASON_FIELD_VALIDATION_FAILED = 5; // 0x5

public static final int NO_SAVE_UI_REASON_HAS_EMPTY_REQUIRED = 3; // 0x3

public static final int NO_SAVE_UI_REASON_NONE = 0; // 0x0

public static final int NO_SAVE_UI_REASON_NO_SAVE_INFO = 1; // 0x1

public static final int NO_SAVE_UI_REASON_NO_VALUE_CHANGED = 4; // 0x4

public static final int NO_SAVE_UI_REASON_USING_CREDMAN = 7; // 0x7

public static final int NO_SAVE_UI_REASON_WITH_DELAY_SAVE_FLAG = 2; // 0x2

public static final int TYPE_AUTHENTICATION_SELECTED = 2; // 0x2

public static final int TYPE_CONTEXT_COMMITTED = 4; // 0x4

public static final int TYPE_DATASETS_SHOWN = 5; // 0x5

public static final int TYPE_DATASET_AUTHENTICATION_SELECTED = 1; // 0x1

public static final int TYPE_DATASET_SELECTED = 0; // 0x0

public static final int TYPE_SAVE_SHOWN = 3; // 0x3

public static final int TYPE_VIEW_REQUESTED_AUTOFILL = 6; // 0x6

public static final int UI_TYPE_CREDENTIAL_MANAGER = 4; // 0x4

public static final int UI_TYPE_DIALOG = 3; // 0x3

public static final int UI_TYPE_INLINE = 2; // 0x2

public static final int UI_TYPE_MENU = 1; // 0x1

public static final int UI_TYPE_UNKNOWN = 0; // 0x0
}

}

