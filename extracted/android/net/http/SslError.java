/*
 * Copyright (C) 2006 The Android Open Source Project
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


package android.net.http;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class SslError {

@Deprecated
public SslError(int error, android.net.http.SslCertificate certificate) { throw new RuntimeException("Stub!"); }

public SslError(int error, android.net.http.SslCertificate certificate, java.lang.String url) { throw new RuntimeException("Stub!"); }

@Deprecated
public SslError(int error, java.security.cert.X509Certificate certificate) { throw new RuntimeException("Stub!"); }

public SslError(int error, java.security.cert.X509Certificate certificate, java.lang.String url) { throw new RuntimeException("Stub!"); }

public boolean addError(int error) { throw new RuntimeException("Stub!"); }

public android.net.http.SslCertificate getCertificate() { throw new RuntimeException("Stub!"); }

public int getPrimaryError() { throw new RuntimeException("Stub!"); }

public java.lang.String getUrl() { throw new RuntimeException("Stub!"); }

public boolean hasError(int error) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public static final int SSL_DATE_INVALID = 4; // 0x4

public static final int SSL_EXPIRED = 1; // 0x1

public static final int SSL_IDMISMATCH = 2; // 0x2

public static final int SSL_INVALID = 5; // 0x5

@Deprecated public static final int SSL_MAX_ERROR = 6; // 0x6

public static final int SSL_NOTYETVALID = 0; // 0x0

public static final int SSL_UNTRUSTED = 3; // 0x3
}

