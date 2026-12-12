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


package android.health.connect.datatypes;


/**
 * Captures the user's heart rate variability RMSSD. Each record represents a single instantaneous
 * measurement.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class HeartRateVariabilityRmssdRecord extends android.health.connect.datatypes.InstantRecord {

HeartRateVariabilityRmssdRecord() { throw new RuntimeException("Stub!"); }

/**
 * Indicates whether some other object is "equal to" this one.
 *
 * @param o the reference object with which to compare.
 * @return {@code true} if this object is the same as the object
 */

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

/** Returns heartRateVariabilityMillis for the record. */

public double getHeartRateVariabilityMillis() { throw new RuntimeException("Stub!"); }

/** Returns a hash code value for the object. */

public int hashCode() { throw new RuntimeException("Stub!"); }
/** Builder class for {@link android.health.connect.datatypes.HeartRateVariabilityRmssdRecord HeartRateVariabilityRmssdRecord} */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

/**
 * @param metadata Metadata to be associated with the record. See {@link android.health.connect.datatypes.Metadata Metadata}.
 * This value cannot be {@code null}.
 * @param time time for this record
 * This value cannot be {@code null}.
 * @param heartRateVariabilityMillis heartRateVariability in milliseconds
 */

public Builder(@android.annotation.NonNull android.health.connect.datatypes.Metadata metadata, @android.annotation.NonNull java.time.Instant time, double heartRateVariabilityMillis) { throw new RuntimeException("Stub!"); }

/**
 * Builds {@link android.health.connect.datatypes.HeartRateVariabilityRmssdRecord HeartRateVariabilityRmssdRecord}
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.health.connect.datatypes.HeartRateVariabilityRmssdRecord build() { throw new RuntimeException("Stub!"); }

/**
 * Clears zone offset.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.health.connect.datatypes.HeartRateVariabilityRmssdRecord.Builder clearZoneOffset() { throw new RuntimeException("Stub!"); }

/**
 * Sets the zone offset of the record entry.
 * @param zoneOffset This value cannot be {@code null}.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.health.connect.datatypes.HeartRateVariabilityRmssdRecord.Builder setZoneOffset(@android.annotation.NonNull java.time.ZoneOffset zoneOffset) { throw new RuntimeException("Stub!"); }
}

}

