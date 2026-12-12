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
public final class Presentations {

Presentations() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.widget.RemoteViews getDialogPresentation() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.service.autofill.InlinePresentation getInlinePresentation() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.service.autofill.InlinePresentation getInlineTooltipPresentation() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.widget.RemoteViews getMenuPresentation() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Presentations build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Presentations.Builder setDialogPresentation(@android.annotation.NonNull android.widget.RemoteViews value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Presentations.Builder setInlinePresentation(@android.annotation.NonNull android.service.autofill.InlinePresentation value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Presentations.Builder setInlineTooltipPresentation(@android.annotation.NonNull android.service.autofill.InlinePresentation value) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.autofill.Presentations.Builder setMenuPresentation(@android.annotation.NonNull android.widget.RemoteViews value) { throw new RuntimeException("Stub!"); }
}

}

