/*
 * Copyright (C) 2006 The Android Open Source Project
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
public abstract class Vibrator {

Vibrator() { throw new RuntimeException("Stub!"); }

public final int areAllEffectsSupported(@android.annotation.NonNull int... effectIds) { throw new RuntimeException("Stub!"); }

public final boolean areAllPrimitivesSupported(@android.annotation.NonNull int... primitiveIds) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] areEffectsSupported(@android.annotation.NonNull int... effectIds) { throw new RuntimeException("Stub!"); }

public boolean areEnvelopeEffectsSupported() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public boolean[] arePrimitivesSupported(@android.annotation.NonNull int... primitiveIds) { throw new RuntimeException("Stub!"); }

public abstract void cancel();

@android.annotation.NonNull
public android.os.vibrator.VibratorEnvelopeEffectInfo getEnvelopeEffectInfo() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.vibrator.VibratorFrequencyProfile getFrequencyProfile() { throw new RuntimeException("Stub!"); }

public int getId() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public int[] getPrimitiveDurations(@android.annotation.NonNull int... primitiveIds) { throw new RuntimeException("Stub!"); }

public float getQFactor() { throw new RuntimeException("Stub!"); }

public float getResonantFrequency() { throw new RuntimeException("Stub!"); }

public abstract boolean hasAmplitudeControl();

public abstract boolean hasVibrator();

public void vibrate(android.os.VibrationEffect vibe) { throw new RuntimeException("Stub!"); }

@Deprecated
public void vibrate(android.os.VibrationEffect vibe, android.media.AudioAttributes attributes) { throw new RuntimeException("Stub!"); }

public void vibrate(@android.annotation.NonNull android.os.VibrationEffect vibe, @android.annotation.NonNull android.os.VibrationAttributes attributes) { throw new RuntimeException("Stub!"); }

@Deprecated
public void vibrate(long milliseconds) { throw new RuntimeException("Stub!"); }

@Deprecated
public void vibrate(long milliseconds, android.media.AudioAttributes attributes) { throw new RuntimeException("Stub!"); }

@Deprecated
public void vibrate(long[] pattern, int repeat) { throw new RuntimeException("Stub!"); }

@Deprecated
public void vibrate(long[] pattern, int repeat, android.media.AudioAttributes attributes) { throw new RuntimeException("Stub!"); }

public static final int VIBRATION_EFFECT_SUPPORT_NO = 2; // 0x2

public static final int VIBRATION_EFFECT_SUPPORT_UNKNOWN = 0; // 0x0

public static final int VIBRATION_EFFECT_SUPPORT_YES = 1; // 0x1
}

