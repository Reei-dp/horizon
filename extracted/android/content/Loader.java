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


package android.content;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class Loader<D> {

@Deprecated
public Loader(android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
public void abandon() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean cancelLoad() { throw new RuntimeException("Stub!"); }

@Deprecated
public void commitContentChanged() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String dataToString(D data) { throw new RuntimeException("Stub!"); }

@Deprecated
public void deliverCancellation() { throw new RuntimeException("Stub!"); }

@Deprecated
public void deliverResult(D data) { throw new RuntimeException("Stub!"); }

@Deprecated
public void dump(java.lang.String prefix, java.io.FileDescriptor fd, java.io.PrintWriter writer, java.lang.String[] args) { throw new RuntimeException("Stub!"); }

@Deprecated
public void forceLoad() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.Context getContext() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getId() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isAbandoned() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isReset() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isStarted() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onAbandon() { throw new RuntimeException("Stub!"); }

@Deprecated
protected boolean onCancelLoad() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onContentChanged() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onForceLoad() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onReset() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onStartLoading() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void onStopLoading() { throw new RuntimeException("Stub!"); }

@Deprecated
public void registerListener(int id, android.content.Loader.OnLoadCompleteListener<D> listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void registerOnLoadCanceledListener(android.content.Loader.OnLoadCanceledListener<D> listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void reset() { throw new RuntimeException("Stub!"); }

@Deprecated
public void rollbackContentChanged() { throw new RuntimeException("Stub!"); }

@Deprecated
public final void startLoading() { throw new RuntimeException("Stub!"); }

@Deprecated
public void stopLoading() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean takeContentChanged() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated
public void unregisterListener(android.content.Loader.OnLoadCompleteListener<D> listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void unregisterOnLoadCanceledListener(android.content.Loader.OnLoadCanceledListener<D> listener) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public final class ForceLoadContentObserver extends android.database.ContentObserver {

@Deprecated
public ForceLoadContentObserver() { super((android.os.Handler)null); throw new RuntimeException("Stub!"); }

@Deprecated
public boolean deliverSelfNotifications() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onChange(boolean selfChange) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnLoadCanceledListener<D> {

@Deprecated
public void onLoadCanceled(android.content.Loader<D> loader);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnLoadCompleteListener<D> {

@Deprecated
public void onLoadComplete(android.content.Loader<D> loader, D data);
}

}

