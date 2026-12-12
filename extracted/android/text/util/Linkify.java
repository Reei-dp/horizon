/*
 * Copyright (C) 2007 The Android Open Source Project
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


package android.text.util;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class Linkify {

public Linkify() { throw new RuntimeException("Stub!"); }

public static final boolean addLinks(@android.annotation.NonNull android.text.Spannable text, int mask) { throw new RuntimeException("Stub!"); }

public static final boolean addLinks(@android.annotation.NonNull android.text.Spannable text, int mask, @android.annotation.Nullable java.util.function.Function<java.lang.String,android.text.style.URLSpan> urlSpanFactory) { throw new RuntimeException("Stub!"); }

public static final boolean addLinks(@android.annotation.NonNull android.text.Spannable text, @android.annotation.NonNull java.util.regex.Pattern pattern, @android.annotation.Nullable java.lang.String scheme) { throw new RuntimeException("Stub!"); }

public static final boolean addLinks(@android.annotation.NonNull android.text.Spannable spannable, @android.annotation.NonNull java.util.regex.Pattern pattern, @android.annotation.Nullable java.lang.String scheme, @android.annotation.Nullable android.text.util.Linkify.MatchFilter matchFilter, @android.annotation.Nullable android.text.util.Linkify.TransformFilter transformFilter) { throw new RuntimeException("Stub!"); }

public static final boolean addLinks(@android.annotation.NonNull android.text.Spannable spannable, @android.annotation.NonNull java.util.regex.Pattern pattern, @android.annotation.Nullable java.lang.String defaultScheme, @android.annotation.Nullable java.lang.String[] schemes, @android.annotation.Nullable android.text.util.Linkify.MatchFilter matchFilter, @android.annotation.Nullable android.text.util.Linkify.TransformFilter transformFilter) { throw new RuntimeException("Stub!"); }

public static final boolean addLinks(@android.annotation.NonNull android.text.Spannable spannable, @android.annotation.NonNull java.util.regex.Pattern pattern, @android.annotation.Nullable java.lang.String defaultScheme, @android.annotation.Nullable java.lang.String[] schemes, @android.annotation.Nullable android.text.util.Linkify.MatchFilter matchFilter, @android.annotation.Nullable android.text.util.Linkify.TransformFilter transformFilter, @android.annotation.Nullable java.util.function.Function<java.lang.String,android.text.style.URLSpan> urlSpanFactory) { throw new RuntimeException("Stub!"); }

public static final boolean addLinks(@android.annotation.NonNull android.widget.TextView text, int mask) { throw new RuntimeException("Stub!"); }

public static final void addLinks(@android.annotation.NonNull android.widget.TextView text, @android.annotation.NonNull java.util.regex.Pattern pattern, @android.annotation.Nullable java.lang.String scheme) { throw new RuntimeException("Stub!"); }

public static final void addLinks(@android.annotation.NonNull android.widget.TextView text, @android.annotation.NonNull java.util.regex.Pattern pattern, @android.annotation.Nullable java.lang.String scheme, @android.annotation.Nullable android.text.util.Linkify.MatchFilter matchFilter, @android.annotation.Nullable android.text.util.Linkify.TransformFilter transformFilter) { throw new RuntimeException("Stub!"); }

public static final void addLinks(@android.annotation.NonNull android.widget.TextView text, @android.annotation.NonNull java.util.regex.Pattern pattern, @android.annotation.Nullable java.lang.String defaultScheme, @android.annotation.Nullable java.lang.String[] schemes, @android.annotation.Nullable android.text.util.Linkify.MatchFilter matchFilter, @android.annotation.Nullable android.text.util.Linkify.TransformFilter transformFilter) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int ALL = 15; // 0xf

public static final int EMAIL_ADDRESSES = 2; // 0x2

@Deprecated public static final int MAP_ADDRESSES = 8; // 0x8

public static final int PHONE_NUMBERS = 4; // 0x4

public static final int WEB_URLS = 1; // 0x1

public static final android.text.util.Linkify.MatchFilter sPhoneNumberMatchFilter;
static { sPhoneNumberMatchFilter = null; }

public static final android.text.util.Linkify.TransformFilter sPhoneNumberTransformFilter;
static { sPhoneNumberTransformFilter = null; }

public static final android.text.util.Linkify.MatchFilter sUrlMatchFilter;
static { sUrlMatchFilter = null; }
@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface MatchFilter {

public boolean acceptMatch(java.lang.CharSequence s, int start, int end);
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static interface TransformFilter {

public java.lang.String transformUrl(java.util.regex.Matcher match, java.lang.String url);
}

}

