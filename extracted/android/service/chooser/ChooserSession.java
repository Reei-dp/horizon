/*
 * Copyright 2025 The Android Open Source Project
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


package android.service.chooser;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class ChooserSession {

ChooserSession() { throw new RuntimeException("Stub!"); }

public void addStateListener(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull android.service.chooser.ChooserSession.StateListener listener) { throw new RuntimeException("Stub!"); }

public void endSession() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.graphics.Rect getBounds() { throw new RuntimeException("Stub!"); }

public int getState() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.chooser.ChooserSessionToken getToken() { throw new RuntimeException("Stub!"); }

public void removeStateListener(@android.annotation.NonNull android.service.chooser.ChooserSession.StateListener listener) { throw new RuntimeException("Stub!"); }

public void setTargetsEnabled(boolean isEnabled) { throw new RuntimeException("Stub!"); }

public void updateIntent(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public static final int STATE_CLOSED = 2;

public static final int STATE_INITIALIZED = 0;

public static final int STATE_STARTED = 1;
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface StateListener {

public void onBoundsChanged(@android.annotation.NonNull android.graphics.Rect bounds);

public void onStateChanged(int state);
}

}

