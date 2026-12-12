/*
 * Copyright (C) 2010 The Android Open Source Project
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


package android.widget;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class CalendarView extends android.widget.FrameLayout {

public CalendarView(@android.annotation.NonNull android.content.Context context) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public CalendarView(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public CalendarView(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs, int defStyleAttr) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public CalendarView(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.util.AttributeSet attrs, int defStyleAttr, int defStyleRes) { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getAccessibilityClassName() { throw new RuntimeException("Stub!"); }

public long getDate() { throw new RuntimeException("Stub!"); }

public int getDateTextAppearance() { throw new RuntimeException("Stub!"); }

public int getFirstDayOfWeek() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getFocusedMonthDateColor() { throw new RuntimeException("Stub!"); }

public long getMaxDate() { throw new RuntimeException("Stub!"); }

public long getMinDate() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.graphics.drawable.Drawable getSelectedDateVerticalBar() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getSelectedWeekBackgroundColor() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getShowWeekNumber() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getShownWeekCount() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getUnfocusedMonthDateColor() { throw new RuntimeException("Stub!"); }

public int getWeekDayTextAppearance() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getWeekNumberColor() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getWeekSeparatorLineColor() { throw new RuntimeException("Stub!"); }

protected void onConfigurationChanged(android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

public void setDate(long date) { throw new RuntimeException("Stub!"); }

public void setDate(long date, boolean animate, boolean center) { throw new RuntimeException("Stub!"); }

public void setDateTextAppearance(int resourceId) { throw new RuntimeException("Stub!"); }

public void setFirstDayOfWeek(int firstDayOfWeek) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setFocusedMonthDateColor(int color) { throw new RuntimeException("Stub!"); }

public void setMaxDate(long maxDate) { throw new RuntimeException("Stub!"); }

public void setMinDate(long minDate) { throw new RuntimeException("Stub!"); }

public void setOnDateChangeListener(android.widget.CalendarView.OnDateChangeListener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSelectedDateVerticalBar(android.graphics.drawable.Drawable drawable) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSelectedDateVerticalBar(int resourceId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setSelectedWeekBackgroundColor(int color) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setShowWeekNumber(boolean showWeekNumber) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setShownWeekCount(int count) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setUnfocusedMonthDateColor(int color) { throw new RuntimeException("Stub!"); }

public void setWeekDayTextAppearance(int resourceId) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setWeekNumberColor(int color) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setWeekSeparatorLineColor(int color) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnDateChangeListener {

public void onSelectedDayChange(@android.annotation.NonNull android.widget.CalendarView view, int year, int month, int dayOfMonth);
}

}

