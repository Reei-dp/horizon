/*
 * Copyright (C) 2019 The Android Open Source Project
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


package android.content.om;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class OverlayManagerTransaction implements android.os.Parcelable {

OverlayManagerTransaction() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.content.om.OverlayManagerTransaction newInstance() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public void registerFabricatedOverlay(@android.annotation.NonNull android.content.om.FabricatedOverlay overlay) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public void unregisterFabricatedOverlay(@android.annotation.NonNull android.content.om.OverlayIdentifier overlay) { throw new RuntimeException("Stub!"); }

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.content.om.OverlayManagerTransaction> CREATOR;
static { CREATOR = null; }
}

