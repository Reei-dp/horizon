//
// This file is auto-generated. Please don't modify it!
//
package org.opencv.text;



// C++: class BaseOCR

public class BaseOCR {

    protected final long nativeObj;
    protected BaseOCR(long addr) {
      nativeObj = addr;
      long nativeObjCopy = nativeObj;
 org.opencv.core.Mat.cleaner.register(this, () -> delete(nativeObjCopy));
    }

    public long getNativeObjAddr() { return nativeObj; }

    // internal usage only
    public static BaseOCR __fromPtr__(long addr) { return new BaseOCR(addr); }



    // native support for java finalize() or cleaner
    private static native void delete(long nativeObj);

}
