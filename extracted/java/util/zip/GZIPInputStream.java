/*
 * Copyright (c) 1996, 2021, Oracle and/or its affiliates. All rights reserved.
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

import java.io.IOException;

/**
 * This class implements a stream filter for reading compressed data in
 * the GZIP file format.
 *
 * @see         java.util.zip.InflaterInputStream
 * @author      David Connelly
 * @since 1.1
 *
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class GZIPInputStream extends java.util.zip.InflaterInputStream {

/**
 * Creates a new input stream with a default buffer size.
 * @param in the input stream
 *
 * @throws    java.util.zip.ZipException if a GZIP format error has occurred or the
 *                         compression method used is unsupported
 * @throws    java.io.IOException if an I/O error has occurred
 */

public GZIPInputStream(java.io.InputStream in) throws java.io.IOException { super((java.io.InputStream)null); throw new RuntimeException("Stub!"); }

/**
 * Creates a new input stream with the specified buffer size.
 *
 * Android-note: Android limits the number of UnbufferedIO operations that can be performed, so
 * consider using buffered inputs with this class. More information can be found in the
 * <a href="https://developer.android.com/reference/android/os/StrictMode.ThreadPolicy.Builder#detectUnbufferedIo()">
 * UnbufferedIO</a> and
 * <a href="https://developer.android.com/reference/android/os/StrictMode"> StrictMode</a>
 * documentation.
 *
 * @param in the input stream
 * @param size the input buffer size
 *
 * @throws    java.util.zip.ZipException if a GZIP format error has occurred or the
 *                         compression method used is unsupported
 * @throws    java.io.IOException if an I/O error has occurred
 * @throws    java.lang.IllegalArgumentException if {@code size <= 0}
 */

public GZIPInputStream(java.io.InputStream in, int size) throws java.io.IOException { super((java.io.InputStream)null); throw new RuntimeException("Stub!"); }

/**
 * Closes this input stream and releases any system resources associated
 * with the stream.
 * @throws    java.io.IOException if an I/O error has occurred
 */

public void close() throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * Reads uncompressed data into an array of bytes. If {@code len} is not
 * zero, the method will block until some input can be decompressed; otherwise,
 * no bytes are read and {@code 0} is returned.
 * @param buf the buffer into which the data is read
 * @param off the start offset in the destination array {@code b}
 * @param len the maximum number of bytes read
 * @return  the actual number of bytes read, or -1 if the end of the
 *          compressed input stream is reached
 *
 * @throws     java.lang.NullPointerException If {@code buf} is {@code null}.
 * @throws     java.lang.IndexOutOfBoundsException If {@code off} is negative,
 * {@code len} is negative, or {@code len} is greater than
 * {@code buf.length - off}
 * @throws    java.util.zip.ZipException if the compressed input data is corrupt.
 * @throws    java.io.IOException if an I/O error has occurred.
 *
 */

public int read(byte[] buf, int off, int len) throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * GZIP header magic number.
 */

public static final int GZIP_MAGIC = 35615; // 0x8b1f

/**
 * CRC-32 for uncompressed data.
 */

protected java.util.zip.CRC32 crc;

/**
 * Indicates end of input stream.
 */

protected boolean eos;
}

