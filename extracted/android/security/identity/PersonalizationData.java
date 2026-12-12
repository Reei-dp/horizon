/*
 * Copyright 2019 The Android Open Source Project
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


package android.security.identity;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class PersonalizationData {

PersonalizationData() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

public Builder() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.security.identity.PersonalizationData.Builder addAccessControlProfile(@android.annotation.NonNull android.security.identity.AccessControlProfile profile) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.security.identity.PersonalizationData build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.security.identity.PersonalizationData.Builder putEntry(@android.annotation.NonNull java.lang.String namespace, @android.annotation.NonNull java.lang.String name, @android.annotation.NonNull java.util.Collection<android.security.identity.AccessControlProfileId> accessControlProfileIds, @android.annotation.NonNull byte[] value) { throw new RuntimeException("Stub!"); }
}

}

