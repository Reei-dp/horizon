/*
 * Copyright (C) 2025 The Android Open Source Project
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

package android.telephony;


/**
 * Handles the results from PhoneNumberManager by providing Phone number, error code, and is valid
 * number.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ParsedPhoneNumber implements android.os.Parcelable {

/**
 * @param phoneNumber the phone number extracted. Empty if we weren't successful in parsing.
 * This value cannot be {@code null}.
 * @param errorCode ErrorType seen when trying to extract phone number.
 * Value is {@link android.telephony.ParsedPhoneNumber#ERROR_TYPE_UNKNOWN}, {@link android.telephony.ParsedPhoneNumber#ERROR_TYPE_NONE}, {@link android.telephony.ParsedPhoneNumber#ERROR_TYPE_FAILED_TO_VALIDATE_EXTRACTED_PHONE_NUMER}, or {@link android.telephony.ParsedPhoneNumber#ERROR_TYPE_NUMBER_PARSE_EXCEPTION}
 * @param isValidPhoneNumber whether or not we succeeded in retrieving the number.
 */

public ParsedPhoneNumber(@android.annotation.NonNull java.lang.String phoneNumber, int errorCode, boolean isValidPhoneNumber) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

/**
 * If no phone number was able to be extracted this will report the
 * failure reason to the user.

 * @return Value is {@link android.telephony.ParsedPhoneNumber#ERROR_TYPE_UNKNOWN}, {@link android.telephony.ParsedPhoneNumber#ERROR_TYPE_NONE}, {@link android.telephony.ParsedPhoneNumber#ERROR_TYPE_FAILED_TO_VALIDATE_EXTRACTED_PHONE_NUMER}, or {@link android.telephony.ParsedPhoneNumber#ERROR_TYPE_NUMBER_PARSE_EXCEPTION}
 */

public int getErrorCode() { throw new RuntimeException("Stub!"); }

/**
 * Parsed phone number.
 *
 * @throws java.lang.IllegalStateException if isValidPhoneNumber is false.

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.lang.String getParsedPhoneNumber() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

/**
 * Whether or not we were able to extract a valid phone number
 */

public boolean isValidPhoneNumber() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/**
 * {@inheritDoc}

 * @param dest This value cannot be {@code null}.
 */

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.telephony.ParsedPhoneNumber> CREATOR;
static { CREATOR = null; }

/**
 * The phone number failed to be validated.
 */

public static final int ERROR_TYPE_FAILED_TO_VALIDATE_EXTRACTED_PHONE_NUMER = 1;

/**
 * No error seen.
 */

public static final int ERROR_TYPE_NONE = 0;

/**
 * There was an error when trying to extract the phone number.
 */

public static final int ERROR_TYPE_NUMBER_PARSE_EXCEPTION = 2;

/**
 * Failed to extract phone number for unknown reason.
 */

public static final int ERROR_TYPE_UNKNOWN = -1;
}

