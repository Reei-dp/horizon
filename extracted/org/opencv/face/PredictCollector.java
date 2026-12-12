//
// This file is auto-generated. Please don't modify it!
//
package org.opencv.face;



// C++: class PredictCollector
/**
 * Abstract base class for all strategies of prediction result handling
 */
public class PredictCollector {

    protected final long nativeObj;
    protected PredictCollector(long addr) {
      nativeObj = addr;
      long nativeObjCopy = nativeObj;
 org.opencv.core.Mat.cleaner.register(this, () -> delete(nativeObjCopy));
    }

    public long getNativeObjAddr() { return nativeObj; }

    // internal usage only
    public static PredictCollector __fromPtr__(long addr) { return new PredictCollector(addr); }



    // native support for java finalize() or cleaner
    private static native void delete(long nativeObj);

}
