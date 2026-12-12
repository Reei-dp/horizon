/*
 * Copyright (C) 2018 The Android Open Source Project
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
public class TaskInfo {

TaskInfo() { throw new RuntimeException("Stub!"); }

public boolean isVisible() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable public android.content.ComponentName baseActivity;

@android.annotation.NonNull public android.content.Intent baseIntent;

public boolean isRunning;

public int numActivities;

@android.annotation.Nullable public android.content.ComponentName origActivity;

@android.annotation.Nullable public android.app.ActivityManager.TaskDescription taskDescription;

public int taskId;

@android.annotation.Nullable public android.content.ComponentName topActivity;
}

