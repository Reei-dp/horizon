/*
 * Copyright (c) 2019 The Android Open Source Project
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


package android.telephony.ims;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ImsException extends java.lang.Exception {

ImsException() { throw new RuntimeException("Stub!"); }

public int getCode() { throw new RuntimeException("Stub!"); }

public static final int CODE_ERROR_INVALID_SUBSCRIPTION = 3; // 0x3

public static final int CODE_ERROR_SERVICE_UNAVAILABLE = 1; // 0x1

public static final int CODE_ERROR_UNSPECIFIED = 0; // 0x0

public static final int CODE_ERROR_UNSUPPORTED_OPERATION = 2; // 0x2
}

