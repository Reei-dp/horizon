/*
 * Copyright (C) 2018 The Android Open Source Project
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

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class MbmsGroupCallSession implements java.lang.AutoCloseable {

MbmsGroupCallSession() { throw new RuntimeException("Stub!"); }

public void close() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public static android.telephony.MbmsGroupCallSession create(@android.annotation.NonNull android.content.Context context, int subscriptionId, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.telephony.mbms.MbmsGroupCallSessionCallback callback) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public static android.telephony.MbmsGroupCallSession create(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.telephony.mbms.MbmsGroupCallSessionCallback callback) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.telephony.mbms.GroupCall startGroupCall(long tmgi, @android.annotation.NonNull java.util.List<java.lang.Integer> saiList, @android.annotation.NonNull java.util.List<java.lang.Integer> frequencyList, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.telephony.mbms.GroupCallCallback callback) { throw new RuntimeException("Stub!"); }
}

