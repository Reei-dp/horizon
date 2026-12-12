/*
 * Copyright (C) 2017 The Android Open Source Project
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

package android.provider;

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public class FontsContract {

@Deprecated
FontsContract() { throw new RuntimeException("Stub!"); }

@Deprecated
public static android.graphics.Typeface buildTypeface(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull android.provider.FontsContract.FontInfo[] fonts) { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public static android.provider.FontsContract.FontFamilyResult fetchFonts(@android.annotation.NonNull android.content.Context context, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull android.provider.FontRequest request) throws android.content.pm.PackageManager.NameNotFoundException { throw new RuntimeException("Stub!"); }

@Deprecated
public static void requestFonts(@android.annotation.NonNull android.content.Context context, @android.annotation.NonNull android.provider.FontRequest request, @android.annotation.NonNull android.os.Handler handler, @android.annotation.Nullable android.os.CancellationSignal cancellationSignal, @android.annotation.NonNull android.provider.FontsContract.FontRequestCallback callback) { throw new RuntimeException("Stub!"); }
@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static final class Columns implements android.provider.BaseColumns {

@Deprecated
Columns() { throw new RuntimeException("Stub!"); }

@Deprecated public static final java.lang.String FILE_ID = "file_id";

@Deprecated public static final java.lang.String ITALIC = "font_italic";

@Deprecated public static final java.lang.String RESULT_CODE = "result_code";

@Deprecated public static final int RESULT_CODE_FONT_NOT_FOUND = 1; // 0x1

@Deprecated public static final int RESULT_CODE_FONT_UNAVAILABLE = 2; // 0x2

@Deprecated public static final int RESULT_CODE_MALFORMED_QUERY = 3; // 0x3

@Deprecated public static final int RESULT_CODE_OK = 0; // 0x0

@Deprecated public static final java.lang.String TTC_INDEX = "font_ttc_index";

@Deprecated public static final java.lang.String VARIATION_SETTINGS = "font_variation_settings";

@Deprecated public static final java.lang.String WEIGHT = "font_weight";
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class FontFamilyResult {

@Deprecated
FontFamilyResult() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.provider.FontsContract.FontInfo[] getFonts() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getStatusCode() { throw new RuntimeException("Stub!"); }

@Deprecated public static final int STATUS_OK = 0; // 0x0

@Deprecated public static final int STATUS_REJECTED = 3; // 0x3

@Deprecated public static final int STATUS_UNEXPECTED_DATA_PROVIDED = 2; // 0x2

@Deprecated public static final int STATUS_WRONG_CERTIFICATES = 1; // 0x1
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class FontInfo {

@Deprecated
FontInfo() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.Nullable
public android.graphics.fonts.FontVariationAxis[] getAxes() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getResultCode() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getTtcIndex() { throw new RuntimeException("Stub!"); }

@Deprecated
@android.annotation.NonNull
public android.net.Uri getUri() { throw new RuntimeException("Stub!"); }

@Deprecated
public int getWeight() { throw new RuntimeException("Stub!"); }

@Deprecated
public boolean isItalic() { throw new RuntimeException("Stub!"); }
}

@SuppressWarnings({"unchecked", "deprecation", "all"})
@Deprecated
public static class FontRequestCallback {

@Deprecated
public FontRequestCallback() { throw new RuntimeException("Stub!"); }

@Deprecated
public void onTypefaceRequestFailed(int reason) { throw new RuntimeException("Stub!"); }

@Deprecated
public void onTypefaceRetrieved(android.graphics.Typeface typeface) { throw new RuntimeException("Stub!"); }

@Deprecated public static final int FAIL_REASON_FONT_LOAD_ERROR = -3; // 0xfffffffd

@Deprecated public static final int FAIL_REASON_FONT_NOT_FOUND = 1; // 0x1

@Deprecated public static final int FAIL_REASON_FONT_UNAVAILABLE = 2; // 0x2

@Deprecated public static final int FAIL_REASON_MALFORMED_QUERY = 3; // 0x3

@Deprecated public static final int FAIL_REASON_PROVIDER_NOT_FOUND = -1; // 0xffffffff

@Deprecated public static final int FAIL_REASON_WRONG_CERTIFICATES = -2; // 0xfffffffe
}

}

