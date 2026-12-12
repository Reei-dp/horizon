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
public class ChooserManager {

ChooserManager() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.service.chooser.ChooserSession getSession(@android.annotation.NonNull android.service.chooser.ChooserSessionToken token) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.service.chooser.ChooserSession startSession(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.content.Intent chooserIntent) { throw new RuntimeException("Stub!"); }
}

