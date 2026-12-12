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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class AlarmManager {

AlarmManager() { throw new RuntimeException("Stub!"); }

public boolean canScheduleExactAlarms() { throw new RuntimeException("Stub!"); }

public void cancel(@android.annotation.NonNull android.app.AlarmManager.OnAlarmListener listener) { throw new RuntimeException("Stub!"); }

public void cancel(@android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void cancelAll() { throw new RuntimeException("Stub!"); }

public android.app.AlarmManager.AlarmClockInfo getNextAlarmClock() { throw new RuntimeException("Stub!"); }

public void set(int type, long triggerAtMillis, @android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void set(int type, long triggerAtMillis, @android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull android.app.AlarmManager.OnAlarmListener listener, @android.annotation.Nullable android.os.Handler targetHandler) { throw new RuntimeException("Stub!"); }

public void setAlarmClock(@android.annotation.NonNull android.app.AlarmManager.AlarmClockInfo info, @android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void setAndAllowWhileIdle(int type, long triggerAtMillis, @android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void setExact(int type, long triggerAtMillis, @android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void setExact(int type, long triggerAtMillis, @android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull android.app.AlarmManager.OnAlarmListener listener, @android.annotation.Nullable android.os.Handler targetHandler) { throw new RuntimeException("Stub!"); }

public void setExactAndAllowWhileIdle(int type, long triggerAtMillis, @android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void setInexactRepeating(int type, long triggerAtMillis, long intervalMillis, @android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void setRepeating(int type, long triggerAtMillis, long intervalMillis, @android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void setTime(long millis) { throw new RuntimeException("Stub!"); }

public void setTimeZone(java.lang.String timeZone) { throw new RuntimeException("Stub!"); }

public void setWindow(int type, long windowStartMillis, long windowLengthMillis, @android.annotation.NonNull android.app.PendingIntent operation) { throw new RuntimeException("Stub!"); }

public void setWindow(int type, long windowStartMillis, long windowLengthMillis, @android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull android.app.AlarmManager.OnAlarmListener listener, @android.annotation.Nullable android.os.Handler targetHandler) { throw new RuntimeException("Stub!"); }

public void setWindow(int type, long windowStartMillis, long windowLengthMillis, @android.annotation.Nullable java.lang.String tag, @android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.app.AlarmManager.OnAlarmListener listener) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_NEXT_ALARM_CLOCK_CHANGED = "android.app.action.NEXT_ALARM_CLOCK_CHANGED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED = "android.app.action.SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED";

public static final int ELAPSED_REALTIME = 3; // 0x3

public static final int ELAPSED_REALTIME_WAKEUP = 2; // 0x2

public static final long INTERVAL_DAY = 86400000L; // 0x5265c00L

public static final long INTERVAL_FIFTEEN_MINUTES = 900000L; // 0xdbba0L

public static final long INTERVAL_HALF_DAY = 43200000L; // 0x2932e00L

public static final long INTERVAL_HALF_HOUR = 1800000L; // 0x1b7740L

public static final long INTERVAL_HOUR = 3600000L; // 0x36ee80L

public static final int RTC = 1; // 0x1

public static final int RTC_WAKEUP = 0; // 0x0
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class AlarmClockInfo implements android.os.Parcelable {

public AlarmClockInfo(long triggerTime, android.app.PendingIntent showIntent) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public android.app.PendingIntent getShowIntent() { throw new RuntimeException("Stub!"); }

public long getTriggerTime() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.AlarmManager.AlarmClockInfo> CREATOR;
static { CREATOR = null; }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnAlarmListener {

public void onAlarm();
}

}

