/*
 * Copyright (C) 2008-2012 The Android Open Source Project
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


package android.renderscript;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class RenderScript {

@Deprecated
RenderScript() { throw new RuntimeException("Stub!"); }

@Deprecated
public void contextDump() { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.renderscript.RenderScript create(android.content.Context ctx) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.renderscript.RenderScript create(android.content.Context ctx, android.renderscript.RenderScript.ContextType ct) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.renderscript.RenderScript create(android.content.Context ctx, android.renderscript.RenderScript.ContextType ct, int flags) { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.renderscript.RenderScript createMultiContext(android.content.Context ctx, android.renderscript.RenderScript.ContextType ct, int flags, int API_number) { throw new RuntimeException("Stub!"); }

@Deprecated
public void destroy() { throw new RuntimeException("Stub!"); }

@Deprecated
protected void finalize() throws java.lang.Throwable { throw new RuntimeException("Stub!"); }

@Deprecated
public void finish() { throw new RuntimeException("Stub!"); }

@Deprecated
public final android.content.Context getApplicationContext() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.renderscript.RenderScript.RSErrorHandler getErrorHandler() { throw new RuntimeException("Stub!"); }

@Deprecated
public android.renderscript.RenderScript.RSMessageHandler getMessageHandler() { throw new RuntimeException("Stub!"); }

@Deprecated
public static long getMinorVersion() { throw new RuntimeException("Stub!"); }

@Deprecated
public static void releaseAllContexts() { throw new RuntimeException("Stub!"); }

@Deprecated
public void sendMessage(int id, int[] data) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setErrorHandler(android.renderscript.RenderScript.RSErrorHandler msg) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setMessageHandler(android.renderscript.RenderScript.RSMessageHandler msg) { throw new RuntimeException("Stub!"); }

@Deprecated
public void setPriority(android.renderscript.RenderScript.Priority p) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int CREATE_FLAG_LOW_LATENCY = 2; // 0x2

@Deprecated public static final int CREATE_FLAG_LOW_POWER = 4; // 0x4

@Deprecated public static final int CREATE_FLAG_NONE = 0; // 0x0
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public enum ContextType {
@Deprecated
DEBUG,
@Deprecated
NORMAL,
@Deprecated
PROFILE;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public enum Priority {
@Deprecated
LOW,
@Deprecated
NORMAL;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class RSErrorHandler implements java.lang.Runnable {

@Deprecated
public RSErrorHandler() { throw new RuntimeException("Stub!"); }

@Deprecated
public void run() { throw new RuntimeException("Stub!"); }

@Deprecated protected java.lang.String mErrorMessage;

@Deprecated protected int mErrorNum;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class RSMessageHandler implements java.lang.Runnable {

@Deprecated
public RSMessageHandler() { throw new RuntimeException("Stub!"); }

@Deprecated
public void run() { throw new RuntimeException("Stub!"); }

@Deprecated protected int[] mData;

@Deprecated protected int mID;

@Deprecated protected int mLength;
}

}

