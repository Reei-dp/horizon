/*
 * Copyright (C) 2006 The Android Open Source Project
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


package android.text.format;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class Time {

@Deprecated
public Time() { throw new RuntimeException("Stub!"); }

@Deprecated
public Time(android.text.format.Time other) { throw new RuntimeException("Stub!"); }

@Deprecated
public Time(java.lang.String timezoneId) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean after(android.text.format.Time that) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean before(android.text.format.Time that) { throw new RuntimeException("Stub!"); }

@Deprecated
public void clear(java.lang.String timezoneId) { throw new RuntimeException("Stub!"); }

@Deprecated
public static int compare(android.text.format.Time a, android.text.format.Time b) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String format(java.lang.String format) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String format2445() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String format3339(boolean allDay) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getActualMaximum(int field) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String getCurrentTimezone() { throw new RuntimeException("Stub!"); }

@Deprecated
public static int getJulianDay(long millis, long gmtoffSeconds) { throw new RuntimeException("Stub!"); }

@Deprecated
public static int getJulianMondayFromWeeksSinceEpoch(int week) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getWeekNumber() { throw new RuntimeException("Stub!"); }

@Deprecated
public static int getWeeksSinceEpochFromJulianDay(int julianDay, int firstDayOfWeek) { throw new RuntimeException("Stub!"); }

@Deprecated
public static boolean isEpoch(android.text.format.Time time) { throw new RuntimeException("Stub!"); }

@Deprecated
public long normalize(boolean ignoreDst) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean parse(java.lang.String s) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean parse3339(java.lang.String s) { throw new RuntimeException("Stub!"); }

@Deprecated
public void set(android.text.format.Time that) { throw new RuntimeException("Stub!"); }

@Deprecated
public void set(int monthDay, int month, int year) { throw new RuntimeException("Stub!"); }

@Deprecated
public void set(int second, int minute, int hour, int monthDay, int month, int year) { throw new RuntimeException("Stub!"); }

@Deprecated
public void set(long millis) { throw new RuntimeException("Stub!"); }

@Deprecated
public long setJulianDay(int julianDay) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setToNow() { throw new RuntimeException("Stub!"); }

@Deprecated
public void switchTimezone(java.lang.String timezone) { throw new RuntimeException("Stub!"); }

@Deprecated
public long toMillis(boolean ignoreDst) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int EPOCH_JULIAN_DAY = 2440588; // 0x253d8c

@Deprecated public static final int FRIDAY = 5; // 0x5

@Deprecated public static final int HOUR = 3; // 0x3

@Deprecated public static final int MINUTE = 2; // 0x2

@Deprecated public static final int MONDAY = 1; // 0x1

@Deprecated public static final int MONDAY_BEFORE_JULIAN_EPOCH = 2440585; // 0x253d89

@Deprecated public static final int MONTH = 5; // 0x5

@Deprecated public static final int MONTH_DAY = 4; // 0x4

@Deprecated public static final int SATURDAY = 6; // 0x6

@Deprecated public static final int SECOND = 1; // 0x1

@Deprecated public static final int SUNDAY = 0; // 0x0

@Deprecated public static final int THURSDAY = 4; // 0x4

@Deprecated public static final java.lang.String TIMEZONE_UTC = "UTC";

@Deprecated public static final int TUESDAY = 2; // 0x2

@Deprecated public static final int WEDNESDAY = 3; // 0x3

@Deprecated public static final int WEEK_DAY = 7; // 0x7

@Deprecated public static final int WEEK_NUM = 9; // 0x9

@Deprecated public static final int YEAR = 6; // 0x6

@Deprecated public static final int YEAR_DAY = 8; // 0x8

@Deprecated public boolean allDay;

@Deprecated public long gmtoff;

@Deprecated public int hour;

@Deprecated public int isDst;

@Deprecated public int minute;

@Deprecated public int month;

@Deprecated public int monthDay;

@Deprecated public int second;

@Deprecated public java.lang.String timezone;

@Deprecated public int weekDay;

@Deprecated public int year;

@Deprecated public int yearDay;
}

