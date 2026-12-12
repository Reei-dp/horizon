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
@Deprecated
public abstract class LoaderManager {

@Deprecated
public LoaderManager() { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract void destroyLoader(int id);

@Deprecated
public abstract void dump(java.lang.String prefix, java.io.FileDescriptor fd, java.io.PrintWriter writer, java.lang.String[] args);

@Deprecated
public static void enableDebugLogging(boolean enabled) { throw new RuntimeException("Stub!"); }

@Deprecated
public abstract <D> android.content.Loader<D> getLoader(int id);

@Deprecated
public abstract <D> android.content.Loader<D> initLoader(int id, android.os.Bundle args, android.app.LoaderManager.LoaderCallbacks<D> callback);

@Deprecated
public abstract <D> android.content.Loader<D> restartLoader(int id, android.os.Bundle args, android.app.LoaderManager.LoaderCallbacks<D> callback);
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface LoaderCallbacks<D> {

@Deprecated
public android.content.Loader<D> onCreateLoader(int id, android.os.Bundle args);

@Deprecated
public void onLoadFinished(android.content.Loader<D> loader, D data);

@Deprecated
public void onLoaderReset(android.content.Loader<D> loader);
}

}

