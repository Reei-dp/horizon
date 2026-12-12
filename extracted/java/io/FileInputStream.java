/*
 * Copyright (C) 2014 The Android Open Source Project
 * Copyright (c) 1994, 2021, Oracle and/or its affiliates. All rights reserved.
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


package java.io;

import java.nio.channels.FileChannel;

/**
 * A {@code FileInputStream} obtains input bytes
 * from a file in a file system. What files
 * are  available depends on the host environment.
 *
 * <p>{@code FileInputStream} is meant for reading streams of raw bytes
 * such as image data. For reading streams of characters, consider using
 * {@code FileReader}.
 *
 * @apiNote
 * To release resources used by this stream {@link #close} should be called
 * directly or by try-with-resources. Subclasses are responsible for the cleanup
 * of resources acquired by the subclass.
 * Subclasses that override {@link #finalize} in order to perform cleanup
 * should be modified to use alternative cleanup mechanisms such as
 * {@link java.lang.ref.Cleaner} and remove the overriding {@code finalize} method.
 *
 * @implSpec
 * If this FileInputStream has been subclassed and the {@link #close}
 * method has been overridden, the {@link #close} method will be
 * called when the FileInputStream is unreachable.
 * Otherwise, it is implementation specific how the resource cleanup described in
 * {@link #close} is performed.
 *
 * @author  Arthur van Hoff
 * @see     java.io.File
 * @see     java.io.FileDescriptor
 * @see     java.io.FileOutputStream
 * @see     java.nio.file.Files#newInputStream
 * @since   1.0
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class FileInputStream extends java.io.InputStream {

/**
 * Creates a {@code FileInputStream} by
 * opening a connection to an actual file,
 * the file named by the {@code File}
 * object {@code file} in the file system.
 * A new {@code FileDescriptor} object
 * is created to represent this file connection.
 * <p>
 * First, if there is a security manager,
 * its {@code checkRead} method  is called
 * with the path represented by the {@code file}
 * argument as its argument.
 * <p>
 * If the named file does not exist, is a directory rather than a regular
 * file, or for some other reason cannot be opened for reading then a
 * {@code FileNotFoundException} is thrown.
 *
 * @param      file   the file to be opened for reading.
 * @throws     java.io.FileNotFoundException  if the file does not exist,
 *             is a directory rather than a regular file,
 *             or for some other reason cannot be opened for
 *             reading.
 * @throws     java.lang.SecurityException      if a security manager exists and its
 *             {@code checkRead} method denies read access to the file.
 * @see        java.io.File#getPath()
 * @see        java.lang.SecurityManager#checkRead(java.lang.String)
 */

public FileInputStream(java.io.File file) throws java.io.FileNotFoundException { throw new RuntimeException("Stub!"); }

/**
 * Creates a {@code FileInputStream} by using the file descriptor
 * {@code fdObj}, which represents an existing connection to an
 * actual file in the file system.
 * <p>
 * If there is a security manager, its {@code checkRead} method is
 * called with the file descriptor {@code fdObj} as its argument to
 * see if it's ok to read the file descriptor. If read access is denied
 * to the file descriptor a {@code SecurityException} is thrown.
 * <p>
 * If {@code fdObj} is null then a {@code NullPointerException}
 * is thrown.
 * <p>
 * This constructor does not throw an exception if {@code fdObj}
 * is {@link java.io.FileDescriptor#valid() invalid}.
 * However, if the methods are invoked on the resulting stream to attempt
 * I/O on the stream, an {@code IOException} is thrown.
 * <p>
 * Android-specific warning: {@link #close()} method doesn't close the {@code fdObj} provided,
 * because this object doesn't own the file descriptor, but the caller does. The
 * caller can call {@link android.system.Os#close(FileDescriptor)} to close the fd.
 *
 * @param      fdObj   the file descriptor to be opened for reading.
 * @throws     java.lang.SecurityException      if a security manager exists and its
 *             {@code checkRead} method denies read access to the
 *             file descriptor.
 * @see        java.lang.SecurityManager#checkRead(java.io.FileDescriptor)
 */

public FileInputStream(java.io.FileDescriptor fdObj) { throw new RuntimeException("Stub!"); }

/**
 * Creates a {@code FileInputStream} by
 * opening a connection to an actual file,
 * the file named by the path name {@code name}
 * in the file system.  A new {@code FileDescriptor}
 * object is created to represent this file
 * connection.
 * <p>
 * First, if there is a security
 * manager, its {@code checkRead} method
 * is called with the {@code name} argument
 * as its argument.
 * <p>
 * If the named file does not exist, is a directory rather than a regular
 * file, or for some other reason cannot be opened for reading then a
 * {@code FileNotFoundException} is thrown.
 *
 * @param      name   the system-dependent file name.
 * @throws     java.io.FileNotFoundException  if the file does not exist,
 *             is a directory rather than a regular file,
 *             or for some other reason cannot be opened for
 *             reading.
 * @throws     java.lang.SecurityException      if a security manager exists and its
 *             {@code checkRead} method denies read access
 *             to the file.
 * @see        java.lang.SecurityManager#checkRead(java.lang.String)
 */

public FileInputStream(java.lang.String name) throws java.io.FileNotFoundException { throw new RuntimeException("Stub!"); }

/**
 * Returns an estimate of the number of remaining bytes that can be read (or
 * skipped over) from this input stream without blocking by the next
 * invocation of a method for this input stream. Returns 0 when the file
 * position is beyond EOF. The next invocation might be the same thread
 * or another thread. A single read or skip of this many bytes will not
 * block, but may read or skip fewer bytes.
 *
 * <p> In some cases, a non-blocking read (or skip) may appear to be
 * blocked when it is merely slow, for example when reading large
 * files over slow networks.
 *
 * @return     an estimate of the number of remaining bytes that can be read
 *             (or skipped over) from this input stream without blocking.
 * @throws     java.io.IOException  if this file input stream has been closed by calling
 *             {@code close} or an I/O error occurs.
 */

public int available() throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * Closes this file input stream and releases any system resources
 * associated with the stream.
 *
 * <p> If this stream has an associated channel then the channel is closed
 * as well.
 *
 * @apiNote
 * Overriding {@link #close} to perform cleanup actions is reliable
 * only when called directly or when called by try-with-resources.
 * Do not depend on finalization to invoke {@code close};
 * finalization is not reliable and is deprecated.
 * If cleanup of native resources is needed, other mechanisms such as
 * {@linkplain java.lang.ref.Cleaner} should be used.
 *
 * @throws     java.io.IOException  if an I/O error occurs.
 *
 * @revised 1.4
 */

public void close() throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * Ensures that the <code>close</code> method of this file input stream is
 * called when there are no more references to it.
 *
 * @exception  java.io.IOException  if an I/O error occurs.
 * @see        java.io.FileInputStream#close()
 */

protected void finalize() throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * Returns the unique {@link java.nio.channels.FileChannel FileChannel}
 * object associated with this file input stream.
 *
 * <p> The initial {@link java.nio.channels.FileChannel#position()
 * position} of the returned channel will be equal to the
 * number of bytes read from the file so far.  Reading bytes from this
 * stream will increment the channel's position.  Changing the channel's
 * position, either explicitly or by reading, will change this stream's
 * file position.
 *
 * @return  the file channel associated with this file input stream
 *
 * @since 1.4
 */

public java.nio.channels.FileChannel getChannel() { throw new RuntimeException("Stub!"); }

/**
 * Returns the {@code FileDescriptor}
 * object  that represents the connection to
 * the actual file in the file system being
 * used by this {@code FileInputStream}.
 *
 * @return     the file descriptor object associated with this stream.
 * @throws     java.io.IOException  if an I/O error occurs.
 * @see        java.io.FileDescriptor
 */

public final java.io.FileDescriptor getFD() throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * Reads a byte of data from this input stream. This method blocks
 * if no input is yet available.
 *
 * @return     the next byte of data, or {@code -1} if the end of the
 *             file is reached.
 * @throws     java.io.IOException  if an I/O error occurs.
 */

public int read() throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * Reads up to {@code b.length} bytes of data from this input
 * stream into an array of bytes. This method blocks until some input
 * is available.
 *
 * @param      b   the buffer into which the data is read.
 * @return     the total number of bytes read into the buffer, or
 *             {@code -1} if there is no more data because the end of
 *             the file has been reached.
 * @throws     java.io.IOException  if an I/O error occurs.
 */

public int read(byte[] b) throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * Reads up to {@code len} bytes of data from this input stream
 * into an array of bytes. If {@code len} is not zero, the method
 * blocks until some input is available; otherwise, no
 * bytes are read and {@code 0} is returned.
 *
 * @param      b     the buffer into which the data is read.
 * @param      off   the start offset in the destination array {@code b}
 * @param      len   the maximum number of bytes read.
 * @return     the total number of bytes read into the buffer, or
 *             {@code -1} if there is no more data because the end of
 *             the file has been reached.
 * @throws     java.lang.NullPointerException If {@code b} is {@code null}.
 * @throws     java.lang.IndexOutOfBoundsException If {@code off} is negative,
 *             {@code len} is negative, or {@code len} is greater than
 *             {@code b.length - off}
 * @throws     java.io.IOException  if an I/O error occurs.
 */

public int read(byte[] b, int off, int len) throws java.io.IOException { throw new RuntimeException("Stub!"); }

/**
 * Skips over and discards {@code n} bytes of data from the
 * input stream.
 *
 * <p>The {@code skip} method may, for a variety of
 * reasons, end up skipping over some smaller number of bytes,
 * possibly {@code 0}. If {@code n} is negative, the method
 * will try to skip backwards. In case the backing file does not support
 * backward skip at its current position, an {@code IOException} is
 * thrown. The actual number of bytes skipped is returned. If it skips
 * forwards, it returns a positive value. If it skips backwards, it
 * returns a negative value.
 *
 * <p>This method may skip more bytes than what are remaining in the
 * backing file. This produces no exception and the number of bytes skipped
 * may include some number of bytes that were beyond the EOF of the
 * backing file. Attempting to read from the stream after skipping past
 * the end will result in -1 indicating the end of the file.
 *
 * @param      n   the number of bytes to be skipped.
 * @return     the actual number of bytes skipped.
 * @throws     java.io.IOException  if n is negative, if the stream does not
 *             support seek, or if an I/O error occurs.
 */

public long skip(long n) throws java.io.IOException { throw new RuntimeException("Stub!"); }
}

