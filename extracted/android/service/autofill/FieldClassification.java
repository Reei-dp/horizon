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
public final class FieldClassification {

FieldClassification() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.service.autofill.FieldClassification.Match> getMatches() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Match {

Match() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getCategoryId() { throw new RuntimeException("Stub!"); }

public float getScore() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }
}

}

