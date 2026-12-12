/*
 * Copyright (C) 2023 The Android Open Source Project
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


package android.os;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class SecurityStateManager {

SecurityStateManager() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.Bundle getGlobalSecurityState() { throw new RuntimeException("Stub!"); }

public static final java.lang.String KEY_KERNEL_VERSION = "kernel_version";

public static final java.lang.String KEY_SYSTEM_SPL = "system_spl";

public static final java.lang.String KEY_VENDOR_SPL = "vendor_spl";
}

