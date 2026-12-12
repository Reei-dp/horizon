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


package android.net.rtp;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class AudioCodec {

@Deprecated
AudioCodec() { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.net.rtp.AudioCodec getCodec(int type, java.lang.String rtpmap, java.lang.String fmtp) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.net.rtp.AudioCodec[] getCodecs() { throw new RuntimeException("Stub!"); }

@Deprecated public static final android.net.rtp.AudioCodec AMR;
static { AMR = null; }

@Deprecated public static final android.net.rtp.AudioCodec GSM;
static { GSM = null; }

@Deprecated public static final android.net.rtp.AudioCodec GSM_EFR;
static { GSM_EFR = null; }

@Deprecated public static final android.net.rtp.AudioCodec PCMA;
static { PCMA = null; }

@Deprecated public static final android.net.rtp.AudioCodec PCMU;
static { PCMU = null; }

@Deprecated public final java.lang.String fmtp;
{ fmtp = null; }

@Deprecated public final java.lang.String rtpmap;
{ rtpmap = null; }

@Deprecated public final int type;
{ type = 0; }
}

