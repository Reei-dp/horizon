/*
 * Copyright (C) 2012 The Android Open Source Project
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


package android.util.proto;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ProtoOutputStream {

public ProtoOutputStream() { throw new RuntimeException("Stub!"); }

public ProtoOutputStream(int chunkSize) { throw new RuntimeException("Stub!"); }

public ProtoOutputStream(@android.annotation.NonNull java.io.OutputStream stream) { throw new RuntimeException("Stub!"); }

public static int checkFieldId(long fieldId, long expectedFlags) { throw new RuntimeException("Stub!"); }

public void dump(@android.annotation.NonNull java.lang.String tag) { throw new RuntimeException("Stub!"); }

public void end(long token) { throw new RuntimeException("Stub!"); }

public void flush() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public byte[] getBytes() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public static java.lang.String getFieldCountString(long fieldCount) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static java.lang.String getFieldIdString(long fieldId) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public static java.lang.String getFieldTypeString(long fieldType) { throw new RuntimeException("Stub!"); }

public int getRawSize() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public static java.lang.String getWireTypeString(int wireType) { throw new RuntimeException("Stub!"); }

public static long makeFieldId(int id, long fieldFlags) { throw new RuntimeException("Stub!"); }

public static long makeToken(int tagSize, boolean repeated, int depth, int objectId, int offset) { throw new RuntimeException("Stub!"); }

public long start(long fieldId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static java.lang.String token2String(long token) { throw new RuntimeException("Stub!"); }

public void write(long fieldId, boolean val) { throw new RuntimeException("Stub!"); }

public void write(long fieldId, @android.annotation.Nullable byte[] val) { throw new RuntimeException("Stub!"); }

public void write(long fieldId, double val) { throw new RuntimeException("Stub!"); }

public void write(long fieldId, float val) { throw new RuntimeException("Stub!"); }

public void write(long fieldId, int val) { throw new RuntimeException("Stub!"); }

public void write(long fieldId, @android.annotation.Nullable java.lang.String val) { throw new RuntimeException("Stub!"); }

public void write(long fieldId, long val) { throw new RuntimeException("Stub!"); }

public void writeTag(int id, int wireType) { throw new RuntimeException("Stub!"); }

public static final long FIELD_COUNT_MASK = 16492674416640L; // 0xf0000000000L

public static final long FIELD_COUNT_PACKED = 5497558138880L; // 0x50000000000L

public static final long FIELD_COUNT_REPEATED = 2199023255552L; // 0x20000000000L

public static final int FIELD_COUNT_SHIFT = 40; // 0x28

public static final long FIELD_COUNT_SINGLE = 1099511627776L; // 0x10000000000L

public static final long FIELD_COUNT_UNKNOWN = 0L; // 0x0L

public static final int FIELD_ID_SHIFT = 3; // 0x3

public static final long FIELD_TYPE_BOOL = 34359738368L; // 0x800000000L

public static final long FIELD_TYPE_BYTES = 51539607552L; // 0xc00000000L

public static final long FIELD_TYPE_DOUBLE = 4294967296L; // 0x100000000L

public static final long FIELD_TYPE_ENUM = 60129542144L; // 0xe00000000L

public static final long FIELD_TYPE_FIXED32 = 30064771072L; // 0x700000000L

public static final long FIELD_TYPE_FIXED64 = 25769803776L; // 0x600000000L

public static final long FIELD_TYPE_FLOAT = 8589934592L; // 0x200000000L

public static final long FIELD_TYPE_INT32 = 21474836480L; // 0x500000000L

public static final long FIELD_TYPE_INT64 = 12884901888L; // 0x300000000L

public static final long FIELD_TYPE_MASK = 1095216660480L; // 0xff00000000L

public static final long FIELD_TYPE_MESSAGE = 47244640256L; // 0xb00000000L

public static final long FIELD_TYPE_SFIXED32 = 64424509440L; // 0xf00000000L

public static final long FIELD_TYPE_SFIXED64 = 68719476736L; // 0x1000000000L

public static final int FIELD_TYPE_SHIFT = 32; // 0x20

public static final long FIELD_TYPE_SINT32 = 73014444032L; // 0x1100000000L

public static final long FIELD_TYPE_SINT64 = 77309411328L; // 0x1200000000L

public static final long FIELD_TYPE_STRING = 38654705664L; // 0x900000000L

public static final long FIELD_TYPE_UINT32 = 55834574848L; // 0xd00000000L

public static final long FIELD_TYPE_UINT64 = 17179869184L; // 0x400000000L

public static final int WIRE_TYPE_END_GROUP = 4; // 0x4

public static final int WIRE_TYPE_FIXED32 = 5; // 0x5

public static final int WIRE_TYPE_FIXED64 = 1; // 0x1

public static final int WIRE_TYPE_LENGTH_DELIMITED = 2; // 0x2

public static final int WIRE_TYPE_MASK = 7; // 0x7

public static final int WIRE_TYPE_START_GROUP = 3; // 0x3

public static final int WIRE_TYPE_VARINT = 0; // 0x0
}

