/*
 * Copyright (C) 2025 The Android Open Source Project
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


package android.system;


/**
 * Corresponds to C's {@code struct Dl_info}.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class StructDlInfo {

public StructDlInfo(java.lang.String dli_fname, long dli_fbase, java.lang.String dli_sname, long dli_saddr) { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/** Base address at which shared object is loaded */

public final long dli_fbase;
{ dli_fbase = 0; }

/** Pathname of shared object that contains address */

public final java.lang.String dli_fname;
{ dli_fname = null; }

/** Exact address of symbol named in dli_sname */

public final long dli_saddr;
{ dli_saddr = 0; }

/** Name of symbol whose definition overlaps addr */

public final java.lang.String dli_sname;
{ dli_sname = null; }
}

