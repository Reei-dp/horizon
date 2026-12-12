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


package android.health.connect;


/**
 * Response for {@link android.health.connect.HealthConnectManager#insertRecords HealthConnectManager.insertRecords}. The response contains records in same
 * order as records in {@link android.health.connect.HealthConnectManager#insertRecords HealthConnectManager.insertRecords}
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class InsertRecordsResponse {

InsertRecordsResponse() { throw new RuntimeException("Stub!"); }

/**
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.util.List<android.health.connect.datatypes.Record> getRecords() { throw new RuntimeException("Stub!"); }
}

