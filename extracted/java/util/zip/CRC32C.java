/*
 * Copyright (c) 2014, 2020, Oracle and/or its affiliates. All rights reserved.
 * DO NOT ALTER OR REMOVE COPYRIGHT NOTICES OR THIS FILE HEADER.
 *
 * This code is free software; you can redistribute it and/or modify it
 * under the terms of the GNU General Public License version 2 only, as
 * published by the Free Software Foundation.  Oracle designates this
 * particular file as subject to the "Classpath" exception as provided
 * by Oracle in the LICENSE file that accompanied this code.
 *
 * This code is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License
 * version 2 for more details (a copy is included in the LICENSE file that
 * accompanied this code).
 *
 * You should have received a copy of the GNU General Public License version
 * 2 along with this work; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin St, Fifth Floor, Boston, MA 02110-1301 USA.
 *
 * Please contact Oracle, 500 Oracle Parkway, Redwood Shores, CA 94065 USA
 * or visit www.oracle.com if you need additional information or have any
 * questions.
 */

package java.util.zip;


/**
 * A class that can be used to compute the CRC-32C of a data stream.
 *
 * <p>
 * CRC-32C is defined in <a href="http://www.ietf.org/rfc/rfc3720.txt">RFC
 * 3720</a>: Internet Small Computer Systems Interface (iSCSI).
 * </p>
 *
 * <p>
 * Passing a {@code null} argument to a method in this class will cause a
 * {@link java.lang.NullPointerException NullPointerException} to be thrown.
 * </p>
 *
 * @since 9
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class CRC32C implements java.util.zip.Checksum {

/**
 * Creates a new CRC32C object.
 */

public CRC32C() { throw new RuntimeException("Stub!"); }

/**
 * Returns CRC-32C value.
 */

public long getValue() { throw new RuntimeException("Stub!"); }

/**
 * Resets CRC-32C to initial value.
 */

public void reset() { throw new RuntimeException("Stub!"); }

/**
 * Updates the CRC-32C checksum with the specified array of bytes.
 *
 * @throws java.lang.ArrayIndexOutOfBoundsException
 *         if {@code off} is negative, or {@code len} is negative, or
 *         {@code off+len} is negative or greater than the length of
 *         the array {@code b}.
 */

public void update(byte[] b, int off, int len) { throw new RuntimeException("Stub!"); }

/**
 * Updates the CRC-32C checksum with the specified byte (the low eight bits
 * of the argument b).
 */

public void update(int b) { throw new RuntimeException("Stub!"); }

/**
 * Updates the CRC-32C checksum with the bytes from the specified buffer.
 *
 * The checksum is updated with the remaining bytes in the buffer, starting
 * at the buffer's position. Upon return, the buffer's position will be
 * updated to its limit; its limit will not have been changed.
 */

public void update(java.nio.ByteBuffer buffer) { throw new RuntimeException("Stub!"); }
}

