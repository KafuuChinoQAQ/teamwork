package com.d.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import android.os.Build;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {
    private static final Object aZn = new Object();
    private static final ThreadLocal<StringBuilder> aZo = new ThreadLocal<StringBuilder>() { // from class: com.d.a.c.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: By, reason: merged with bridge method [inline-methods] */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    };
    private static final AtomicInteger aZp = new AtomicInteger();
    private static final z aZq = new z() { // from class: com.d.a.c.2
        @Override // com.d.a.z
        public boolean a(x xVar) {
            return true;
        }

        @Override // com.d.a.z
        public z.a a(x xVar, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + xVar);
        }
    };
    u.d aZA;
    Exception aZB;
    int aZC;
    int aZD;
    u.e aZE;
    final u aZc;
    final int aZg;
    int aZh;
    a aZl;
    final int aZr = aZp.incrementAndGet();
    final i aZs;
    final d aZt;
    final ab aZu;
    final x aZv;
    final z aZw;
    List<a> aZx;
    Bitmap aZy;
    Future<?> aZz;
    final String key;

    private static boolean b(boolean z, int i, int i2, int i3, int i4) {
        return !z || (i3 != 0 && i > i3) || (i4 != 0 && i2 > i4);
    }

    static int gg(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    static int gh(int i) {
        if (i != 2 && i != 7) {
            switch (i) {
                case 4:
                case 5:
                    break;
                default:
                    return 1;
            }
        }
        return -1;
    }

    c(u uVar, i iVar, d dVar, ab abVar, a aVar, z zVar) {
        this.aZc = uVar;
        this.aZs = iVar;
        this.aZt = dVar;
        this.aZu = abVar;
        this.aZl = aVar;
        this.key = aVar.getKey();
        this.aZv = aVar.Bl();
        this.aZE = aVar.Bq();
        this.aZg = aVar.Bn();
        this.aZh = aVar.Bo();
        this.aZw = zVar;
        this.aZD = zVar.getRetryCount();
    }

    static Bitmap a(InputStream inputStream, x xVar) throws IOException {
        n nVar = new n(inputStream);
        nVar.br(false);
        long jGi = nVar.gi(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        BitmapFactory.Options optionsF = z.f(xVar);
        boolean zA = z.a(optionsF);
        boolean zK = ah.k(nVar);
        boolean z = xVar.bbx && Build.VERSION.SDK_INT < 21;
        nVar.J(jGi);
        if (zK || z) {
            byte[] bArrJ = ah.j(nVar);
            if (zA) {
                BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length, optionsF);
                z.a(xVar.bbn, xVar.bbo, optionsF, xVar);
            }
            return BitmapFactory.decodeByteArray(bArrJ, 0, bArrJ.length, optionsF);
        }
        if (zA) {
            BitmapFactory.decodeStream(nVar, null, optionsF);
            z.a(xVar.bbn, xVar.bbo, optionsF, xVar);
            nVar.J(jGi);
        }
        nVar.br(true);
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(nVar, null, optionsF);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                try {
                    try {
                        c(this.aZv);
                        if (this.aZc.baO) {
                            ah.log("Hunter", "executing", ah.i(this));
                        }
                        this.aZy = Br();
                        if (this.aZy == null) {
                            this.aZs.c(this);
                        } else {
                            this.aZs.a(this);
                        }
                    } catch (IOException e) {
                        this.aZB = e;
                        this.aZs.b(this);
                    }
                } catch (Exception e2) {
                    this.aZB = e2;
                    this.aZs.c(this);
                } catch (OutOfMemoryError e3) {
                    StringWriter stringWriter = new StringWriter();
                    this.aZu.Ca().dump(new PrintWriter(stringWriter));
                    this.aZB = new RuntimeException(stringWriter.toString(), e3);
                    this.aZs.c(this);
                }
            } catch (j.b e4) {
                if (!e4.bag || e4.responseCode != 504) {
                    this.aZB = e4;
                }
                this.aZs.c(this);
            } catch (r.a e5) {
                this.aZB = e5;
                this.aZs.b(this);
            }
        } finally {
            Thread.currentThread().setName("Picasso-Idle");
        }
    }

    Bitmap Br() throws IOException {
        Bitmap bitmapA;
        if (p.gj(this.aZg)) {
            bitmapA = this.aZt.cU(this.key);
            if (bitmapA != null) {
                this.aZu.BW();
                this.aZA = u.d.MEMORY;
                if (this.aZc.baO) {
                    ah.f("Hunter", "decoded", this.aZv.BE(), "from cache");
                }
                return bitmapA;
            }
        } else {
            bitmapA = null;
        }
        this.aZv.aZh = this.aZD == 0 ? q.OFFLINE.index : this.aZh;
        z.a aVarA = this.aZw.a(this.aZv, this.aZh);
        if (aVarA != null) {
            this.aZA = aVarA.Bx();
            this.aZC = aVarA.BV();
            bitmapA = aVarA.getBitmap();
            if (bitmapA == null) {
                InputStream inputStreamBU = aVarA.BU();
                try {
                    Bitmap bitmapA2 = a(inputStreamBU, this.aZv);
                    ah.i(inputStreamBU);
                    bitmapA = bitmapA2;
                } catch (Throwable th) {
                    ah.i(inputStreamBU);
                    throw th;
                }
            }
        }
        if (bitmapA != null) {
            if (this.aZc.baO) {
                ah.log("Hunter", "decoded", this.aZv.BE());
            }
            this.aZu.h(bitmapA);
            if (this.aZv.BH() || this.aZC != 0) {
                synchronized (aZn) {
                    if (this.aZv.BI() || this.aZC != 0) {
                        bitmapA = a(this.aZv, bitmapA, this.aZC);
                        if (this.aZc.baO) {
                            ah.log("Hunter", "transformed", this.aZv.BE());
                        }
                    }
                    if (this.aZv.BJ()) {
                        bitmapA = a(this.aZv.bbm, bitmapA);
                        if (this.aZc.baO) {
                            ah.f("Hunter", "transformed", this.aZv.BE(), "from custom transformations");
                        }
                    }
                }
                if (bitmapA != null) {
                    this.aZu.i(bitmapA);
                }
            }
        }
        return bitmapA;
    }

    void a(a aVar) {
        boolean z = this.aZc.baO;
        x xVar = aVar.aZd;
        if (this.aZl == null) {
            this.aZl = aVar;
            if (z) {
                List<a> list = this.aZx;
                if (list == null || list.isEmpty()) {
                    ah.f("Hunter", "joined", xVar.BE(), "to empty hunter");
                    return;
                } else {
                    ah.f("Hunter", "joined", xVar.BE(), ah.a(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.aZx == null) {
            this.aZx = new ArrayList(3);
        }
        this.aZx.add(aVar);
        if (z) {
            ah.f("Hunter", "joined", xVar.BE(), ah.a(this, "to "));
        }
        u.e eVarBq = aVar.Bq();
        if (eVarBq.ordinal() > this.aZE.ordinal()) {
            this.aZE = eVarBq;
        }
    }

    void b(a aVar) {
        boolean zRemove;
        if (this.aZl == aVar) {
            this.aZl = null;
            zRemove = true;
        } else {
            List<a> list = this.aZx;
            zRemove = list != null ? list.remove(aVar) : false;
        }
        if (zRemove && aVar.Bq() == this.aZE) {
            this.aZE = Bs();
        }
        if (this.aZc.baO) {
            ah.f("Hunter", "removed", aVar.aZd.BE(), ah.a(this, "from "));
        }
    }

    private u.e Bs() {
        u.e eVarBq = u.e.LOW;
        List<a> list = this.aZx;
        boolean z = true;
        boolean z2 = (list == null || list.isEmpty()) ? false : true;
        if (this.aZl == null && !z2) {
            z = false;
        }
        if (!z) {
            return eVarBq;
        }
        a aVar = this.aZl;
        if (aVar != null) {
            eVarBq = aVar.Bq();
        }
        if (z2) {
            int size = this.aZx.size();
            for (int i = 0; i < size; i++) {
                u.e eVarBq2 = this.aZx.get(i).Bq();
                if (eVarBq2.ordinal() > eVarBq.ordinal()) {
                    eVarBq = eVarBq2;
                }
            }
        }
        return eVarBq;
    }

    boolean cancel() {
        Future<?> future;
        if (this.aZl != null) {
            return false;
        }
        List<a> list = this.aZx;
        return (list == null || list.isEmpty()) && (future = this.aZz) != null && future.cancel(false);
    }

    boolean isCancelled() {
        Future<?> future = this.aZz;
        return future != null && future.isCancelled();
    }

    boolean a(boolean z, NetworkInfo networkInfo) {
        if (!(this.aZD > 0)) {
            return false;
        }
        this.aZD--;
        return this.aZw.a(z, networkInfo);
    }

    boolean Bt() {
        return this.aZw.Bt();
    }

    Bitmap Bu() {
        return this.aZy;
    }

    String getKey() {
        return this.key;
    }

    int Bn() {
        return this.aZg;
    }

    x Bv() {
        return this.aZv;
    }

    a Bw() {
        return this.aZl;
    }

    u Bp() {
        return this.aZc;
    }

    List<a> getActions() {
        return this.aZx;
    }

    Exception getException() {
        return this.aZB;
    }

    u.d Bx() {
        return this.aZA;
    }

    u.e Bq() {
        return this.aZE;
    }

    static void c(x xVar) {
        String name = xVar.getName();
        StringBuilder sb = aZo.get();
        sb.ensureCapacity(name.length() + 8);
        sb.replace(8, sb.length(), name);
        Thread.currentThread().setName(sb.toString());
    }

    static c a(u uVar, i iVar, d dVar, ab abVar, a aVar) {
        x xVarBl = aVar.Bl();
        List<z> listBC = uVar.BC();
        int size = listBC.size();
        for (int i = 0; i < size; i++) {
            z zVar = listBC.get(i);
            if (zVar.a(xVarBl)) {
                return new c(uVar, iVar, dVar, abVar, aVar, zVar);
            }
        }
        return new c(uVar, iVar, dVar, abVar, aVar, aZq);
    }

    static Bitmap a(List<af> list, Bitmap bitmap) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            final af afVar = list.get(i);
            try {
                Bitmap bitmapJ = afVar.j(bitmap);
                if (bitmapJ == null) {
                    final StringBuilder sb = new StringBuilder();
                    sb.append("Transformation ");
                    sb.append(afVar.Cb());
                    sb.append(" returned null after ");
                    sb.append(i);
                    sb.append(" previous transformation(s).\n\nTransformation list:\n");
                    Iterator<af> it = list.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next().Cb());
                        sb.append('\n');
                    }
                    u.baD.post(new Runnable() { // from class: com.d.a.c.4
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new NullPointerException(sb.toString());
                        }
                    });
                    return null;
                }
                if (bitmapJ == bitmap && bitmap.isRecycled()) {
                    u.baD.post(new Runnable() { // from class: com.d.a.c.5
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + afVar.Cb() + " returned input Bitmap but recycled it.");
                        }
                    });
                    return null;
                }
                if (bitmapJ != bitmap && !bitmap.isRecycled()) {
                    u.baD.post(new Runnable() { // from class: com.d.a.c.6
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + afVar.Cb() + " mutated input Bitmap but failed to recycle the original.");
                        }
                    });
                    return null;
                }
                i++;
                bitmap = bitmapJ;
            } catch (RuntimeException e) {
                u.baD.post(new Runnable() { // from class: com.d.a.c.3
                    @Override // java.lang.Runnable
                    public void run() {
                        throw new RuntimeException("Transformation " + afVar.Cb() + " crashed with exception.", e);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c8  */
    static Bitmap a(x xVar, Bitmap bitmap, int i) {
        Matrix matrix;
        Matrix matrix2;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i4;
        int i5;
        float f9;
        float f10;
        float f11;
        int i6;
        int i7;
        float f12;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Bitmap bitmapCreateBitmap;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean z = xVar.bbs;
        Matrix matrix3 = new Matrix();
        if (xVar.BI() || i != 0) {
            int iFloor = xVar.bbn;
            int iFloor2 = xVar.bbo;
            float f13 = xVar.bbt;
            if (f13 != 0.0f) {
                double d = f13;
                double dCos = Math.cos(Math.toRadians(d));
                double dSin = Math.sin(Math.toRadians(d));
                if (xVar.bbw) {
                    matrix3.setRotate(f13, xVar.bbu, xVar.bbv);
                    double d2 = xVar.bbu;
                    double d3 = 1.0d - dCos;
                    Double.isNaN(d2);
                    double d4 = xVar.bbv;
                    Double.isNaN(d4);
                    double d5 = (d2 * d3) + (d4 * dSin);
                    double d6 = xVar.bbv;
                    Double.isNaN(d6);
                    double d7 = d6 * d3;
                    double d8 = xVar.bbu;
                    Double.isNaN(d8);
                    double d9 = d7 - (d8 * dSin);
                    double d10 = xVar.bbn;
                    Double.isNaN(d10);
                    double d11 = (d10 * dCos) + d5;
                    double d12 = xVar.bbn;
                    Double.isNaN(d12);
                    double d13 = (d12 * dSin) + d9;
                    matrix = matrix3;
                    double d14 = xVar.bbn;
                    Double.isNaN(d14);
                    double d15 = xVar.bbo;
                    Double.isNaN(d15);
                    double d16 = ((d14 * dCos) + d5) - (d15 * dSin);
                    double d17 = xVar.bbn;
                    Double.isNaN(d17);
                    double d18 = xVar.bbo;
                    Double.isNaN(d18);
                    double d19 = (d17 * dSin) + d9 + (d18 * dCos);
                    double d20 = xVar.bbo;
                    Double.isNaN(d20);
                    double d21 = d5 - (d20 * dSin);
                    double d22 = xVar.bbo;
                    Double.isNaN(d22);
                    double d23 = (d22 * dCos) + d9;
                    double dMax = Math.max(d21, Math.max(d16, Math.max(d5, d11)));
                    double dMin = Math.min(d21, Math.min(d16, Math.min(d5, d11)));
                    double dMax2 = Math.max(d23, Math.max(d19, Math.max(d9, d13)));
                    double dMin2 = Math.min(d23, Math.min(d19, Math.min(d9, d13)));
                    iFloor = (int) Math.floor(dMax - dMin);
                    iFloor2 = (int) Math.floor(dMax2 - dMin2);
                } else {
                    matrix3.setRotate(f13);
                    double d24 = xVar.bbn;
                    Double.isNaN(d24);
                    double d25 = d24 * dCos;
                    double d26 = xVar.bbn;
                    Double.isNaN(d26);
                    double d27 = d26 * dSin;
                    double d28 = xVar.bbn;
                    Double.isNaN(d28);
                    double d29 = xVar.bbo;
                    Double.isNaN(d29);
                    double d30 = (d28 * dCos) - (d29 * dSin);
                    double d31 = xVar.bbn;
                    Double.isNaN(d31);
                    double d32 = xVar.bbo;
                    Double.isNaN(d32);
                    double d33 = (d31 * dSin) + (d32 * dCos);
                    double d34 = xVar.bbo;
                    Double.isNaN(d34);
                    double d35 = -(d34 * dSin);
                    double d36 = xVar.bbo;
                    Double.isNaN(d36);
                    double d37 = d36 * dCos;
                    matrix = matrix3;
                    double dMax3 = Math.max(d35, Math.max(d30, Math.max(0.0d, d25)));
                    double dMin3 = Math.min(d35, Math.min(d30, Math.min(0.0d, d25)));
                    double dMax4 = Math.max(d37, Math.max(d33, Math.max(0.0d, d27)));
                    double dMin4 = Math.min(d37, Math.min(d33, Math.min(0.0d, d27)));
                    int iFloor3 = (int) Math.floor(dMax3 - dMin3);
                    iFloor2 = (int) Math.floor(dMax4 - dMin4);
                    iFloor = iFloor3;
                }
            } else {
                matrix = matrix3;
            }
            if (i != 0) {
                int iGg = gg(i);
                int iGh = gh(i);
                if (iGg != 0) {
                    matrix2 = matrix;
                    matrix2.preRotate(iGg);
                    if (iGg == 90 || iGg == 270) {
                        int i15 = iFloor2;
                        iFloor2 = iFloor;
                        iFloor = i15;
                    }
                } else {
                    matrix2 = matrix;
                }
                if (iGh != 1) {
                    matrix2.postScale(iGh, 1.0f);
                }
            } else {
                matrix2 = matrix;
            }
            if (xVar.bbp) {
                if (iFloor != 0) {
                    i4 = width;
                    f9 = iFloor / i4;
                    i5 = height;
                } else {
                    i4 = width;
                    i5 = height;
                    f9 = iFloor2 / i5;
                }
                if (iFloor2 != 0) {
                    f10 = iFloor2;
                    f11 = i5;
                } else {
                    f10 = iFloor;
                    f11 = i4;
                }
                float f14 = f10 / f11;
                if (f9 > f14) {
                    int iCeil = (int) Math.ceil(i5 * (f14 / f9));
                    if ((xVar.bbq & 48) == 48) {
                        i8 = 0;
                    } else {
                        i8 = (xVar.bbq & 80) == 80 ? i5 - iCeil : (i5 - iCeil) / 2;
                    }
                    f12 = iFloor2 / iCeil;
                    i6 = i4;
                    i7 = iCeil;
                    i9 = 0;
                    f14 = f9;
                } else if (f9 < f14) {
                    int iCeil2 = (int) Math.ceil(i4 * (f9 / f14));
                    if ((xVar.bbq & 3) == 3) {
                        i10 = 0;
                    } else {
                        i10 = (xVar.bbq & 5) == 5 ? i4 - iCeil2 : (i4 - iCeil2) / 2;
                    }
                    i9 = i10;
                    i6 = iCeil2;
                    i7 = i5;
                    i8 = 0;
                    f12 = f14;
                    f14 = iFloor / iCeil2;
                } else {
                    i6 = i4;
                    i7 = i5;
                    f12 = f14;
                    i8 = 0;
                    i9 = 0;
                }
                if (b(z, i4, i5, iFloor, iFloor2)) {
                    matrix2.preScale(f14, f12);
                }
                i11 = i8;
                i12 = i6;
                i13 = i7;
                i14 = i9;
            } else {
                i2 = height;
                i3 = width;
                if (xVar.bbr) {
                    if (iFloor != 0) {
                        f5 = iFloor;
                        f6 = i3;
                    } else {
                        f5 = iFloor2;
                        f6 = i2;
                    }
                    float f15 = f5 / f6;
                    if (iFloor2 != 0) {
                        f7 = iFloor2;
                        f8 = i2;
                    } else {
                        f7 = iFloor;
                        f8 = i3;
                    }
                    float f16 = f7 / f8;
                    if (f15 >= f16) {
                        f15 = f16;
                    }
                    if (b(z, i3, i2, iFloor, iFloor2)) {
                        matrix2.preScale(f15, f15);
                    }
                } else if ((iFloor != 0 || iFloor2 != 0) && (iFloor != i3 || iFloor2 != i2)) {
                    if (iFloor != 0) {
                        f = iFloor;
                        f2 = i3;
                    } else {
                        f = iFloor2;
                        f2 = i2;
                    }
                    float f17 = f / f2;
                    if (iFloor2 != 0) {
                        f3 = iFloor2;
                        f4 = i2;
                    } else {
                        f3 = iFloor;
                        f4 = i3;
                    }
                    float f18 = f3 / f4;
                    if (b(z, i3, i2, iFloor, iFloor2)) {
                        matrix2.preScale(f17, f18);
                    }
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i14, i11, i12, i13, matrix2, true);
            if (bitmapCreateBitmap != bitmap) {
                return bitmap;
            }
            bitmap.recycle();
            return bitmapCreateBitmap;
        }
        i2 = height;
        matrix2 = matrix3;
        i3 = width;
        i12 = i3;
        i13 = i2;
        i14 = 0;
        i11 = 0;
        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, i14, i11, i12, i13, matrix2, true);
        if (bitmapCreateBitmap != bitmap) {
            return bitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
