package com.d.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    boolean Bt() {
        return false;
    }

    public abstract a a(x xVar, int i) throws IOException;

    public abstract boolean a(x xVar);

    boolean a(boolean z, NetworkInfo networkInfo) {
        return false;
    }

    int getRetryCount() {
        return 0;
    }

    public static final class a {
        private final u.d aZA;
        private final int aZC;
        private final Bitmap auJ;
        private final InputStream bad;

        public a(Bitmap bitmap, u.d dVar) {
            this((Bitmap) ah.f(bitmap, "bitmap == null"), null, dVar, 0);
        }

        public a(InputStream inputStream, u.d dVar) {
            this(null, (InputStream) ah.f(inputStream, "stream == null"), dVar, 0);
        }

        a(Bitmap bitmap, InputStream inputStream, u.d dVar, int i) {
            if (!((inputStream != null) ^ (bitmap != null))) {
                throw new AssertionError();
            }
            this.auJ = bitmap;
            this.bad = inputStream;
            this.aZA = (u.d) ah.f(dVar, "loadedFrom == null");
            this.aZC = i;
        }

        public Bitmap getBitmap() {
            return this.auJ;
        }

        public InputStream BU() {
            return this.bad;
        }

        public u.d Bx() {
            return this.aZA;
        }

        int BV() {
            return this.aZC;
        }
    }

    static BitmapFactory.Options f(x xVar) {
        boolean zBG = xVar.BG();
        boolean z = xVar.bby != null;
        BitmapFactory.Options options = null;
        if (zBG || z || xVar.bbx) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = zBG;
            options.inInputShareable = xVar.bbx;
            options.inPurgeable = xVar.bbx;
            if (z) {
                options.inPreferredConfig = xVar.bby;
            }
        }
        return options;
    }

    static boolean a(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    static void a(int i, int i2, BitmapFactory.Options options, x xVar) {
        a(i, i2, options.outWidth, options.outHeight, options, xVar);
    }

    static void a(int i, int i2, int i3, int i4, BitmapFactory.Options options, x xVar) {
        int iMin;
        if (i4 <= i2 && i3 <= i) {
            iMin = 1;
        } else if (i2 == 0) {
            iMin = (int) Math.floor(i3 / i);
        } else if (i == 0) {
            iMin = (int) Math.floor(i4 / i2);
        } else {
            int iFloor = (int) Math.floor(i4 / i2);
            int iFloor2 = (int) Math.floor(i3 / i);
            if (xVar.bbr) {
                iMin = Math.max(iFloor, iFloor2);
            } else {
                iMin = Math.min(iFloor, iFloor2);
            }
        }
        options.inSampleSize = iMin;
        options.inJustDecodeBounds = false;
    }
}
