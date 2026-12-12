/*
 * Copyright 2019 The Android Open Source Project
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

package android.app.blob;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class BlobStoreManager {

BlobStoreManager() { throw new RuntimeException("Stub!"); }

public void abandonSession(long sessionId) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void acquireLease(@android.annotation.NonNull android.app.blob.BlobHandle blobHandle, int descriptionResId) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void acquireLease(@android.annotation.NonNull android.app.blob.BlobHandle blobHandle, int descriptionResId, long leaseExpiryTimeMillis) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void acquireLease(@android.annotation.NonNull android.app.blob.BlobHandle blobHandle, @android.annotation.NonNull java.lang.CharSequence description) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void acquireLease(@android.annotation.NonNull android.app.blob.BlobHandle blobHandle, @android.annotation.NonNull java.lang.CharSequence description, long leaseExpiryTimeMillis) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public long createSession(@android.annotation.NonNull android.app.blob.BlobHandle blobHandle) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.app.blob.BlobHandle> getLeasedBlobs() throws java.io.IOException { throw new RuntimeException("Stub!"); }

public long getRemainingLeaseQuotaBytes() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.ParcelFileDescriptor openBlob(@android.annotation.NonNull android.app.blob.BlobHandle blobHandle) throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.app.blob.BlobStoreManager.Session openSession(long sessionId) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void releaseLease(@android.annotation.NonNull android.app.blob.BlobHandle blobHandle) throws java.io.IOException { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static class Session implements java.io.Closeable {

Session() { throw new RuntimeException("Stub!"); }

public void abandon() throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void allowPackageAccess(@android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull byte[] certificate) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void allowPublicAccess() throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void allowSameSignatureAccess() throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void close() throws java.io.IOException { throw new RuntimeException("Stub!"); }

public void commit(@android.annotation.NonNull java.util.concurrent.Executor executor, @android.annotation.NonNull java.util.function.Consumer<java.lang.Integer> resultCallback) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public long getSize() throws java.io.IOException { throw new RuntimeException("Stub!"); }

public boolean isPackageAccessAllowed(@android.annotation.NonNull java.lang.String packageName, @android.annotation.NonNull byte[] certificate) throws java.io.IOException { throw new RuntimeException("Stub!"); }

public boolean isPublicAccessAllowed() throws java.io.IOException { throw new RuntimeException("Stub!"); }

public boolean isSameSignatureAccessAllowed() throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.ParcelFileDescriptor openRead() throws java.io.IOException { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.os.ParcelFileDescriptor openWrite(long offsetBytes, long lengthBytes) throws java.io.IOException { throw new RuntimeException("Stub!"); }
}

}

