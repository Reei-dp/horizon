/*
 * Copyright (C) 2024 The Android Open Source Project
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
public final class UriRelativeFilterGroup {

public UriRelativeFilterGroup(int action) { throw new RuntimeException("Stub!"); }

public void addUriRelativeFilter(@android.annotation.NonNull android.content.UriRelativeFilter uriRelativeFilter) { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public int getAction() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.Collection<android.content.UriRelativeFilter> getUriRelativeFilters() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean matchData(@android.annotation.NonNull android.net.Uri data) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public static final int ACTION_ALLOW = 0; // 0x0

public static final int ACTION_BLOCK = 1; // 0x1
}

