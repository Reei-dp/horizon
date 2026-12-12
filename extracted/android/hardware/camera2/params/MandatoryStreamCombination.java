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


package android.hardware.camera2.params;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class MandatoryStreamCombination {

MandatoryStreamCombination() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.lang.CharSequence getDescription() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.hardware.camera2.params.MandatoryStreamCombination.MandatoryStreamInformation> getStreamsInformation() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean isReprocessable() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class MandatoryStreamInformation {

MandatoryStreamInformation() { throw new RuntimeException("Stub!"); }

public boolean equals(java.lang.Object obj) { throw new RuntimeException("Stub!"); }

public int get10BitFormat() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.util.Size> getAvailableSizes() { throw new RuntimeException("Stub!"); }

public int getFormat() { throw new RuntimeException("Stub!"); }

public long getStreamUseCase() { throw new RuntimeException("Stub!"); }

public int hashCode() { throw new RuntimeException("Stub!"); }

public boolean is10BitCapable() { throw new RuntimeException("Stub!"); }

public boolean isInput() { throw new RuntimeException("Stub!"); }

public boolean isMaximumSize() { throw new RuntimeException("Stub!"); }

public boolean isUltraHighResolution() { throw new RuntimeException("Stub!"); }
}

}

