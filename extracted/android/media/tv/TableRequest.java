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


package android.media.tv;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class TableRequest extends android.media.tv.BroadcastInfoRequest implements android.os.Parcelable {

public TableRequest(int requestId, int option, int tableId, int tableName, int version) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public int getTableId() { throw new RuntimeException("Stub!"); }

public int getTableName() { throw new RuntimeException("Stub!"); }

public int getVersion() { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.media.tv.TableRequest> CREATOR;
static { CREATOR = null; }

public static final int TABLE_NAME_BAT = 4; // 0x4

public static final int TABLE_NAME_CAT = 2; // 0x2

public static final int TABLE_NAME_EIT = 6; // 0x6

public static final int TABLE_NAME_NIT = 3; // 0x3

public static final int TABLE_NAME_PAT = 0; // 0x0

public static final int TABLE_NAME_PMT = 1; // 0x1

public static final int TABLE_NAME_SDT = 5; // 0x5

public static final int TABLE_NAME_SIT = 9; // 0x9

public static final int TABLE_NAME_TDT = 7; // 0x7

public static final int TABLE_NAME_TOT = 8; // 0x8
}

