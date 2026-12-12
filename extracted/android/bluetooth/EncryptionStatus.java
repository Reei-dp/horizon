/*
 * Copyright (C) 2025 The Android Open Source Project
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


package android.bluetooth;


/**
 * Represents the encryption status of a Bluetooth device.
 *
 * <p>This class is used to hold the encryption status details like key size and algorithm of a
 * Bluetooth device.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class EncryptionStatus {

/**
 * @param keySize Value is between 1 and 16 inclusive

 * @param algorithm Value is {@link android.bluetooth.BluetoothDevice#ENCRYPTION_ALGORITHM_NONE}, {@link android.bluetooth.BluetoothDevice#ENCRYPTION_ALGORITHM_E0}, {@link android.bluetooth.BluetoothDevice#ENCRYPTION_ALGORITHM_AES}, or {@link android.bluetooth.BluetoothDevice#ENCRYPTION_ALGORITHM_UNKNOWN}
 */

public EncryptionStatus(int keySize, int algorithm) { throw new RuntimeException("Stub!"); }

/**
 * @return the encryption algorithm used for the encrypting the link.

 * Value is {@link android.bluetooth.BluetoothDevice#ENCRYPTION_ALGORITHM_NONE}, {@link android.bluetooth.BluetoothDevice#ENCRYPTION_ALGORITHM_E0}, {@link android.bluetooth.BluetoothDevice#ENCRYPTION_ALGORITHM_AES}, or {@link android.bluetooth.BluetoothDevice#ENCRYPTION_ALGORITHM_UNKNOWN}
 */

public int getAlgorithm() { throw new RuntimeException("Stub!"); }

/**
 * @return the size of the encryption key, in number of bytes. i.e. value of 16 means 16-octets,
 *     or 128 bit key size.

 * Value is between 1 and 16 inclusive
 */

public int getKeySize() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }
}

