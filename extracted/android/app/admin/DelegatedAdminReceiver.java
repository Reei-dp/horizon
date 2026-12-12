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


package android.app.admin;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class DelegatedAdminReceiver extends android.content.BroadcastReceiver {

public DelegatedAdminReceiver() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.String onChoosePrivateKeyAlias(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, int uid, @android.annotation.Nullable android.net.Uri uri, @android.annotation.Nullable java.lang.String alias) { throw new RuntimeException("Stub!"); }

public void onNetworkLogsAvailable(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent, long batchToken, int networkLogsCount) { throw new RuntimeException("Stub!"); }

public final void onReceive(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onSecurityLogsAvailable(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }
}

