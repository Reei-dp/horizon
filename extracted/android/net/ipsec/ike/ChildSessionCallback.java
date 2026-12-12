/*
 * Copyright (C) 2019 The Android Open Source Project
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


package android.net.ipsec.ike;

import android.net.IpSecManager;
import android.net.IpSecTransform;
import android.net.ipsec.ike.exceptions.IkeException;

/**
 * Callback interface for receiving state changes of a Child Session.
 *
 * <p>{@link android.net.ipsec.ike.ChildSessionCallback ChildSessionCallback} MUST be unique to each Child Session. It is registered when
 * callers are requesting a new Child Session. It is automatically unregistered when a Child Session
 * or the parent IKE Session is closed.
 *
 * <p>{@link android.net.ipsec.ike.ChildSessionCallback ChildSessionCallback}s are also used for identifying Child Sessions. It is required
 * when a caller wants to delete a specific Child Session.
 *
 * @see <a href="https://tools.ietf.org/html/rfc7296">RFC 7296, Internet Key Exchange Protocol
 *     Version 2 (IKEv2)</a>
 * @see <a href="https://tools.ietf.org/html/rfc4301">RFC 4301, Security Architecture for the
 *     Internet Protocol (IKEv2)</a>
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public interface ChildSessionCallback {

/**
 * Called when the Child Session is closed.
 *
 * <p>This method will be called immediately after {@link
 * #onIpSecTransformDeleted(android.net.IpSecTransform,int)} for the deleted IPsec SA pair is fired.
 *
 * <p>When the closure is caused by a local, fatal error, {@link
 * #onClosedWithException(android.net.ipsec.ike.exceptions.IkeException)} will be fired instead of this method.
 */

public void onClosed();

/**
 * Called if the Child Session setup failed or Child Session is closed because of a fatal error.
 *
 * <p>This method will be called immediately after {@link
 * #onIpSecTransformDeleted(android.net.IpSecTransform,int)} for the deleted IPsec SA pair is fired.
 *
 * @param exception the detailed error information.

 * This value cannot be {@code null}.
 */

public default void onClosedWithException(@android.annotation.NonNull android.net.ipsec.ike.exceptions.IkeException exception) { throw new RuntimeException("Stub!"); }

/**
 * Called when an {@link android.net.IpSecTransform IpSecTransform} is created by this Child Session.
 *
 * <p>This method is fired when a Child Session is created or rekeyed.
 *
 * <p>The {@link android.net.IpSecTransform IpSecTransform} must be applied to relevant sockets or interfaces when this
 * method is called; traffic may otherwise flow over the socket or interface unprotected.
 *
 * <p>As this method is fired on an executor, there is an inherent race condition during rekeys
 * where traffic may be routed through the old transforms while the remote has switched to using
 * the new set of transforms.
 *
 * <p>To avoid the initial startup race condition where the transforms have not yet been
 * applied, the {@link #onOpened(android.net.ipsec.ike.ChildSessionConfiguration)} callback should be used as the
 * authoritative signal that the socket or tunnel is ready, as it is fired after both transforms
 * have had a chance to be applied.
 *
 * @param ipSecTransform the created {@link android.net.IpSecTransform IpSecTransform}.
 * This value cannot be {@code null}.
 * @param direction the direction of this {@link android.net.IpSecTransform IpSecTransform}.

 * Value is {@link android.net.IpSecManager#DIRECTION_IN}, or {@link android.net.IpSecManager#DIRECTION_OUT}
 */

public void onIpSecTransformCreated(@android.annotation.NonNull android.net.IpSecTransform ipSecTransform, int direction);

/**
 * Called when an {@link android.net.IpSecTransform IpSecTransform} is deleted by this Child Session.
 *
 * <p>This method is fired when a Child Session is closed or a Child Session has deleted old
 * IPsec SA during rekey. When this method is fired due to Child Session closure, it will be
 * followed by {@link #onClosed()} or {@link #onClosedWithException(android.net.ipsec.ike.exceptions.IkeException)}.
 *
 * <p>Users SHOULD remove the {@link android.net.IpSecTransform IpSecTransform} from the socket or interface when this
 * method is called. Otherwise the IPsec traffic protected by this {@link android.net.IpSecTransform IpSecTransform} will
 * be discarded.
 *
 * @param ipSecTransform the deleted {@link android.net.IpSecTransform IpSecTransform}.
 * This value cannot be {@code null}.
 * @param direction the direction of this {@link android.net.IpSecTransform IpSecTransform}.

 * Value is {@link android.net.IpSecManager#DIRECTION_IN}, or {@link android.net.IpSecManager#DIRECTION_OUT}
 */

public void onIpSecTransformDeleted(@android.annotation.NonNull android.net.IpSecTransform ipSecTransform, int direction);

/**
 * Called when the Child Session setup succeeds.
 *
 * <p>This method will be called immediately after {@link
 * #onIpSecTransformCreated(android.net.IpSecTransform,int)} for the created IPsec SA pair is fired.
 *
 * @param sessionConfiguration the {@link android.net.ipsec.ike.ChildSessionConfiguration ChildSessionConfiguration} of Child Session negotiated
 *     during Child creation.

 * This value cannot be {@code null}.
 */

public void onOpened(@android.annotation.NonNull android.net.ipsec.ike.ChildSessionConfiguration sessionConfiguration);
}

