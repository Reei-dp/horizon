/*
 * Copyright (C) 2010 The Android Open Source Project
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


package android.net.sip;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class SipProfile implements java.lang.Cloneable, android.os.Parcelable, java.io.Serializable {

@Deprecated
SipProfile() { throw new RuntimeException("Stub!"); }

@Deprecated
public int describeContents() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getAuthUserName() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getAutoRegistration() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getDisplayName() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getPassword() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getPort() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getProfileName() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getProtocol() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getProxyAddress() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean getSendKeepAlive() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getSipDomain() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getUriString() { throw new RuntimeException("Stub!"); }

@Deprecated
public java.lang.String getUserName() { throw new RuntimeException("Stub!"); }

@Deprecated
public void setCallingUid(int uid) { throw new RuntimeException("Stub!"); }

@Deprecated
public void writeToParcel(android.os.Parcel out, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated public static final android.os.Parcelable.Creator<android.net.sip.SipProfile> CREATOR;
static { CREATOR = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class Builder {

@Deprecated
public Builder(android.net.sip.SipProfile profile) { throw new RuntimeException("Stub!"); }

@Deprecated
public Builder(java.lang.String uriString) throws java.text.ParseException { throw new RuntimeException("Stub!"); }

@Deprecated
public Builder(java.lang.String username, java.lang.String serverDomain) throws java.text.ParseException { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile build() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setAuthUserName(java.lang.String name) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setAutoRegistration(boolean flag) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setDisplayName(java.lang.String displayName) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setOutboundProxy(java.lang.String outboundProxy) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setPassword(java.lang.String password) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setPort(int port) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setProfileName(java.lang.String name) { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setProtocol(java.lang.String protocol) throws java.lang.IllegalArgumentException { throw new RuntimeException("Stub!"); }

@Deprecated
public android.net.sip.SipProfile.Builder setSendKeepAlive(boolean flag) { throw new RuntimeException("Stub!"); }
}

}

