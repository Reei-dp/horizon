/*
 * Copyright (C) 2007 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, softwareViewDebug
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package android.view;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class ViewDebug {

public ViewDebug() { throw new RuntimeException("Stub!"); }

public static void dumpCapturedView(java.lang.String tag, java.lang.Object view) { throw new RuntimeException("Stub!"); }

@Deprecated
public static void startHierarchyTracing(java.lang.String prefix, android.view.View view) { throw new RuntimeException("Stub!"); }

@Deprecated
public static void startRecyclerTracing(java.lang.String prefix, android.view.View view) { throw new RuntimeException("Stub!"); }

@Deprecated
public static void stopHierarchyTracing() { throw new RuntimeException("Stub!"); }

@Deprecated
public static void stopRecyclerTracing() { throw new RuntimeException("Stub!"); }

@Deprecated
public static void trace(android.view.View view, android.view.ViewDebug.HierarchyTraceType type) { throw new RuntimeException("Stub!"); }

@Deprecated
public static void trace(android.view.View view, android.view.ViewDebug.RecyclerTraceType type, int... parameters) { throw new RuntimeException("Stub!"); }

@Deprecated public static final boolean TRACE_HIERARCHY = false;

@Deprecated public static final boolean TRACE_RECYCLER = false;
@SuppressWarnings({"unchecked", "deprecation", "all"})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD})
public static @interface CapturedViewProperty {

public boolean retrieveReturn() default false;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD})
public static @interface ExportedProperty {

public java.lang.String category() default "";

public boolean deepExport() default false;

public android.view.ViewDebug.FlagToString[] flagMapping() default {};

public boolean formatToHexString() default false;

public boolean hasAdjacentMapping() default false;

public android.view.ViewDebug.IntToString[] indexMapping() default {};

public android.view.ViewDebug.IntToString[] mapping() default {};

public java.lang.String prefix() default "";

public boolean resolveId() default false;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE})
public static @interface FlagToString {

public int equals();

public int mask();

public java.lang.String name();

public boolean outputIf() default true;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public enum HierarchyTraceType {
@Deprecated
BUILD_CACHE,
@Deprecated
DRAW,
@Deprecated
INVALIDATE,
@Deprecated
INVALIDATE_CHILD,
@Deprecated
INVALIDATE_CHILD_IN_PARENT,
@Deprecated
ON_LAYOUT,
@Deprecated
ON_MEASURE,
@Deprecated
REQUEST_LAYOUT;
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({java.lang.annotation.ElementType.TYPE})
public static @interface IntToString {

public int from();

public java.lang.String to();
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public enum RecyclerTraceType {
@Deprecated
BIND_VIEW,
@Deprecated
MOVE_FROM_ACTIVE_TO_SCRAP_HEAP,
@Deprecated
MOVE_TO_SCRAP_HEAP,
@Deprecated
NEW_VIEW,
@Deprecated
RECYCLE_FROM_ACTIVE_HEAP,
@Deprecated
RECYCLE_FROM_SCRAP_HEAP;
}

}

