/*
 * Copyright (C) 2020 The Android Open Source Project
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


package android.net.ipsec.ike.exceptions;

import android.net.Network;
import android.net.ipsec.ike.IkeSessionCallback;

/**
 * IkeNetworkLostException is returned to the caller via {@link android.net.ipsec.ike.IkeSessionCallback#onError(android.net.ipsec.ike.exceptions.IkeException)  } if the underlying Network for the {@link
 * android.net.ipsec.ike.IkeSession} was lost with no alternatives.
 *
 * <p>This Exception corresponds to {@link
 * android.net.ConnectivityManager.NetworkCallback#onLost(android.net.Network)} being invoked for
 * the specified underlying Network.
 *
 * <p>When the caller receives this Exception, they must either:
 *
 * <ul>
 *   <li>set a new underlying Network for the corresponding IkeSession (MOBIKE must be enabled and
 *       the IKE Session must have started with a caller-configured Network), or
 *   <li>wait for a new underlying Network to become available (MOBIKE must be enabled and the IKE
 *       Session must be tracking the System default Network), or
 *       <ul>
 *         <li>Note: if the maximum retransmission time is encountered while waiting, the IKE
 *             Session will close. If this occurs, the caller will be notified via {@link android.net.ipsec.ike.IkeSessionCallback#onClosedWithException(android.net.ipsec.ike.exceptions.IkeException)              }.
 *       </ul>
 *   <li>close the corresponding IkeSession.
 * </ul>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class IkeNetworkLostException extends android.net.ipsec.ike.exceptions.IkeNonProtocolException {

/**
 * Constructs an IkeNetworkLostException to indicate the specified Network was lost.
 * @param network This value cannot be {@code null}.
 */

public IkeNetworkLostException(@android.annotation.NonNull android.net.Network network) { throw new RuntimeException("Stub!"); }

/**
 * Returns the IkeSession's underlying Network that was lost.
 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public android.net.Network getNetwork() { throw new RuntimeException("Stub!"); }
}

