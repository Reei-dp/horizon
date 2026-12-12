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


package android.media.audiofx;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class PresetReverb extends android.media.audiofx.AudioEffect {

public PresetReverb(int priority, int audioSession) throws java.lang.IllegalArgumentException, java.lang.RuntimeException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

public short getPreset() throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

public android.media.audiofx.PresetReverb.Settings getProperties() throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

public void setParameterListener(android.media.audiofx.PresetReverb.OnParameterChangeListener listener) { throw new RuntimeException("Stub!"); }

public void setPreset(short preset) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

public void setProperties(android.media.audiofx.PresetReverb.Settings settings) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

public static final int PARAM_PRESET = 0; // 0x0

public static final short PRESET_LARGEHALL = 5; // 0x5

public static final short PRESET_LARGEROOM = 3; // 0x3

public static final short PRESET_MEDIUMHALL = 4; // 0x4

public static final short PRESET_MEDIUMROOM = 2; // 0x2

public static final short PRESET_NONE = 0; // 0x0

public static final short PRESET_PLATE = 6; // 0x6

public static final short PRESET_SMALLROOM = 1; // 0x1
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface OnParameterChangeListener {

public void onParameterChange(android.media.audiofx.PresetReverb effect, int status, int param, short value);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Settings {

public Settings() { throw new RuntimeException("Stub!"); }

public Settings(java.lang.String settings) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public short preset;
}

}

