package pl.droidsonroids.gif;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.Surface;
import java.io.FileDescriptor;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class GifInfoHandle {
    private volatile long dUo;

    private static native void bindSurface(long j, Surface surface, long[] jArr);

    private static native void free(long j);

    private static native long getAllocationByteCount(long j);

    private static native int getCurrentFrameIndex(long j);

    private static native int getCurrentLoop(long j);

    private static native int getCurrentPosition(long j);

    private static native int getDuration(long j);

    private static native int getHeight(long j);

    private static native int getLoopCount(long j);

    private static native long getMetadataByteCount(long j);

    private static native int getNativeErrorCode(long j);

    private static native int getNumberOfFrames(long j);

    private static native long[] getSavedState(long j);

    private static native int getWidth(long j);

    private static native boolean isOpaque(long j);

    static native long openFd(FileDescriptor fileDescriptor, long j) throws GifIOException;

    static native long openFile(String str) throws GifIOException;

    private static native void postUnbindSurface(long j);

    private static native long renderFrame(long j, Bitmap bitmap);

    private static native boolean reset(long j);

    private static native long restoreRemainder(long j);

    private static native int restoreSavedState(long j, long[] jArr, Bitmap bitmap);

    private static native void saveRemainder(long j);

    private static native void seekToTime(long j, int i, Bitmap bitmap);

    private static native void setOptions(long j, char c, boolean z);

    private static native void setSpeedFactor(long j, float f);

    static {
        i.ga(null);
    }

    GifInfoHandle() {
    }

    GifInfoHandle(String str) throws GifIOException {
        this.dUo = openFile(str);
    }

    GifInfoHandle(AssetFileDescriptor assetFileDescriptor) throws IOException {
        try {
            this.dUo = openFd(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset());
        } finally {
            try {
                assetFileDescriptor.close();
            } catch (IOException unused) {
            }
        }
    }

    static GifInfoHandle c(ContentResolver contentResolver, Uri uri) throws IOException {
        if ("file".equals(uri.getScheme())) {
            return new GifInfoHandle(uri.getPath());
        }
        return new GifInfoHandle(contentResolver.openAssetFileDescriptor(uri, "r"));
    }

    synchronized long t(Bitmap bitmap) {
        return renderFrame(this.dUo, bitmap);
    }

    void a(Surface surface, long[] jArr) {
        bindSurface(this.dUo, surface, jArr);
    }

    synchronized void recycle() {
        free(this.dUo);
        this.dUo = 0L;
    }

    synchronized long aGM() {
        return restoreRemainder(this.dUo);
    }

    synchronized boolean reset() {
        return reset(this.dUo);
    }

    synchronized void aGN() {
        saveRemainder(this.dUo);
    }

    synchronized int getLoopCount() {
        return getLoopCount(this.dUo);
    }

    synchronized int aGO() {
        return getNativeErrorCode(this.dUo);
    }

    void ap(float f) {
        if (f <= 0.0f || Float.isNaN(f)) {
            throw new IllegalArgumentException("Speed factor is not positive");
        }
        if (f < 4.656613E-10f) {
            f = 4.656613E-10f;
        }
        synchronized (this) {
            setSpeedFactor(this.dUo, f);
        }
    }

    synchronized int getDuration() {
        return getDuration(this.dUo);
    }

    synchronized int getCurrentPosition() {
        return getCurrentPosition(this.dUo);
    }

    synchronized int aGI() {
        return getCurrentFrameIndex(this.dUo);
    }

    synchronized int aGJ() {
        return getCurrentLoop(this.dUo);
    }

    synchronized void a(int i, Bitmap bitmap) {
        seekToTime(this.dUo, i, bitmap);
    }

    synchronized long aGP() {
        return getAllocationByteCount(this.dUo);
    }

    synchronized long aGQ() {
        return getMetadataByteCount(this.dUo);
    }

    synchronized boolean isRecycled() {
        return this.dUo == 0;
    }

    protected void finalize() throws Throwable {
        try {
            recycle();
        } finally {
            super.finalize();
        }
    }

    synchronized void aGR() {
        postUnbindSurface(this.dUo);
    }

    synchronized long[] aGS() {
        return getSavedState(this.dUo);
    }

    synchronized int a(long[] jArr, Bitmap bitmap) {
        return restoreSavedState(this.dUo, jArr, bitmap);
    }

    void a(char c, boolean z) {
        setOptions(this.dUo, c, z);
    }

    synchronized int getWidth() {
        return getWidth(this.dUo);
    }

    synchronized int getHeight() {
        return getHeight(this.dUo);
    }

    synchronized int getNumberOfFrames() {
        return getNumberOfFrames(this.dUo);
    }

    synchronized boolean isOpaque() {
        return isOpaque(this.dUo);
    }
}
