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


package android.telephony.mbms;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public interface MbmsGroupCallSessionCallback {

public default void onAvailableSaisUpdated(@android.annotation.NonNull java.util.List<java.lang.Integer> currentSais, @android.annotation.NonNull java.util.List<java.util.List<java.lang.Integer>> availableSais) { throw new RuntimeException("Stub!"); }

public default void onError(int errorCode, @android.annotation.Nullable java.lang.String message) { throw new RuntimeException("Stub!"); }

public default void onMiddlewareReady() { throw new RuntimeException("Stub!"); }

public default void onServiceInterfaceAvailable(@android.annotation.NonNull java.lang.String interfaceName, int index) { throw new RuntimeException("Stub!"); }
}

