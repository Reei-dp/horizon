/*
 * Copyright (C) 2006 The Android Open Source Project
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


package android.text.method;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class DigitsKeyListener extends android.text.method.NumberKeyListener {

@Deprecated
public DigitsKeyListener() { throw new RuntimeException("Stub!"); }

@Deprecated
public DigitsKeyListener(boolean sign, boolean decimal) { throw new RuntimeException("Stub!"); }

public DigitsKeyListener(@android.annotation.Nullable java.util.Locale locale) { throw new RuntimeException("Stub!"); }

public DigitsKeyListener(@android.annotation.Nullable java.util.Locale locale, boolean sign, boolean decimal) { throw new RuntimeException("Stub!"); }

public java.lang.CharSequence filter(java.lang.CharSequence source, int start, int end, android.text.Spanned dest, int dstart, int dend) { throw new RuntimeException("Stub!"); }

protected char[] getAcceptedChars() { throw new RuntimeException("Stub!"); }

public int getInputType() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public static android.text.method.DigitsKeyListener getInstance() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public static android.text.method.DigitsKeyListener getInstance(boolean sign, boolean decimal) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.text.method.DigitsKeyListener getInstance(@android.annotation.NonNull java.lang.String accepted) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.text.method.DigitsKeyListener getInstance(@android.annotation.Nullable java.util.Locale locale) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull
public static android.text.method.DigitsKeyListener getInstance(@android.annotation.Nullable java.util.Locale locale, boolean sign, boolean decimal) { throw new RuntimeException("Stub!"); }
}

