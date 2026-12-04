package android.support.rastermill;

import android.graphics.Bitmap;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class FrameSequence {
    private final int mHeight;
    private final int mWidth;
    private final boolean vA;
    private final int vB;
    private final int vC;
    private final long vz;

    private static native long nativeCreateState(long j);

    private static native FrameSequence nativeDecodeByteArray(byte[] bArr, int i, int i2);

    private static native FrameSequence nativeDecodeByteBuffer(ByteBuffer byteBuffer, int i, int i2);

    private static native FrameSequence nativeDecodeStream(InputStream inputStream, byte[] bArr);

    private static native void nativeDestroyFrameSequence(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeDestroyState(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public static native long nativeGetFrame(long j, int i, Bitmap bitmap, int i2);

    static {
        System.loadLibrary("framesequence");
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public boolean isOpaque() {
        return this.vA;
    }

    public int getFrameCount() {
        return this.vB;
    }

    public int ei() {
        return this.vC;
    }

    private FrameSequence(long j, int i, int i2, boolean z, int i3, int i4) {
        this.vz = j;
        this.mWidth = i;
        this.mHeight = i2;
        this.vA = z;
        this.vB = i3;
        this.vC = i4;
    }

    public static FrameSequence b(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException();
        }
        return nativeDecodeStream(inputStream, new byte[16384]);
    }

    a ej() {
        long j = this.vz;
        if (j == 0) {
            throw new IllegalStateException("attempted to use incorrectly built FrameSequence");
        }
        long jNativeCreateState = nativeCreateState(j);
        if (jNativeCreateState == 0) {
            return null;
        }
        return new a(jNativeCreateState);
    }

    protected void finalize() throws Throwable {
        try {
            if (this.vz != 0) {
                nativeDestroyFrameSequence(this.vz);
            }
        } finally {
            super.finalize();
        }
    }

    static class a {
        private long vD;

        public a(long j) {
            this.vD = j;
        }

        public void destroy() {
            long j = this.vD;
            if (j != 0) {
                FrameSequence.nativeDestroyState(j);
                this.vD = 0L;
            }
        }

        public long a(int i, Bitmap bitmap, int i2) {
            if (bitmap == null || bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                throw new IllegalArgumentException("Bitmap passed must be non-null and ARGB_8888");
            }
            long j = this.vD;
            if (j != 0) {
                return FrameSequence.nativeGetFrame(j, i, bitmap, i2);
            }
            throw new IllegalStateException("attempted to draw destroyed FrameSequenceState");
        }
    }
}
