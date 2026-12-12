/*
 * Copyright (C) 2017 The Android Open Source Project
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

package android.content.pm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class CrossProfileApps {

CrossProfileApps() { throw new RuntimeException("Stub!"); }

public boolean canInteractAcrossProfiles() { throw new RuntimeException("Stub!"); }

public boolean canRequestInteractAcrossProfiles() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.Intent createRequestInteractAcrossProfilesIntent() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.graphics.drawable.Drawable getProfileSwitchingIconDrawable(@android.annotation.NonNull android.os.UserHandle userHandle) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.CharSequence getProfileSwitchingLabel(@android.annotation.NonNull android.os.UserHandle userHandle) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.os.UserHandle> getTargetUserProfiles() { throw new RuntimeException("Stub!"); }

public boolean isManagedProfile(@android.annotation.NonNull android.os.UserHandle userHandle) { throw new RuntimeException("Stub!"); }

public boolean isProfile(@android.annotation.NonNull android.os.UserHandle userHandle) { throw new RuntimeException("Stub!"); }

public void startActivity(@android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle targetUser, @android.annotation.Nullable android.app.Activity callingActivity) { throw new RuntimeException("Stub!"); }

public void startActivity(@android.annotation.NonNull android.content.Intent intent, @android.annotation.NonNull android.os.UserHandle targetUser, @android.annotation.Nullable android.app.Activity callingActivity, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public void startMainActivity(@android.annotation.NonNull android.content.ComponentName component, @android.annotation.NonNull android.os.UserHandle targetUser) { throw new RuntimeException("Stub!"); }

public void startMainActivity(@android.annotation.NonNull android.content.ComponentName component, @android.annotation.NonNull android.os.UserHandle targetUser, @android.annotation.Nullable android.app.Activity callingActivity, @android.annotation.Nullable android.os.Bundle options) { throw new RuntimeException("Stub!"); }

public static final java.lang.String ACTION_CAN_INTERACT_ACROSS_PROFILES_CHANGED = "android.content.pm.action.CAN_INTERACT_ACROSS_PROFILES_CHANGED";
}

