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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class DownloadManager {

DownloadManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public long addCompletedDownload(java.lang.String title, java.lang.String description, boolean isMediaScannerScannable, java.lang.String mimeType, java.lang.String path, long length, boolean showNotification) { throw new RuntimeException("Stub!"); }

@Deprecated
public long addCompletedDownload(java.lang.String title, java.lang.String description, boolean isMediaScannerScannable, java.lang.String mimeType, java.lang.String path, long length, boolean showNotification, android.net.Uri uri, android.net.Uri referer) { throw new RuntimeException("Stub!"); }

public long enqueue(android.app.DownloadManager.Request request) { throw new RuntimeException("Stub!"); }

public static java.lang.Long getMaxBytesOverMobile(android.content.Context context) { throw new RuntimeException("Stub!"); }

public java.lang.String getMimeTypeForDownloadedFile(long id) { throw new RuntimeException("Stub!"); }

public static java.lang.Long getRecommendedMaxBytesOverMobile(android.content.Context context) { throw new RuntimeException("Stub!"); }

public android.net.Uri getUriForDownloadedFile(long id) { throw new RuntimeException("Stub!"); }

public android.os.ParcelFileDescriptor openDownloadedFile(long id) throws java.io.FileNotFoundException { throw new RuntimeException("Stub!"); }

public android.database.Cursor query(android.app.DownloadManager.Query query) { throw new RuntimeException("Stub!"); }

public int remove(long... ids) { throw new RuntimeException("Stub!"); }

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_DOWNLOAD_COMPLETE = "android.intent.action.DOWNLOAD_COMPLETE";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.BROADCAST_INTENT_ACTION) public static final java.lang.String ACTION_NOTIFICATION_CLICKED = "android.intent.action.DOWNLOAD_NOTIFICATION_CLICKED";

@android.annotation.SdkConstant(android.annotation.SdkConstant.SdkConstantType.ACTIVITY_INTENT_ACTION) public static final java.lang.String ACTION_VIEW_DOWNLOADS = "android.intent.action.VIEW_DOWNLOADS";

public static final java.lang.String COLUMN_BYTES_DOWNLOADED_SO_FAR = "bytes_so_far";

public static final java.lang.String COLUMN_DESCRIPTION = "description";

public static final java.lang.String COLUMN_ID = "_id";

public static final java.lang.String COLUMN_LAST_MODIFIED_TIMESTAMP = "last_modified_timestamp";

@Deprecated public static final java.lang.String COLUMN_LOCAL_FILENAME = "local_filename";

public static final java.lang.String COLUMN_LOCAL_URI = "local_uri";

public static final java.lang.String COLUMN_MEDIAPROVIDER_URI = "mediaprovider_uri";

public static final java.lang.String COLUMN_MEDIA_TYPE = "media_type";

public static final java.lang.String COLUMN_REASON = "reason";

public static final java.lang.String COLUMN_STATUS = "status";

public static final java.lang.String COLUMN_TITLE = "title";

public static final java.lang.String COLUMN_TOTAL_SIZE_BYTES = "total_size";

public static final java.lang.String COLUMN_URI = "uri";

public static final int ERROR_CANNOT_RESUME = 1008; // 0x3f0

public static final int ERROR_DEVICE_NOT_FOUND = 1007; // 0x3ef

public static final int ERROR_FILE_ALREADY_EXISTS = 1009; // 0x3f1

public static final int ERROR_FILE_ERROR = 1001; // 0x3e9

public static final int ERROR_HTTP_DATA_ERROR = 1004; // 0x3ec

public static final int ERROR_INSUFFICIENT_SPACE = 1006; // 0x3ee

public static final int ERROR_TOO_MANY_REDIRECTS = 1005; // 0x3ed

public static final int ERROR_UNHANDLED_HTTP_CODE = 1002; // 0x3ea

public static final int ERROR_UNKNOWN = 1000; // 0x3e8

public static final java.lang.String EXTRA_DOWNLOAD_ID = "extra_download_id";

public static final java.lang.String EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS = "extra_click_download_ids";

public static final java.lang.String INTENT_EXTRAS_SORT_BY_SIZE = "android.app.DownloadManager.extra_sortBySize";

public static final int PAUSED_QUEUED_FOR_WIFI = 3; // 0x3

public static final int PAUSED_UNKNOWN = 4; // 0x4

public static final int PAUSED_WAITING_FOR_NETWORK = 2; // 0x2

public static final int PAUSED_WAITING_TO_RETRY = 1; // 0x1

public static final int STATUS_FAILED = 16; // 0x10

public static final int STATUS_PAUSED = 4; // 0x4

public static final int STATUS_PENDING = 1; // 0x1

public static final int STATUS_RUNNING = 2; // 0x2

public static final int STATUS_SUCCESSFUL = 8; // 0x8
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Query {

public Query() { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Query setFilterById(long... ids) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Query setFilterByStatus(int flags) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Request {

public Request(android.net.Uri uri) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request addRequestHeader(java.lang.String header, java.lang.String value) { throw new RuntimeException("Stub!"); }

@Deprecated
public void allowScanningByMediaScanner() { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setAllowedNetworkTypes(int flags) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setAllowedOverMetered(boolean allow) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setAllowedOverRoaming(boolean allowed) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setDescription(java.lang.CharSequence description) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setDestinationInExternalFilesDir(android.content.Context context, java.lang.String dirType, java.lang.String subPath) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setDestinationInExternalPublicDir(java.lang.String dirType, java.lang.String subPath) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setDestinationUri(android.net.Uri uri) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setMimeType(java.lang.String mimeType) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setNotificationVisibility(int visibility) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setRequiresCharging(boolean requiresCharging) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setRequiresDeviceIdle(boolean requiresDeviceIdle) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.DownloadManager.Request setShowRunningNotification(boolean show) { throw new RuntimeException("Stub!"); }

public android.app.DownloadManager.Request setTitle(java.lang.CharSequence title) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.app.DownloadManager.Request setVisibleInDownloadsUi(boolean isVisible) { throw new RuntimeException("Stub!"); }

public static final int NETWORK_MOBILE = 1; // 0x1

public static final int NETWORK_WIFI = 2; // 0x2

public static final int VISIBILITY_HIDDEN = 2; // 0x2

public static final int VISIBILITY_VISIBLE = 0; // 0x0

public static final int VISIBILITY_VISIBLE_NOTIFY_COMPLETED = 1; // 0x1

public static final int VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION = 3; // 0x3
}

}

