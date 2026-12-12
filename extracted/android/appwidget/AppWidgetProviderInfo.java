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


package android.appwidget;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class AppWidgetProviderInfo implements android.os.Parcelable {

public AppWidgetProviderInfo() { throw new RuntimeException("Stub!"); }

public AppWidgetProviderInfo(android.os.Parcel in) { throw new RuntimeException("Stub!"); }

public android.appwidget.AppWidgetProviderInfo clone() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ActivityInfo getActivityInfo() { throw new RuntimeException("Stub!"); }

public final android.os.UserHandle getProfile() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final java.lang.CharSequence loadDescription(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

public final android.graphics.drawable.Drawable loadIcon(@android.annotation.NonNull android.content.Context context, int density) { throw new RuntimeException("Stub!"); }

public final java.lang.String loadLabel(android.content.pm.PackageManager packageManager) { throw new RuntimeException("Stub!"); }

public final android.graphics.drawable.Drawable loadPreviewImage(@android.annotation.NonNull android.content.Context context, int density) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.appwidget.AppWidgetProviderInfo> CREATOR;
static { CREATOR = null; }

public static final int RESIZE_BOTH = 3; // 0x3

public static final int RESIZE_HORIZONTAL = 1; // 0x1

public static final int RESIZE_NONE = 0; // 0x0

public static final int RESIZE_VERTICAL = 2; // 0x2

public static final int WIDGET_CATEGORY_HOME_SCREEN = 1; // 0x1

public static final int WIDGET_CATEGORY_KEYGUARD = 2; // 0x2

public static final int WIDGET_CATEGORY_NOT_KEYGUARD = 8; // 0x8

public static final int WIDGET_CATEGORY_SEARCHBOX = 4; // 0x4

public static final int WIDGET_FEATURE_CONFIGURATION_OPTIONAL = 4; // 0x4

public static final int WIDGET_FEATURE_HIDE_FROM_PICKER = 2; // 0x2

public static final int WIDGET_FEATURE_RECONFIGURABLE = 1; // 0x1

public int autoAdvanceViewId;

public android.content.ComponentName configure;

public int descriptionRes;

public int generatedPreviewCategories;

public int icon;

public int initialKeyguardLayout;

public int initialLayout;

@Deprecated public java.lang.String label;

public int maxResizeHeight;

public int maxResizeWidth;

public int minHeight;

public int minResizeHeight;

public int minResizeWidth;

public int minWidth;

public int previewImage;

public int previewLayout;

public android.content.ComponentName provider;

public int resizeMode;

public int targetCellHeight;

public int targetCellWidth;

public int updatePeriodMillis;

public int widgetCategory;

public int widgetFeatures;
}

