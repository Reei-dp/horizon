/*
 * Copyright (C) 2023 The Android Open Source Project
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


package android.health.connect.datatypes.units;


/** Represents a value as a percentage, not a fraction - for example 100%, 89.62%, etc. */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Percentage implements java.lang.Comparable<android.health.connect.datatypes.units.Percentage> {

Percentage() { throw new RuntimeException("Stub!"); }

/**
 * Compares this object with the specified object for order. Returns a negative integer, zero,
 * or a positive integer as this object is less than, equal to, or greater than the specified
 * object.
 *
 * @param other the object to be compared.
 * This value cannot be {@code null}.
 * @return a negative integer, zero, or a positive integer as this object is less than, equal
 *     to, or greater than the specified object.
 * @throws java.lang.NullPointerException if the specified object is null
 * @throws java.lang.ClassCastException if the specified object's type prevents it from being compared to
 *     this object.
 */

public int compareTo(@android.annotation.NonNull android.health.connect.datatypes.units.Percentage other) { throw new RuntimeException("Stub!"); }

/**
 * Indicates whether some other object is "equal to" this one.
 *
 * @param object the reference object with which to compare.
 * @return {@code true} if this object is the same as the object argument; {@code false}
 *     otherwise.
 */

public boolean equals(java.lang.Object object) { throw new RuntimeException("Stub!"); }

/**
 * Creates a Percentage object with the specified value
 *
 * @param value value to be set as percentage. The value must be between 0 and 100.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public static android.health.connect.datatypes.units.Percentage fromValue(double value) { throw new RuntimeException("Stub!"); }

/** Returns the percentage. The value is between 0 and 100. */

public double getValue() { throw new RuntimeException("Stub!"); }

/**
 * Returns a hash code value for the object.
 *
 * @return a hash code value for this object.
 */

public int hashCode() { throw new RuntimeException("Stub!"); }

/**
 * @return a string representation of the object.
 */

public java.lang.String toString() { throw new RuntimeException("Stub!"); }
}

