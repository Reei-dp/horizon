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


package android.drm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class DrmManagerClient implements java.lang.AutoCloseable {

@Deprecated
public DrmManagerClient(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.drm.DrmInfo acquireDrmInfo(android.drm.DrmInfoRequest drmInfoRequest) { throw new RuntimeException("Stub!"); }

@Deprecated
public int acquireRights(android.drm.DrmInfoRequest drmInfoRequest) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean canHandle(android.net.Uri uri, java.lang.String mimeType) { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean canHandle(java.lang.String path, java.lang.String mimeType) { throw new RuntimeException("Stub!"); }

@Deprecated
public int checkRightsStatus(android.net.Uri uri) { throw new RuntimeException("Stub!"); }

@Deprecated
public int checkRightsStatus(android.net.Uri uri, int action) { throw new RuntimeException("Stub!"); }

@Deprecated
public int checkRightsStatus(java.lang.String path) { throw new RuntimeException("Stub!"); }

@Deprecated
public int checkRightsStatus(java.lang.String path, int action) { throw new RuntimeException("Stub!"); }

@Deprecated
public void close() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.drm.DrmConvertedStatus closeConvertSession(int convertId) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.drm.DrmConvertedStatus convertData(int convertId, byte[] inputData) { throw new RuntimeException("Stub!"); }

@Deprecated
protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String[] getAvailableDrmEngines() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public java.util.Collection<android.drm.DrmSupportInfo> getAvailableDrmSupportInfo() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.ContentValues getConstraints(android.net.Uri uri, int action) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.ContentValues getConstraints(java.lang.String path, int action) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getDrmObjectType(android.net.Uri uri, java.lang.String mimeType) { throw new RuntimeException("Stub!"); }

@Deprecated
public int getDrmObjectType(java.lang.String path, java.lang.String mimeType) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.ContentValues getMetadata(android.net.Uri uri) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.ContentValues getMetadata(java.lang.String path) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getOriginalMimeType(android.net.Uri uri) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getOriginalMimeType(java.lang.String path) { throw new RuntimeException("Stub!"); }

@Deprecated
public int openConvertSession(java.lang.String mimeType) { throw new RuntimeException("Stub!"); }

@Deprecated
public int processDrmInfo(android.drm.DrmInfo drmInfo) { throw new RuntimeException("Stub!"); }

@Deprecated
public void release() { throw new RuntimeException("Stub!"); }

@Deprecated
public int removeAllRights() { throw new RuntimeException("Stub!"); }

@Deprecated
public int removeRights(android.net.Uri uri) { throw new RuntimeException("Stub!"); }

@Deprecated
public int removeRights(java.lang.String path) { throw new RuntimeException("Stub!"); }

@Deprecated
public int saveRights(android.drm.DrmRights drmRights, java.lang.String rightsPath, java.lang.String contentPath) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized void setOnErrorListener(android.drm.DrmManagerClient.OnErrorListener errorListener) { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized void setOnEventListener(android.drm.DrmManagerClient.OnEventListener eventListener) { throw new RuntimeException("Stub!"); }

@Deprecated
public synchronized void setOnInfoListener(android.drm.DrmManagerClient.OnInfoListener infoListener) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int ERROR_NONE = 0; // 0x0

@Deprecated public static final int ERROR_UNKNOWN = -2000; // 0xfffff830
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnErrorListener {

@Deprecated
public void onError(android.drm.DrmManagerClient client, android.drm.DrmErrorEvent event);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnEventListener {

@Deprecated
public void onEvent(android.drm.DrmManagerClient client, android.drm.DrmEvent event);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnInfoListener {

@Deprecated
public void onInfo(android.drm.DrmManagerClient client, android.drm.DrmInfoEvent event);
}

}

