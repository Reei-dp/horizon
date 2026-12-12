// Copyright 2016 The Chromium Authors
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.


package android.net.http;


/**
 * Thrown when an executor runs a submitted runnable inline in {@link
 * java.util.concurrent.Executor#execute(Runnable)} and {@link android.net.http.UrlRequest.Builder#setDirectExecutorAllowed  } was not called.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class InlineExecutionProhibitedException extends java.util.concurrent.RejectedExecutionException {

public InlineExecutionProhibitedException() { throw new RuntimeException("Stub!"); }
}

