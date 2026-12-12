//
// This file is auto-generated. Please don't modify it!
//
package org.opencv.ptcloud;



// C++: class PoseGraph

public class PoseGraph {

    protected final long nativeObj;
    protected PoseGraph(long addr) {
      nativeObj = addr;
      long nativeObjCopy = nativeObj;
 org.opencv.core.Mat.cleaner.register(this, () -> delete(nativeObjCopy));
    }

    public long getNativeObjAddr() { return nativeObj; }

    // internal usage only
    public static PoseGraph __fromPtr__(long addr) { return new PoseGraph(addr); }



    // native support for java finalize() or cleaner
    private static native void delete(long nativeObj);

}
