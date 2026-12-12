/*
 * Copyright (C) 2012 The Android Open Source Project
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


package android.security;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public final class KeyPairGeneratorSpec implements java.security.spec.AlgorithmParameterSpec {

@Deprecated
KeyPairGeneratorSpec() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public java.security.spec.AlgorithmParameterSpec getAlgorithmParameterSpec() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.content.Context getContext() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public java.util.Date getEndDate() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getKeySize() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public java.lang.String getKeyType() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getKeystoreAlias() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public java.math.BigInteger getSerialNumber() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public java.util.Date getStartDate() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public javax.security.auth.x500.X500Principal getSubjectDN() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isEncryptionRequired() { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Builder {

@Deprecated
public Builder(@android.annotation.NonNull android.content.Context context) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec build() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.security.KeyPairGeneratorSpec.Builder setAlgorithmParameterSpec(@android.annotation.NonNull java.security.spec.AlgorithmParameterSpec spec) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec.Builder setAlias(@android.annotation.NonNull java.lang.String alias) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec.Builder setEncryptionRequired() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec.Builder setEndDate(@android.annotation.NonNull java.util.Date endDate) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec.Builder setKeySize(int keySize) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec.Builder setKeyType(@android.annotation.NonNull java.lang.String keyType) throws java.security.NoSuchAlgorithmException { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec.Builder setSerialNumber(@android.annotation.NonNull java.math.BigInteger serialNumber) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec.Builder setStartDate(@android.annotation.NonNull java.util.Date startDate) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.security.KeyPairGeneratorSpec.Builder setSubject(@android.annotation.NonNull javax.security.auth.x500.X500Principal subject) { throw new RuntimeException("Stub!"); }
}

}

