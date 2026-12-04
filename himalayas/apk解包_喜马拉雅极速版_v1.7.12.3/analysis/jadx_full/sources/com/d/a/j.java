package com.d.a;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public interface j {
    a a(Uri uri, int i) throws IOException;

    void shutdown();

    public static class b extends IOException {
        final boolean bag;
        final int responseCode;

        public b(String str, int i, int i2) {
            super(str);
            this.bag = q.gn(i);
            this.responseCode = i2;
        }
    }

    public static class a {
        final Bitmap auJ;
        final InputStream bad;
        final boolean bae;
        final long baf;

        @Deprecated
        public a(Bitmap bitmap, boolean z) {
            if (bitmap == null) {
                throw new IllegalArgumentException("Bitmap may not be null.");
            }
            this.bad = null;
            this.auJ = bitmap;
            this.bae = z;
            this.baf = -1L;
        }

        public a(InputStream inputStream, boolean z, long j) {
            if (inputStream == null) {
                throw new IllegalArgumentException("Stream may not be null.");
            }
            this.bad = inputStream;
            this.auJ = null;
            this.bae = z;
            this.baf = j;
        }

        public InputStream getInputStream() {
            return this.bad;
        }

        @Deprecated
        public Bitmap getBitmap() {
            return this.auJ;
        }

        public long getContentLength() {
            return this.baf;
        }
    }
}
