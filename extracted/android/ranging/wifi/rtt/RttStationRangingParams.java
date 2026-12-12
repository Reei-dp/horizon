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


package android.ranging.wifi.rtt;

import android.ranging.raw.RawRangingDevice;

/**
 * Represents the parameters required to perform Wi-Fi Station-AP
 * Round Trip Time (RTT) ranging.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class RttStationRangingParams implements android.os.Parcelable {

RttStationRangingParams() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

/**
 * @hide
 */

public boolean equals(java.lang.Object o) { throw new RuntimeException("Stub!"); }

/**
 * Returns the BSSID associated with this RTT ranging session.
 *
 * @return the BSSID {@link java.lang.String String}.
 * This value cannot be {@code null}.
 * @see android.net.wifi.ScanResult.Builder#setBssid(String bssid)
 */

@android.annotation.NonNull
public java.lang.String getBssid() { throw new RuntimeException("Stub!"); }

/**
 * Returns the channel width associated with this RTT ranging session.
 *
 * @return the channel width as a {@link java.lang.Integer Integer}.
 * Value is {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_20MHZ}, {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_40MHZ}, {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_80MHZ}, {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_160MHZ}, {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_80MHZ_PLUS_MHZ}, or {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_320MHZ}
 * @see android.net.wifi.ScanResult.Builder#setChannelWidth
 */

public int getChannelWidth() { throw new RuntimeException("Stub!"); }

/**
 * Returns the ranging update rate.
 *
 * @return ranging update rate.
 * <p>Possible values:
 * {@link android.ranging.raw.RawRangingDevice.RangingUpdateRate#UPDATE_RATE_NORMAL RangingUpdateRate.UPDATE_RATE_NORMAL}
 * {@link android.ranging.raw.RawRangingDevice.RangingUpdateRate#UPDATE_RATE_INFREQUENT RangingUpdateRate.UPDATE_RATE_INFREQUENT}
 * {@link android.ranging.raw.RawRangingDevice.RangingUpdateRate#UPDATE_RATE_FREQUENT RangingUpdateRate.UPDATE_RATE_FREQUENT}

 * Value is {@link android.ranging.raw.RawRangingDevice#UPDATE_RATE_NORMAL}, {@link android.ranging.raw.RawRangingDevice#UPDATE_RATE_INFREQUENT}, or {@link android.ranging.raw.RawRangingDevice#UPDATE_RATE_FREQUENT}
 */

public int getRangingUpdateRate() { throw new RuntimeException("Stub!"); }

/**
 * @hide
 */

public int hashCode() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/**
 * {@inheritDoc}

 * @param dest This value cannot be {@code null}.
 */

public void writeToParcel(@android.annotation.NonNull android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

public static final int CHANNEL_WIDTH_DEFAULT = 255;

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.ranging.wifi.rtt.RttStationRangingParams> CREATOR;
static { CREATOR = null; }
/**
 * Builder class for {@link android.ranging.wifi.rtt.RttStationRangingParams RttStationRangingParams}.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

/**
 * Constructs a new {@link android.ranging.wifi.rtt.RttStationRangingParams.Builder Builder} for creating a Wifi Station ranging session.
 *
 * @throws java.lang.IllegalArgumentException if {@code bssid} is null.
 * @param bssid  address of the remote AP.

 * This value cannot be {@code null}.
 */

public Builder(@android.annotation.NonNull java.lang.String bssid) { throw new RuntimeException("Stub!"); }

/**
 * Builds and returns a new {@link android.ranging.wifi.rtt.RttStationRangingParams RttStationRangingParams} instance.
 *
 * @return a new {@link android.ranging.wifi.rtt.RttStationRangingParams RttStationRangingParams} object configured with the
 * provided parameters.

 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.ranging.wifi.rtt.RttStationRangingParams build() { throw new RuntimeException("Stub!"); }

/**
 * set channel width for this ranging session
 *
 * @param channelWidth . Set channel width if ranging have to be started
 *                with lower bandwidth than supported higher bandwidth.
 *                <p>Possible values:
 *                {@link android.net.wifi.rtt.ResponderConfig#CHANNEL_WIDTH_20MHZ}
 *                {@link android.net.wifi.rtt.ResponderConfig#CHANNEL_WIDTH_40MHZ}
 *                {@link android.net.wifi.rtt.ResponderConfig#CHANNEL_WIDTH_80MHZ}
 *                {@link android.net.wifi.rtt.ResponderConfig#CHANNEL_WIDTH_160MHZ}
 *                {@link android.net.wifi.rtt.ResponderConfig#CHANNEL_WIDTH_80MHZ_PLUS_MHZ}
 *                {@link android.net.wifi.rtt.ResponderConfig#CHANNEL_WIDTH_320MHZ}
 * Value is {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_20MHZ}, {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_40MHZ}, {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_80MHZ}, {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_160MHZ}, {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_80MHZ_PLUS_MHZ}, or {@link android.net.wifi.ScanResult#CHANNEL_WIDTH_320MHZ}
 * @throws java.lang.IllegalArgumentException if {@code channelWidth} is null.
 
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.ranging.wifi.rtt.RttStationRangingParams.Builder setChannelWidth(int channelWidth) { throw new RuntimeException("Stub!"); }

/**
 * Sets the update rate for the STA-AP ranging session.
 * <p>Defaults to {@link android.ranging.raw.RawRangingDevice.RangingUpdateRate#UPDATE_RATE_NORMAL RangingUpdateRate.UPDATE_RATE_NORMAL}
 *
 * @param updateRate the reporting frequency.
 *                   <p>Possible values:
 *                   {@link android.ranging.raw.RawRangingDevice.RangingUpdateRate#UPDATE_RATE_NORMAL RangingUpdateRate.UPDATE_RATE_NORMAL}
 *                   {@link android.ranging.raw.RawRangingDevice.RangingUpdateRate#UPDATE_RATE_INFREQUENT RangingUpdateRate.UPDATE_RATE_INFREQUENT}
 *                   {@link android.ranging.raw.RawRangingDevice.RangingUpdateRate#UPDATE_RATE_FREQUENT RangingUpdateRate.UPDATE_RATE_FREQUENT}
 * Value is {@link android.ranging.raw.RawRangingDevice#UPDATE_RATE_NORMAL}, {@link android.ranging.raw.RawRangingDevice#UPDATE_RATE_INFREQUENT}, or {@link android.ranging.raw.RawRangingDevice#UPDATE_RATE_FREQUENT}
 * @return this {@link android.ranging.wifi.rtt.RttStationRangingParams.Builder Builder} instance.
 
 * This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.ranging.wifi.rtt.RttStationRangingParams.Builder setRangingUpdateRate(int updateRate) { throw new RuntimeException("Stub!"); }
}

}

