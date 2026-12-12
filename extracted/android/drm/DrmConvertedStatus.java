/*
 * Copyright (C) 2010 The Android Open Source Project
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


package android.drm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class DrmConvertedStatus {

@Deprecated
public DrmConvertedStatus(int statusCode, byte[] convertedData, int offset) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int STATUS_ERROR = 3; // 0x3

@Deprecated public static final int STATUS_INPUTDATA_ERROR = 2; // 0x2

@Deprecated public static final int STATUS_OK = 1; // 0x1

@Deprecated public final byte[] convertedData;
{ convertedData = null; }

@Deprecated public final int offset;
{ offset = 0; }

@Deprecated public final int statusCode;
{ statusCode = 0; }
}

