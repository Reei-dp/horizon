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


package android.app;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class Application extends android.content.ContextWrapper implements android.content.ComponentCallbacks2 {

public Application() { super((android.content.Context)null); throw new RuntimeException("Stub!"); }

public static java.lang.String getProcessName() { throw new RuntimeException("Stub!"); }

public void onConfigurationChanged(@android.annotation.NonNull android.content.res.Configuration newConfig) { throw new RuntimeException("Stub!"); }

public void onCreate() { throw new RuntimeException("Stub!"); }

public void onLowMemory() { throw new RuntimeException("Stub!"); }

public void onTerminate() { throw new RuntimeException("Stub!"); }

public void onTrimMemory(int level) { throw new RuntimeException("Stub!"); }

public void registerActivityLifecycleCallbacks(android.app.Application.ActivityLifecycleCallbacks callback) { throw new RuntimeException("Stub!"); }

public void registerComponentCallbacks(android.content.ComponentCallbacks callback) { throw new RuntimeException("Stub!"); }

public void registerOnProvideAssistDataListener(android.app.Application.OnProvideAssistDataListener callback) { throw new RuntimeException("Stub!"); }

public void unregisterActivityLifecycleCallbacks(android.app.Application.ActivityLifecycleCallbacks callback) { throw new RuntimeException("Stub!"); }

public void unregisterComponentCallbacks(android.content.ComponentCallbacks callback) { throw new RuntimeException("Stub!"); }

public void unregisterOnProvideAssistDataListener(android.app.Application.OnProvideAssistDataListener callback) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface ActivityLifecycleCallbacks {

public void onActivityCreated(@android.annotation.NonNull android.app.Activity activity, @android.annotation.Nullable android.os.Bundle savedInstanceState);

public void onActivityDestroyed(@android.annotation.NonNull android.app.Activity activity);

public void onActivityPaused(@android.annotation.NonNull android.app.Activity activity);

public default void onActivityPostCreated(@android.annotation.NonNull android.app.Activity activity, @android.annotation.Nullable android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

public default void onActivityPostDestroyed(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPostPaused(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPostResumed(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPostSaveInstanceState(@android.annotation.NonNull android.app.Activity activity, @android.annotation.NonNull android.os.Bundle outState) { throw new RuntimeException("Stub!"); }

public default void onActivityPostStarted(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPostStopped(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPreCreated(@android.annotation.NonNull android.app.Activity activity, @android.annotation.Nullable android.os.Bundle savedInstanceState) { throw new RuntimeException("Stub!"); }

public default void onActivityPreDestroyed(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPrePaused(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPreResumed(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPreSaveInstanceState(@android.annotation.NonNull android.app.Activity activity, @android.annotation.NonNull android.os.Bundle outState) { throw new RuntimeException("Stub!"); }

public default void onActivityPreStarted(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public default void onActivityPreStopped(@android.annotation.NonNull android.app.Activity activity) { throw new RuntimeException("Stub!"); }

public void onActivityResumed(@android.annotation.NonNull android.app.Activity activity);

public void onActivitySaveInstanceState(@android.annotation.NonNull android.app.Activity activity, @android.annotation.NonNull android.os.Bundle outState);

public void onActivityStarted(@android.annotation.NonNull android.app.Activity activity);

public void onActivityStopped(@android.annotation.NonNull android.app.Activity activity);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnProvideAssistDataListener {

public void onProvideAssistData(android.app.Activity activity, android.os.Bundle data);
}

}

