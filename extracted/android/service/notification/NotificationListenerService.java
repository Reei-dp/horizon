/*
 * Copyright (C) 2013 The Android Open Source Project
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


package android.service.notification;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class NotificationListenerService extends android.app.Service {

public NotificationListenerService() { throw new RuntimeException("Stub!"); }

protected void attachBaseContext(android.content.Context base) { throw new RuntimeException("Stub!"); }

public final void cancelAllNotifications() { throw new RuntimeException("Stub!"); }

public final void cancelNotification(java.lang.String key) { throw new RuntimeException("Stub!"); }

@Deprecated
public final void cancelNotification(java.lang.String pkg, java.lang.String tag, int id) { throw new RuntimeException("Stub!"); }

public final void cancelNotifications(java.lang.String[] keys) { throw new RuntimeException("Stub!"); }

public final void clearRequestedListenerHints() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.app.NotificationChannel createConversationNotificationChannelForPackage(@android.annotation.NonNull java.lang.String pkg, @android.annotation.NonNull android.os.UserHandle user, @android.annotation.NonNull java.lang.String parentChannelId, @android.annotation.NonNull java.lang.String conversationId) { throw new RuntimeException("Stub!"); }

public android.service.notification.StatusBarNotification[] getActiveNotifications() { throw new RuntimeException("Stub!"); }

public android.service.notification.StatusBarNotification[] getActiveNotifications(java.lang.String[] keys) { throw new RuntimeException("Stub!"); }

public final int getCurrentInterruptionFilter() { throw new RuntimeException("Stub!"); }

public final int getCurrentListenerHints() { throw new RuntimeException("Stub!"); }

public android.service.notification.NotificationListenerService.RankingMap getCurrentRanking() { throw new RuntimeException("Stub!"); }

public final java.util.List<android.app.NotificationChannelGroup> getNotificationChannelGroups(@android.annotation.NonNull java.lang.String pkg, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public final java.util.List<android.app.NotificationChannel> getNotificationChannels(@android.annotation.NonNull java.lang.String pkg, @android.annotation.NonNull android.os.UserHandle user) { throw new RuntimeException("Stub!"); }

public final android.service.notification.StatusBarNotification[] getSnoozedNotifications() { throw new RuntimeException("Stub!"); }

public final void migrateNotificationFilter(int defaultTypes, @android.annotation.Nullable java.util.List<java.lang.String> disallowedPkgs) { throw new RuntimeException("Stub!"); }

public android.os.IBinder onBind(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onDestroy() { throw new RuntimeException("Stub!"); }

public void onInterruptionFilterChanged(int interruptionFilter) { throw new RuntimeException("Stub!"); }

public void onListenerConnected() { throw new RuntimeException("Stub!"); }

public void onListenerDisconnected() { throw new RuntimeException("Stub!"); }

public void onListenerHintsChanged(int hints) { throw new RuntimeException("Stub!"); }

public void onNotificationChannelGroupModified(java.lang.String pkg, android.os.UserHandle user, android.app.NotificationChannelGroup group, int modificationType) { throw new RuntimeException("Stub!"); }

public void onNotificationChannelModified(java.lang.String pkg, android.os.UserHandle user, android.app.NotificationChannel channel, int modificationType) { throw new RuntimeException("Stub!"); }

public void onNotificationPosted(android.service.notification.StatusBarNotification sbn) { throw new RuntimeException("Stub!"); }

public void onNotificationPosted(android.service.notification.StatusBarNotification sbn, android.service.notification.NotificationListenerService.RankingMap rankingMap) { throw new RuntimeException("Stub!"); }

public void onNotificationRankingUpdate(android.service.notification.NotificationListenerService.RankingMap rankingMap) { throw new RuntimeException("Stub!"); }

public void onNotificationRemoved(android.service.notification.StatusBarNotification sbn) { throw new RuntimeException("Stub!"); }

public void onNotificationRemoved(android.service.notification.StatusBarNotification sbn, android.service.notification.NotificationListenerService.RankingMap rankingMap) { throw new RuntimeException("Stub!"); }

public void onNotificationRemoved(android.service.notification.StatusBarNotification sbn, android.service.notification.NotificationListenerService.RankingMap rankingMap, int reason) { throw new RuntimeException("Stub!"); }

public void onSilentStatusBarIconsVisibilityChanged(boolean hideSilentStatusIcons) { throw new RuntimeException("Stub!"); }

public final void requestInterruptionFilter(int interruptionFilter) { throw new RuntimeException("Stub!"); }

public final void requestListenerHints(int hints) { throw new RuntimeException("Stub!"); }

public static void requestRebind(android.content.ComponentName componentName) { throw new RuntimeException("Stub!"); }

public final void requestUnbind() { throw new RuntimeException("Stub!"); }

public static void requestUnbind(@android.annotation.NonNull android.content.ComponentName componentName) { throw new RuntimeException("Stub!"); }

public final void setNotificationsShown(java.lang.String[] keys) { throw new RuntimeException("Stub!"); }

public final void snoozeNotification(java.lang.String key, long durationMs) { throw new RuntimeException("Stub!"); }

public final void updateNotificationChannel(@android.annotation.NonNull java.lang.String pkg, @android.annotation.NonNull android.os.UserHandle user, @android.annotation.NonNull android.app.NotificationChannel channel) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_SETTINGS_HOME = "android.service.notification.action.SETTINGS_HOME";

public static final int FLAG_FILTER_TYPE_ALERTING = 2; // 0x2

public static final int FLAG_FILTER_TYPE_CONVERSATIONS = 1; // 0x1

public static final int FLAG_FILTER_TYPE_ONGOING = 8; // 0x8

public static final int FLAG_FILTER_TYPE_SILENT = 4; // 0x4

public static final int HINT_HOST_DISABLE_CALL_EFFECTS = 4; // 0x4

public static final int HINT_HOST_DISABLE_EFFECTS = 1; // 0x1

public static final int HINT_HOST_DISABLE_NOTIFICATION_EFFECTS = 2; // 0x2

public static final int INTERRUPTION_FILTER_ALARMS = 4; // 0x4

public static final int INTERRUPTION_FILTER_ALL = 1; // 0x1

public static final int INTERRUPTION_FILTER_NONE = 3; // 0x3

public static final int INTERRUPTION_FILTER_PRIORITY = 2; // 0x2

public static final int INTERRUPTION_FILTER_UNKNOWN = 0; // 0x0

public static final java.lang.String META_DATA_DEFAULT_AUTOBIND = "android.service.notification.default_autobind_listenerservice";

public static final java.lang.String META_DATA_DEFAULT_FILTER_TYPES = "android.service.notification.default_filter_types";

public static final java.lang.String META_DATA_DISABLED_FILTER_TYPES = "android.service.notification.disabled_filter_types";

public static final int NOTIFICATION_CHANNEL_OR_GROUP_ADDED = 1; // 0x1

public static final int NOTIFICATION_CHANNEL_OR_GROUP_DELETED = 3; // 0x3

public static final int NOTIFICATION_CHANNEL_OR_GROUP_UPDATED = 2; // 0x2

public static final int REASON_APP_CANCEL = 8; // 0x8

public static final int REASON_APP_CANCEL_ALL = 9; // 0x9

public static final int REASON_ASSISTANT_CANCEL = 22; // 0x16

public static final int REASON_CANCEL = 2; // 0x2

public static final int REASON_CANCEL_ALL = 3; // 0x3

public static final int REASON_CHANNEL_BANNED = 17; // 0x11

public static final int REASON_CHANNEL_REMOVED = 20; // 0x14

public static final int REASON_CLEAR_DATA = 21; // 0x15

public static final int REASON_CLICK = 1; // 0x1

public static final int REASON_ERROR = 4; // 0x4

public static final int REASON_GROUP_OPTIMIZATION = 13; // 0xd

public static final int REASON_GROUP_SUMMARY_CANCELED = 12; // 0xc

public static final int REASON_LISTENER_CANCEL = 10; // 0xa

public static final int REASON_LISTENER_CANCEL_ALL = 11; // 0xb

public static final int REASON_LOCKDOWN = 23; // 0x17

public static final int REASON_PACKAGE_BANNED = 7; // 0x7

public static final int REASON_PACKAGE_CHANGED = 5; // 0x5

public static final int REASON_PACKAGE_SUSPENDED = 14; // 0xe

public static final int REASON_PROFILE_TURNED_OFF = 15; // 0xf

public static final int REASON_SNOOZED = 18; // 0x12

public static final int REASON_TIMEOUT = 19; // 0x13

public static final int REASON_UNAUTOBUNDLED = 16; // 0x10

public static final int REASON_USER_STOPPED = 6; // 0x6

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.SERVICE_ACTION) public static final java.lang.String SERVICE_INTERFACE = "android.service.notification.NotificationListenerService";

@Deprecated public static final int SUPPRESSED_EFFECT_SCREEN_OFF = 1; // 0x1

@Deprecated public static final int SUPPRESSED_EFFECT_SCREEN_ON = 2; // 0x2
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Ranking {

public Ranking() { throw new RuntimeException("Stub!"); }

public boolean canBubble() { throw new RuntimeException("Stub!"); }

public boolean canShowBadge() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public android.app.NotificationChannel getChannel() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.pm.ShortcutInfo getConversationShortcutInfo() { throw new RuntimeException("Stub!"); }

public int getImportance() { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence getImportanceExplanation() { throw new RuntimeException("Stub!"); }

public java.lang.String getKey() { throw new RuntimeException("Stub!"); }

public long getLastAudiblyAlertedMillis() { throw new RuntimeException("Stub!"); }

public int getLockscreenVisibilityOverride() { throw new RuntimeException("Stub!"); }

public java.lang.String getOverrideGroupKey() { throw new RuntimeException("Stub!"); }

public int getRank() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.app.Notification.Action> getSmartActions() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<java.lang.CharSequence> getSmartReplies() { throw new RuntimeException("Stub!"); }

public int getSuppressedVisualEffects() { throw new RuntimeException("Stub!"); }

public int getUserSentiment() { throw new RuntimeException("Stub!"); }

public boolean isAmbient() { throw new RuntimeException("Stub!"); }

public boolean isConversation() { throw new RuntimeException("Stub!"); }

public boolean isSuspended() { throw new RuntimeException("Stub!"); }

public boolean matchesInterruptionFilter() { throw new RuntimeException("Stub!"); }

public static final int USER_SENTIMENT_NEGATIVE = -1; // 0xffffffff

public static final int USER_SENTIMENT_NEUTRAL = 0; // 0x0

public static final int USER_SENTIMENT_POSITIVE = 1; // 0x1

public static final int VISIBILITY_NO_OVERRIDE = -1000; // 0xfffffc18
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class RankingMap implements android.os.Parcelable {

RankingMap() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public boolean equals(@android.annotation.Nullable java.lang.Object o) { throw new RuntimeException("Stub!"); }

public java.lang.String[] getOrderedKeys() { throw new RuntimeException("Stub!"); }

public boolean getRanking(java.lang.String key, android.service.notification.NotificationListenerService.Ranking outRanking) { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.service.notification.NotificationListenerService.RankingMap> CREATOR;
static { CREATOR = null; }
}

}

