/*
 * Copyright (C) 2013 The Android Open Source Project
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


package android.print;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class PrintManager {

PrintManager() { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public java.util.List<android.print.PrintJob> getPrintJobs() { throw new RuntimeException("Stub!"); }

public boolean isPrintServiceEnabled(@android.annotation.NonNull android.content.ComponentName service) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public android.print.PrintJob print(@android.annotation.NonNull java.lang.String printJobName, @android.annotation.NonNull android.print.PrintDocumentAdapter documentAdapter, @android.annotation.Nullable android.print.PrintAttributes attributes) { throw new RuntimeException("Stub!"); }
}

