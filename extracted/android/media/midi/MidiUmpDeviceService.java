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


package android.media.midi;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public abstract class MidiUmpDeviceService extends android.app.Service {

public MidiUmpDeviceService() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public final android.media.midi.MidiDeviceInfo getDeviceInfo() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public final java.util.List<android.media.midi.MidiReceiver> getOutputPortReceivers() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.os.IBinder onBind(@android.annotation.NonNull android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void onClose() { throw new RuntimeException("Stub!"); }

public void onCreate() { throw new RuntimeException("Stub!"); }

public void onDeviceStatusChanged(@android.annotation.NonNull android.media.midi.MidiDeviceStatus status) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public abstract java.util.List<android.media.midi.MidiReceiver> onGetInputPortReceivers();

public static final java.lang.String SERVICE_INTERFACE = "android.media.midi.MidiUmpDeviceService";
}

