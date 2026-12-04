package android.support.v7.d;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.util.Log;
import android.util.SparseBooleanArray;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    static final InterfaceC0032b Ym = new InterfaceC0032b() { // from class: android.support.v7.d.b.1
        @Override // android.support.v7.d.b.InterfaceC0032b
        public boolean c(int i, float[] fArr) {
            return (b(fArr) || a(fArr) || c(fArr)) ? false : true;
        }

        private boolean a(float[] fArr) {
            return fArr[2] <= 0.05f;
        }

        private boolean b(float[] fArr) {
            return fArr[2] >= 0.95f;
        }

        private boolean c(float[] fArr) {
            return fArr[0] >= 10.0f && fArr[0] <= 37.0f && fArr[1] <= 0.82f;
        }
    };
    private final List<d> Yh;
    private final List<android.support.v7.d.c> Yi;
    private final SparseBooleanArray Yk = new SparseBooleanArray();
    private final Map<android.support.v7.d.c, d> Yj = new android.support.v4.f.a();
    private final d Yl = kh();

    /* JADX INFO: renamed from: android.support.v7.d.b$b, reason: collision with other inner class name */
    public interface InterfaceC0032b {
        boolean c(int i, float[] fArr);
    }

    public interface c {
        void b(b bVar);
    }

    b(List<d> list, List<android.support.v7.d.c> list2) {
        this.Yh = list;
        this.Yi = list2;
    }

    public d kf() {
        return a(android.support.v7.d.c.YH);
    }

    public d a(android.support.v7.d.c cVar) {
        return this.Yj.get(cVar);
    }

    void kg() {
        int size = this.Yi.size();
        for (int i = 0; i < size; i++) {
            android.support.v7.d.c cVar = this.Yi.get(i);
            cVar.kz();
            this.Yj.put(cVar, b(cVar));
        }
        this.Yk.clear();
    }

    private d b(android.support.v7.d.c cVar) {
        d dVarC = c(cVar);
        if (dVarC != null && cVar.isExclusive()) {
            this.Yk.append(dVarC.kj(), true);
        }
        return dVarC;
    }

    private d c(android.support.v7.d.c cVar) {
        int size = this.Yh.size();
        float f = 0.0f;
        d dVar = null;
        for (int i = 0; i < size; i++) {
            d dVar2 = this.Yh.get(i);
            if (a(dVar2, cVar)) {
                float fB = b(dVar2, cVar);
                if (dVar == null || fB > f) {
                    dVar = dVar2;
                    f = fB;
                }
            }
        }
        return dVar;
    }

    private boolean a(d dVar, android.support.v7.d.c cVar) {
        float[] fArrKk = dVar.kk();
        return fArrKk[1] >= cVar.kp() && fArrKk[1] <= cVar.kr() && fArrKk[2] >= cVar.ks() && fArrKk[2] <= cVar.ku() && !this.Yk.get(dVar.kj());
    }

    private float b(d dVar, android.support.v7.d.c cVar) {
        float fAbs;
        float[] fArrKk = dVar.kk();
        d dVar2 = this.Yl;
        int iKl = dVar2 != null ? dVar2.kl() : 1;
        if (cVar.kv() > 0.0f) {
            fAbs = (1.0f - Math.abs(fArrKk[1] - cVar.kq())) * cVar.kv();
        } else {
            fAbs = 0.0f;
        }
        return fAbs + (cVar.kw() > 0.0f ? cVar.kw() * (1.0f - Math.abs(fArrKk[2] - cVar.kt())) : 0.0f) + (cVar.kx() > 0.0f ? cVar.kx() * (dVar.kl() / iKl) : 0.0f);
    }

    private d kh() {
        int size = this.Yh.size();
        int iKl = Integer.MIN_VALUE;
        d dVar = null;
        for (int i = 0; i < size; i++) {
            d dVar2 = this.Yh.get(i);
            if (dVar2.kl() > iKl) {
                iKl = dVar2.kl();
                dVar = dVar2;
            }
        }
        return dVar;
    }

    public static final class d {
        private final int XZ;
        private int YA;
        private float[] YB;
        private final int Yu;
        private final int Yv;
        private final int Yw;
        private final int Yx;
        private boolean Yy;
        private int Yz;

        public d(int i, int i2) {
            this.Yu = Color.red(i);
            this.Yv = Color.green(i);
            this.Yw = Color.blue(i);
            this.Yx = i;
            this.XZ = i2;
        }

        public int kj() {
            return this.Yx;
        }

        public float[] kk() {
            if (this.YB == null) {
                this.YB = new float[3];
            }
            android.support.v4.a.a.a(this.Yu, this.Yv, this.Yw, this.YB);
            return this.YB;
        }

        public int kl() {
            return this.XZ;
        }

        public int km() {
            ko();
            return this.Yz;
        }

        public int kn() {
            ko();
            return this.YA;
        }

        private void ko() {
            int iC;
            int iC2;
            if (this.Yy) {
                return;
            }
            int iC3 = android.support.v4.a.a.c(-1, this.Yx, 4.5f);
            int iC4 = android.support.v4.a.a.c(-1, this.Yx, 3.0f);
            if (iC3 != -1 && iC4 != -1) {
                this.YA = android.support.v4.a.a.C(-1, iC3);
                this.Yz = android.support.v4.a.a.C(-1, iC4);
                this.Yy = true;
                return;
            }
            int iC5 = android.support.v4.a.a.c(WebView.NIGHT_MODE_COLOR, this.Yx, 4.5f);
            int iC6 = android.support.v4.a.a.c(WebView.NIGHT_MODE_COLOR, this.Yx, 3.0f);
            if (iC5 != -1 && iC6 != -1) {
                this.YA = android.support.v4.a.a.C(WebView.NIGHT_MODE_COLOR, iC5);
                this.Yz = android.support.v4.a.a.C(WebView.NIGHT_MODE_COLOR, iC6);
                this.Yy = true;
                return;
            }
            if (iC3 != -1) {
                iC = android.support.v4.a.a.C(-1, iC3);
            } else {
                iC = android.support.v4.a.a.C(WebView.NIGHT_MODE_COLOR, iC5);
            }
            this.YA = iC;
            if (iC4 != -1) {
                iC2 = android.support.v4.a.a.C(-1, iC4);
            } else {
                iC2 = android.support.v4.a.a.C(WebView.NIGHT_MODE_COLOR, iC6);
            }
            this.Yz = iC2;
            this.Yy = true;
        }

        public String toString() {
            return getClass().getSimpleName() + " [RGB: #" + Integer.toHexString(kj()) + "] [HSL: " + Arrays.toString(kk()) + "] [Population: " + this.XZ + "] [Title Text: #" + Integer.toHexString(km()) + "] [Body Text: #" + Integer.toHexString(kn()) + ']';
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.XZ == dVar.XZ && this.Yx == dVar.Yx;
        }

        public int hashCode() {
            return (this.Yx * 31) + this.XZ;
        }
    }

    public static final class a {
        private final Bitmap HC;
        private final List<d> Yh;
        private final List<android.support.v7.d.c> Yi = new ArrayList();
        private int Yn = 16;
        private int Yo = 12544;
        private int Yp = -1;
        private final List<InterfaceC0032b> Yq = new ArrayList();
        private Rect Yr;

        public a(Bitmap bitmap) {
            if (bitmap == null || bitmap.isRecycled()) {
                throw new IllegalArgumentException("Bitmap is not valid");
            }
            this.Yq.add(b.Ym);
            this.HC = bitmap;
            this.Yh = null;
            this.Yi.add(android.support.v7.d.c.YC);
            this.Yi.add(android.support.v7.d.c.YD);
            this.Yi.add(android.support.v7.d.c.YE);
            this.Yi.add(android.support.v7.d.c.YF);
            this.Yi.add(android.support.v7.d.c.YG);
            this.Yi.add(android.support.v7.d.c.YH);
        }

        public a da(int i) {
            this.Yn = i;
            return this;
        }

        public b ki() {
            List<d> listJX;
            InterfaceC0032b[] interfaceC0032bArr;
            Bitmap bitmap = this.HC;
            if (bitmap != null) {
                Bitmap bitmapG = g(bitmap);
                Rect rect = this.Yr;
                if (bitmapG != this.HC && rect != null) {
                    double width = bitmapG.getWidth();
                    double width2 = this.HC.getWidth();
                    Double.isNaN(width);
                    Double.isNaN(width2);
                    double d = width / width2;
                    double d2 = rect.left;
                    Double.isNaN(d2);
                    rect.left = (int) Math.floor(d2 * d);
                    double d3 = rect.top;
                    Double.isNaN(d3);
                    rect.top = (int) Math.floor(d3 * d);
                    double d4 = rect.right;
                    Double.isNaN(d4);
                    rect.right = Math.min((int) Math.ceil(d4 * d), bitmapG.getWidth());
                    double d5 = rect.bottom;
                    Double.isNaN(d5);
                    rect.bottom = Math.min((int) Math.ceil(d5 * d), bitmapG.getHeight());
                }
                int[] iArrF = f(bitmapG);
                int i = this.Yn;
                if (this.Yq.isEmpty()) {
                    interfaceC0032bArr = null;
                } else {
                    List<InterfaceC0032b> list = this.Yq;
                    interfaceC0032bArr = (InterfaceC0032b[]) list.toArray(new InterfaceC0032b[list.size()]);
                }
                android.support.v7.d.a aVar = new android.support.v7.d.a(iArrF, i, interfaceC0032bArr);
                if (bitmapG != this.HC) {
                    bitmapG.recycle();
                }
                listJX = aVar.jX();
            } else {
                listJX = this.Yh;
            }
            b bVar = new b(listJX, this.Yi);
            bVar.kg();
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.support.v7.d.b$a$1] */
        public AsyncTask<Bitmap, Void, b> a(final c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("listener can not be null");
            }
            return new AsyncTask<Bitmap, Void, b>() { // from class: android.support.v7.d.b.a.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public b doInBackground(Bitmap... bitmapArr) {
                    try {
                        return a.this.ki();
                    } catch (Exception e) {
                        Log.e("Palette", "Exception thrown during async generate", e);
                        return null;
                    }
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onPostExecute(b bVar) {
                    cVar.b(bVar);
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, this.HC);
        }

        private int[] f(Bitmap bitmap) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            Rect rect = this.Yr;
            if (rect == null) {
                return iArr;
            }
            int iWidth = rect.width();
            int iHeight = this.Yr.height();
            int[] iArr2 = new int[iWidth * iHeight];
            for (int i = 0; i < iHeight; i++) {
                System.arraycopy(iArr, ((this.Yr.top + i) * width) + this.Yr.left, iArr2, i * iWidth, iWidth);
            }
            return iArr2;
        }

        private Bitmap g(Bitmap bitmap) {
            int iMax;
            int i;
            double dSqrt = -1.0d;
            if (this.Yo > 0) {
                int width = bitmap.getWidth() * bitmap.getHeight();
                int i2 = this.Yo;
                if (width > i2) {
                    double d = i2;
                    double d2 = width;
                    Double.isNaN(d);
                    Double.isNaN(d2);
                    dSqrt = Math.sqrt(d / d2);
                }
            } else if (this.Yp > 0 && (iMax = Math.max(bitmap.getWidth(), bitmap.getHeight())) > (i = this.Yp)) {
                double d3 = i;
                double d4 = iMax;
                Double.isNaN(d3);
                Double.isNaN(d4);
                dSqrt = d3 / d4;
            }
            if (dSqrt <= 0.0d) {
                return bitmap;
            }
            double width2 = bitmap.getWidth();
            Double.isNaN(width2);
            int iCeil = (int) Math.ceil(width2 * dSqrt);
            double height = bitmap.getHeight();
            Double.isNaN(height);
            return Bitmap.createScaledBitmap(bitmap, iCeil, (int) Math.ceil(height * dSqrt), false);
        }
    }
}
