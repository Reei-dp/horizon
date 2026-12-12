/*
 * Copyright (C) 2015 The Android Open Source Project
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


package android.mtp;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class MtpEvent {

MtpEvent() { throw new RuntimeException("Stub!"); }

public int getDevicePropCode() { throw new RuntimeException("Stub!"); }

public int getEventCode() { throw new RuntimeException("Stub!"); }

public int getObjectFormatCode() { throw new RuntimeException("Stub!"); }

public int getObjectHandle() { throw new RuntimeException("Stub!"); }

public int getObjectPropCode() { throw new RuntimeException("Stub!"); }

public int getParameter1() { throw new RuntimeException("Stub!"); }

public int getParameter2() { throw new RuntimeException("Stub!"); }

public int getParameter3() { throw new RuntimeException("Stub!"); }

public int getStorageId() { throw new RuntimeException("Stub!"); }

public int getTransactionId() { throw new RuntimeException("Stub!"); }

public static final int EVENT_CANCEL_TRANSACTION = 16385; // 0x4001

public static final int EVENT_CAPTURE_COMPLETE = 16397; // 0x400d

public static final int EVENT_DEVICE_INFO_CHANGED = 16392; // 0x4008

public static final int EVENT_DEVICE_PROP_CHANGED = 16390; // 0x4006

public static final int EVENT_DEVICE_RESET = 16395; // 0x400b

public static final int EVENT_OBJECT_ADDED = 16386; // 0x4002

public static final int EVENT_OBJECT_INFO_CHANGED = 16391; // 0x4007

public static final int EVENT_OBJECT_PROP_CHANGED = 51201; // 0xc801

public static final int EVENT_OBJECT_PROP_DESC_CHANGED = 51202; // 0xc802

public static final int EVENT_OBJECT_REFERENCES_CHANGED = 51203; // 0xc803

public static final int EVENT_OBJECT_REMOVED = 16387; // 0x4003

public static final int EVENT_REQUEST_OBJECT_TRANSFER = 16393; // 0x4009

public static final int EVENT_STORAGE_INFO_CHANGED = 16396; // 0x400c

public static final int EVENT_STORE_ADDED = 16388; // 0x4004

public static final int EVENT_STORE_FULL = 16394; // 0x400a

public static final int EVENT_STORE_REMOVED = 16389; // 0x4005

public static final int EVENT_UNDEFINED = 16384; // 0x4000

public static final int EVENT_UNREPORTED_STATUS = 16398; // 0x400e
}

