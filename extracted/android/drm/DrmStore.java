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


package android.drm;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class DrmStore {

@Deprecated
public DrmStore() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Action {

@Deprecated
public Action() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int DEFAULT = 0; // 0x0

@Deprecated public static final int DISPLAY = 7; // 0x7

@Deprecated public static final int EXECUTE = 6; // 0x6

@Deprecated public static final int OUTPUT = 4; // 0x4

@Deprecated public static final int PLAY = 1; // 0x1

@Deprecated public static final int PREVIEW = 5; // 0x5

@Deprecated public static final int RINGTONE = 2; // 0x2

@Deprecated public static final int TRANSFER = 3; // 0x3
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface ConstraintsColumns {

@Deprecated public static final java.lang.String EXTENDED_METADATA = "extended_metadata";

@Deprecated public static final java.lang.String LICENSE_AVAILABLE_TIME = "license_available_time";

@Deprecated public static final java.lang.String LICENSE_EXPIRY_TIME = "license_expiry_time";

@Deprecated public static final java.lang.String LICENSE_START_TIME = "license_start_time";

@Deprecated public static final java.lang.String MAX_REPEAT_COUNT = "max_repeat_count";

@Deprecated public static final java.lang.String REMAINING_REPEAT_COUNT = "remaining_repeat_count";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class DrmObjectType {

@Deprecated
public DrmObjectType() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int CONTENT = 1; // 0x1

@Deprecated public static final int RIGHTS_OBJECT = 2; // 0x2

@Deprecated public static final int TRIGGER_OBJECT = 3; // 0x3

@Deprecated public static final int UNKNOWN = 0; // 0x0
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Playback {

@Deprecated
public Playback() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int PAUSE = 2; // 0x2

@Deprecated public static final int RESUME = 3; // 0x3

@Deprecated public static final int START = 0; // 0x0

@Deprecated public static final int STOP = 1; // 0x1
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class RightsStatus {

@Deprecated
public RightsStatus() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int RIGHTS_EXPIRED = 2; // 0x2

@Deprecated public static final int RIGHTS_INVALID = 1; // 0x1

@Deprecated public static final int RIGHTS_NOT_ACQUIRED = 3; // 0x3

@Deprecated public static final int RIGHTS_VALID = 0; // 0x0
}

}

