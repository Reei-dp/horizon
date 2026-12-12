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
public class DateUtils {

public DateUtils() { throw new RuntimeException("Stub!"); }

public static java.util.Formatter formatDateRange(android.content.Context context, java.util.Formatter formatter, long startMillis, long endMillis, int flags) { throw new RuntimeException("Stub!"); }

public static java.util.Formatter formatDateRange(android.content.Context context, java.util.Formatter formatter, long startMillis, long endMillis, int flags, java.lang.String timeZone) { throw new RuntimeException("Stub!"); }

public static java.lang.String formatDateRange(android.content.Context context, long startMillis, long endMillis, int flags) { throw new RuntimeException("Stub!"); }

public static java.lang.String formatDateTime(android.content.Context context, long millis, int flags) { throw new RuntimeException("Stub!"); }

public static java.lang.String formatElapsedTime(java.lang.StringBuilder recycle, long elapsedSeconds) { throw new RuntimeException("Stub!"); }

public static java.lang.String formatElapsedTime(long elapsedSeconds) { throw new RuntimeException("Stub!"); }

public static final java.lang.CharSequence formatSameDayTime(long then, long now, int dateStyle, int timeStyle) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String getAMPMString(int ampm) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String getDayOfWeekString(int dayOfWeek, int abbrev) { throw new RuntimeException("Stub!"); }

@Deprecated
public static java.lang.String getMonthString(int month, int abbrev) { throw new RuntimeException("Stub!"); }

public static java.lang.CharSequence getRelativeDateTimeString(android.content.Context c, long time, long minResolution, long transitionResolution, int flags) { throw new RuntimeException("Stub!"); }

public static java.lang.CharSequence getRelativeTimeSpanString(android.content.Context c, long millis) { throw new RuntimeException("Stub!"); }

public static java.lang.CharSequence getRelativeTimeSpanString(android.content.Context c, long millis, boolean withPreposition) { throw new RuntimeException("Stub!"); }

public static java.lang.CharSequence getRelativeTimeSpanString(long startTime) { throw new RuntimeException("Stub!"); }

public static java.lang.CharSequence getRelativeTimeSpanString(long time, long now, long minResolution) { throw new RuntimeException("Stub!"); }

public static java.lang.CharSequence getRelativeTimeSpanString(long time, long now, long minResolution, int flags) { throw new RuntimeException("Stub!"); }

public static boolean isToday(long when) { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String ABBREV_MONTH_FORMAT = "%b";

public static final java.lang.String ABBREV_WEEKDAY_FORMAT = "%a";

public static final long DAY_IN_MILLIS = 86400000L; // 0x5265c00L

@Deprecated public static final int FORMAT_12HOUR = 64; // 0x40

@Deprecated public static final int FORMAT_24HOUR = 128; // 0x80

public static final int FORMAT_ABBREV_ALL = 524288; // 0x80000

public static final int FORMAT_ABBREV_MONTH = 65536; // 0x10000

public static final int FORMAT_ABBREV_RELATIVE = 262144; // 0x40000

public static final int FORMAT_ABBREV_TIME = 16384; // 0x4000

public static final int FORMAT_ABBREV_WEEKDAY = 32768; // 0x8000

@Deprecated public static final int FORMAT_CAP_AMPM = 256; // 0x100

@Deprecated public static final int FORMAT_CAP_MIDNIGHT = 4096; // 0x1000

@Deprecated public static final int FORMAT_CAP_NOON = 1024; // 0x400

@Deprecated public static final int FORMAT_CAP_NOON_MIDNIGHT = 5120; // 0x1400

public static final int FORMAT_NO_MIDNIGHT = 2048; // 0x800

public static final int FORMAT_NO_MONTH_DAY = 32; // 0x20

public static final int FORMAT_NO_NOON = 512; // 0x200

@Deprecated public static final int FORMAT_NO_NOON_MIDNIGHT = 2560; // 0xa00

public static final int FORMAT_NO_YEAR = 8; // 0x8

public static final int FORMAT_NUMERIC_DATE = 131072; // 0x20000

public static final int FORMAT_SHOW_DATE = 16; // 0x10

public static final int FORMAT_SHOW_TIME = 1; // 0x1

public static final int FORMAT_SHOW_WEEKDAY = 2; // 0x2

public static final int FORMAT_SHOW_YEAR = 4; // 0x4

@Deprecated public static final int FORMAT_UTC = 8192; // 0x2000

public static final long HOUR_IN_MILLIS = 3600000L; // 0x36ee80L

@Deprecated public static final java.lang.String HOUR_MINUTE_24 = "%H:%M";

@Deprecated public static final int LENGTH_LONG = 10; // 0xa

@Deprecated public static final int LENGTH_MEDIUM = 20; // 0x14

@Deprecated public static final int LENGTH_SHORT = 30; // 0x1e

@Deprecated public static final int LENGTH_SHORTER = 40; // 0x28

@Deprecated public static final int LENGTH_SHORTEST = 50; // 0x32

public static final long MINUTE_IN_MILLIS = 60000L; // 0xea60L

public static final java.lang.String MONTH_DAY_FORMAT = "%-d";

public static final java.lang.String MONTH_FORMAT = "%B";

public static final java.lang.String NUMERIC_MONTH_FORMAT = "%m";

public static final long SECOND_IN_MILLIS = 1000L; // 0x3e8L

public static final java.lang.String WEEKDAY_FORMAT = "%A";

public static final long WEEK_IN_MILLIS = 604800000L; // 0x240c8400L

public static final java.lang.String YEAR_FORMAT = "%Y";

public static final java.lang.String YEAR_FORMAT_TWO_DIGITS = "%g";

@Deprecated public static final long YEAR_IN_MILLIS = 31449600000L; // 0x7528ad000L

@Deprecated public static final int[] sameMonthTable;
static { sameMonthTable = null; }

@Deprecated public static final int[] sameYearTable;
static { sameYearTable = null; }
}

