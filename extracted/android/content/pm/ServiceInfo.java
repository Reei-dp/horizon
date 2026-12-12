/*
 * Copyright (C) 2007 The Android Open Source Project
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


package android.content.pm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ServiceInfo extends android.content.pm.ComponentInfo implements android.os.Parcelable {

public ServiceInfo() { throw new RuntimeException("Stub!"); }

public ServiceInfo(android.content.pm.ServiceInfo orig) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public void dump(android.util.Printer pw, java.lang.String prefix) { throw new RuntimeException("Stub!"); }

public int getForegroundServiceType() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int parcelableFlags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.pm.ServiceInfo> CREATOR;
static { CREATOR = null; }

public static final int FLAG_ALLOW_SHARED_ISOLATED_PROCESS = 16; // 0x10

public static final int FLAG_EXTERNAL_SERVICE = 4; // 0x4

public static final int FLAG_ISOLATED_PROCESS = 2; // 0x2

public static final int FLAG_SINGLE_USER = 1073741824; // 0x40000000

public static final int FLAG_STOP_WITH_TASK = 1; // 0x1

public static final int FLAG_USE_APP_ZYGOTE = 8; // 0x8

public static final int FOREGROUND_SERVICE_TYPE_CAMERA = 64; // 0x40

public static final int FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE = 16; // 0x10

public static final int FOREGROUND_SERVICE_TYPE_DATA_SYNC = 1; // 0x1

public static final int FOREGROUND_SERVICE_TYPE_HEALTH = 256; // 0x100

public static final int FOREGROUND_SERVICE_TYPE_LOCATION = 8; // 0x8

public static final int FOREGROUND_SERVICE_TYPE_MANIFEST = -1; // 0xffffffff

public static final int FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK = 2; // 0x2

public static final int FOREGROUND_SERVICE_TYPE_MEDIA_PROCESSING = 8192; // 0x2000

public static final int FOREGROUND_SERVICE_TYPE_MEDIA_PROJECTION = 32; // 0x20

public static final int FOREGROUND_SERVICE_TYPE_MICROPHONE = 128; // 0x80

@Deprecated public static final int FOREGROUND_SERVICE_TYPE_NONE = 0; // 0x0

public static final int FOREGROUND_SERVICE_TYPE_PHONE_CALL = 4; // 0x4

public static final int FOREGROUND_SERVICE_TYPE_REMOTE_MESSAGING = 512; // 0x200

public static final int FOREGROUND_SERVICE_TYPE_SHORT_SERVICE = 2048; // 0x800

public static final int FOREGROUND_SERVICE_TYPE_SPECIAL_USE = 1073741824; // 0x40000000

public static final int FOREGROUND_SERVICE_TYPE_SYSTEM_EXEMPTED = 1024; // 0x400

public int flags;

public java.lang.String permission;
}

