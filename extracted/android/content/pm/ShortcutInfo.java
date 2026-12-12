/*
 * Copyright (C) 2016 The Android Open Source Project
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
public final class ShortcutInfo implements android.os.Parcelable {

ShortcutInfo() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.pm.ShortcutInfo createFromGenericDocument(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.app.appsearch.GenericDocument document) { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.ComponentName getActivity() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.content.pm.Capability> getCapabilities() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.content.pm.CapabilityParams> getCapabilityParams(@android.annotation.NonNull android.content.pm.Capability capability) { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.util.Set<java.lang.String> getCategories() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getDisabledMessage() { throw new RuntimeException("Stub!"); }

public int getDisabledReason() { throw new RuntimeException("Stub!"); }

public int getExcludedFromSurfaces() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.PersistableBundle getExtras() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.Intent getIntent() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.Intent[] getIntents() { throw new RuntimeException("Stub!"); }

public long getLastChangedTimestamp() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.content.LocusId getLocusId() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getLongLabel() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.String getPackage() { throw new RuntimeException("Stub!"); }

public int getRank() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public java.lang.CharSequence getShortLabel() { throw new RuntimeException("Stub!"); }

public android.os.UserHandle getUserHandle() { throw new RuntimeException("Stub!"); }

public boolean hasKeyFieldsOnly() { throw new RuntimeException("Stub!"); }

public boolean isCached() { throw new RuntimeException("Stub!"); }

public boolean isDeclaredInManifest() { throw new RuntimeException("Stub!"); }

public boolean isDynamic() { throw new RuntimeException("Stub!"); }

public boolean isEnabled() { throw new RuntimeException("Stub!"); }

public boolean isExcludedFromSurfaces(int surface) { throw new RuntimeException("Stub!"); }

public boolean isImmutable() { throw new RuntimeException("Stub!"); }

public boolean isPinned() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.pm.ShortcutInfo> CREATOR;
static { CREATOR = null; }

public static final int DISABLED_REASON_APP_CHANGED = 2; // 0x2

public static final int DISABLED_REASON_BACKUP_NOT_SUPPORTED = 101; // 0x65

public static final int DISABLED_REASON_BY_APP = 1; // 0x1

public static final int DISABLED_REASON_NOT_DISABLED = 0; // 0x0

public static final int DISABLED_REASON_OTHER_RESTORE_ISSUE = 103; // 0x67

public static final int DISABLED_REASON_SIGNATURE_MISMATCH = 102; // 0x66

public static final int DISABLED_REASON_UNKNOWN = 3; // 0x3

public static final int DISABLED_REASON_VERSION_LOWER = 100; // 0x64

public static final java.lang.String SHORTCUT_CATEGORY_CONVERSATION = "android.shortcut.conversation";

public static final int SURFACE_LAUNCHER = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Builder {

public Builder(android.content.Context context, java.lang.String id) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder addCapabilityBinding(@android.annotation.NonNull android.content.pm.Capability capability, @android.annotation.Nullable android.content.pm.CapabilityParams capabilityParams) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo build() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setActivity(@android.annotation.NonNull android.content.ComponentName activity) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setCategories(java.util.Set<java.lang.String> categories) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setDisabledMessage(@android.annotation.NonNull java.lang.CharSequence disabledMessage) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setExcludedFromSurfaces(int surfaces) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setExtras(@android.annotation.NonNull android.os.PersistableBundle extras) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setIcon(android.graphics.drawable.Icon icon) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setIntent(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setIntents(@android.annotation.NonNull android.content.Intent[] intents) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setLocusId(@android.annotation.NonNull android.content.LocusId locusId) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setLongLabel(@android.annotation.NonNull java.lang.CharSequence longLabel) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setLongLived(boolean longLived) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setPerson(@android.annotation.NonNull android.app.Person person) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setPersons(@android.annotation.NonNull android.app.Person[] persons) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setRank(int rank) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setShortLabel(@android.annotation.NonNull java.lang.CharSequence shortLabel) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.content.pm.ShortcutInfo.Builder setStartingTheme(int themeResId) { throw new RuntimeException("Stub!"); }
}

}

