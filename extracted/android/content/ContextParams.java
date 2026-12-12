/*
 * Copyright (C) 2021 The Android Open Source Project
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


package android.content;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ContextParams {

ContextParams() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String getAttributionTag() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.AttributionSource getNextAttributionSource() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public boolean shouldRegisterAttributionSource() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

public Builder(@android.annotation.NonNull android.content.ContextParams params) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.ContextParams build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.ContextParams.Builder setAttributionTag(@android.annotation.Nullable java.lang.String attributionTag) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.ContextParams.Builder setNextAttributionSource(@android.annotation.Nullable android.content.AttributionSource next) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.ContextParams.Builder setShouldRegisterAttributionSource(boolean shouldRegister) { throw new RuntimeException("Stub!"); }
}

}

