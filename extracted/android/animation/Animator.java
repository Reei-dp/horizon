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


package android.animation;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class Animator implements java.lang.Cloneable {

public Animator() { throw new RuntimeException("Stub!"); }

public void addListener(android.animation.Animator.AnimatorListener listener) { throw new RuntimeException("Stub!"); }

public void addPauseListener(android.animation.Animator.AnimatorPauseListener listener) { throw new RuntimeException("Stub!"); }

public void cancel() { throw new RuntimeException("Stub!"); }

public android.animation.Animator clone() { throw new RuntimeException("Stub!"); }

public void end() { throw new RuntimeException("Stub!"); }

public abstract long getDuration();

public android.animation.TimeInterpolator getInterpolator() { throw new RuntimeException("Stub!"); }

public java.util.ArrayList<android.animation.Animator.AnimatorListener> getListeners() { throw new RuntimeException("Stub!"); }

public abstract long getStartDelay();

public long getTotalDuration() { throw new RuntimeException("Stub!"); }

public boolean isPaused() { throw new RuntimeException("Stub!"); }

public abstract boolean isRunning();

public boolean isStarted() { throw new RuntimeException("Stub!"); }

public void pause() { throw new RuntimeException("Stub!"); }

public void removeAllListeners() { throw new RuntimeException("Stub!"); }

public void removeListener(android.animation.Animator.AnimatorListener listener) { throw new RuntimeException("Stub!"); }

public void removePauseListener(android.animation.Animator.AnimatorPauseListener listener) { throw new RuntimeException("Stub!"); }

public void resume() { throw new RuntimeException("Stub!"); }

public abstract android.animation.Animator setDuration(long duration);

public abstract void setInterpolator(android.animation.TimeInterpolator value);

public abstract void setStartDelay(long startDelay);

public void setTarget(@android.annotation.Nullable java.lang.Object target) { throw new RuntimeException("Stub!"); }

public void setupEndValues() { throw new RuntimeException("Stub!"); }

public void setupStartValues() { throw new RuntimeException("Stub!"); }

public void start() { throw new RuntimeException("Stub!"); }

public static final long DURATION_INFINITE = -1L; // 0xffffffffffffffffL
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface AnimatorListener {

public void onAnimationCancel(@android.annotation.NonNull android.animation.Animator animation);

public void onAnimationEnd(@android.annotation.NonNull android.animation.Animator animation);

public default void onAnimationEnd(@android.annotation.NonNull android.animation.Animator animation, boolean isReverse) { throw new RuntimeException("Stub!"); }

public void onAnimationRepeat(@android.annotation.NonNull android.animation.Animator animation);

public void onAnimationStart(@android.annotation.NonNull android.animation.Animator animation);

public default void onAnimationStart(@android.annotation.NonNull android.animation.Animator animation, boolean isReverse) { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface AnimatorPauseListener {

public void onAnimationPause(@android.annotation.NonNull android.animation.Animator animation);

public void onAnimationResume(@android.annotation.NonNull android.animation.Animator animation);
}

}

