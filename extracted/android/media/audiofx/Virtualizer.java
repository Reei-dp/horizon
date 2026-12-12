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
@Deprecated
public class Virtualizer extends android.media.audiofx.AudioEffect {

@Deprecated
public Virtualizer(int priority, int audioSession) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.RuntimeException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean canVirtualize(int inputChannelMask, int virtualizationMode) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean forceVirtualizationMode(int virtualizationMode) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated
public android.media.audiofx.Virtualizer.Settings getProperties() throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated
public short getRoundedStrength() throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getSpeakerAngles(int inputChannelMask, int virtualizationMode, int[] angles) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getStrengthSupported() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getVirtualizationMode() throws java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated
public void setParameterListener(android.media.audiofx.Virtualizer.OnParameterChangeListener listener) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setProperties(android.media.audiofx.Virtualizer.Settings settings) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated
public void setStrength(short strength) throws java.lang.IllegalArgumentException, java.lang.IllegalStateException, java.lang.UnsupportedOperationException { throw new RuntimeException("Stub!"); }

@Deprecated public static final int PARAM_STRENGTH = 1; // 0x1

@Deprecated public static final int PARAM_STRENGTH_SUPPORTED = 0; // 0x0

@Deprecated public static final int VIRTUALIZATION_MODE_AUTO = 1; // 0x1

@Deprecated public static final int VIRTUALIZATION_MODE_BINAURAL = 2; // 0x2

@Deprecated public static final int VIRTUALIZATION_MODE_OFF = 0; // 0x0

@Deprecated public static final int VIRTUALIZATION_MODE_TRANSAURAL = 3; // 0x3
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static interface OnParameterChangeListener {

@Deprecated
public void onParameterChange(android.media.audiofx.Virtualizer effect, int status, int param, short value);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Settings {

@Deprecated
public Settings() { throw new RuntimeException("Stub!"); }

@Deprecated
public Settings(java.lang.String settings) { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

@Deprecated public short strength;
}

}

