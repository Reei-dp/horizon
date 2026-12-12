/**
 * Copyright (C) 2014 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy
 * of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */

package android.app.usage;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class UsageEvents implements android.os.Parcelable {

UsageEvents() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean getNextEvent(android.app.usage.UsageEvents.Event eventOut) { throw new RuntimeException("Stub!"); }

public boolean hasNextEvent() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.usage.UsageEvents> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Event {

public Event() { throw new RuntimeException("Stub!"); }

public int getAppStandbyBucket() { throw new RuntimeException("Stub!"); }

public java.lang.String getClassName() { throw new RuntimeException("Stub!"); }

public android.content.res.Configuration getConfiguration() { throw new RuntimeException("Stub!"); }

public int getEventType() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.PersistableBundle getExtras() { throw new RuntimeException("Stub!"); }

public java.lang.String getPackageName() { throw new RuntimeException("Stub!"); }

public java.lang.String getShortcutId() { throw new RuntimeException("Stub!"); }

public long getTimeStamp() { throw new RuntimeException("Stub!"); }

public static final int ACTIVITY_PAUSED = 2; // 0x2

public static final int ACTIVITY_RESUMED = 1; // 0x1

public static final int ACTIVITY_STOPPED = 23; // 0x17

public static final int CONFIGURATION_CHANGE = 5; // 0x5

public static final int DEVICE_SHUTDOWN = 26; // 0x1a

public static final int DEVICE_STARTUP = 27; // 0x1b

public static final int FOREGROUND_SERVICE_START = 19; // 0x13

public static final int FOREGROUND_SERVICE_STOP = 20; // 0x14

public static final int KEYGUARD_HIDDEN = 18; // 0x12

public static final int KEYGUARD_SHOWN = 17; // 0x11

@Deprecated public static final int MOVE_TO_BACKGROUND = 2; // 0x2

@Deprecated public static final int MOVE_TO_FOREGROUND = 1; // 0x1

public static final int NONE = 0; // 0x0

public static final int SCREEN_INTERACTIVE = 15; // 0xf

public static final int SCREEN_NON_INTERACTIVE = 16; // 0x10

public static final int SHORTCUT_INVOCATION = 8; // 0x8

public static final int STANDBY_BUCKET_CHANGED = 11; // 0xb

public static final int USER_INTERACTION = 7; // 0x7
}

}

