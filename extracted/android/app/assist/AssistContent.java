
package android.app.assist;

@SuppressWarnings({"unchecked", "deprecation", "all"})
public class AssistContent implements android.os.Parcelable {

public AssistContent() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

public android.content.ClipData getClipData() { throw new RuntimeException("Stub!"); }

public android.os.Bundle getExtras() { throw new RuntimeException("Stub!"); }

public android.content.Intent getIntent() { throw new RuntimeException("Stub!"); }

@android.annotation.Nullable
public android.net.Uri getSessionTransferUri() { throw new RuntimeException("Stub!"); }

public java.lang.String getStructuredData() { throw new RuntimeException("Stub!"); }

public android.net.Uri getWebUri() { throw new RuntimeException("Stub!"); }

public boolean isAppProvidedIntent() { throw new RuntimeException("Stub!"); }

public boolean isAppProvidedWebUri() { throw new RuntimeException("Stub!"); }

public void setClipData(android.content.ClipData clip) { throw new RuntimeException("Stub!"); }

public void setIntent(android.content.Intent intent) { throw new RuntimeException("Stub!"); }

public void setSessionTransferUri(@android.annotation.Nullable android.net.Uri uri) { throw new RuntimeException("Stub!"); }

public void setStructuredData(java.lang.String structuredData) { throw new RuntimeException("Stub!"); }

public void setWebUri(android.net.Uri uri) { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel dest, int flags) { throw new RuntimeException("Stub!"); }

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.app.assist.AssistContent> CREATOR;
static { CREATOR = null; }

public static final java.lang.String EXTRA_APP_FUNCTION_DATA = "android.app.assist.extra.APP_FUNCTION_DATA";
}

