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


package android.media;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public interface MicrophoneDirection {

public boolean setPreferredMicrophoneDirection(int direction);

public boolean setPreferredMicrophoneFieldDimension(float zoom);

public static final int MIC_DIRECTION_AWAY_FROM_USER = 2; // 0x2

public static final int MIC_DIRECTION_EXTERNAL = 3; // 0x3

public static final int MIC_DIRECTION_TOWARDS_USER = 1; // 0x1

public static final int MIC_DIRECTION_UNSPECIFIED = 0; // 0x0
}

