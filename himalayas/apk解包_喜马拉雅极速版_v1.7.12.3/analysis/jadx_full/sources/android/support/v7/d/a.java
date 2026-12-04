package android.support.v7.d;

import android.graphics.Color;
import android.util.TimingLogger;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes.dex */
final class a {
    private static final Comparator<C0031a> XW = new Comparator<C0031a>() { // from class: android.support.v7.d.a.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C0031a c0031a, C0031a c0031a2) {
            return c0031a2.getVolume() - c0031a.getVolume();
        }
    };
    final int[] PP;
    final int[] XR;
    final List<b.d> XS;
    final b.InterfaceC0032b[] XU;
    private final float[] XV = new float[3];
    final TimingLogger XT = null;

    static int cX(int i) {
        return (i >> 10) & 31;
    }

    static int cY(int i) {
        return (i >> 5) & 31;
    }

    static int cZ(int i) {
        return i & 31;
    }

    private static int l(int i, int i2, int i3) {
        return (i3 > i2 ? i << (i3 - i2) : i >> (i2 - i3)) & ((1 << i3) - 1);
    }

    a(int[] iArr, int i, b.InterfaceC0032b[] interfaceC0032bArr) {
        this.XU = interfaceC0032bArr;
        int[] iArr2 = new int[WXMediaMessage.THUMB_LENGTH_LIMIT];
        this.XR = iArr2;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            int iCV = cV(iArr[i2]);
            iArr[i2] = iCV;
            iArr2[iCV] = iArr2[iCV] + 1;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < iArr2.length; i4++) {
            if (iArr2[i4] > 0 && cU(i4)) {
                iArr2[i4] = 0;
            }
            if (iArr2[i4] > 0) {
                i3++;
            }
        }
        int[] iArr3 = new int[i3];
        this.PP = iArr3;
        int i5 = 0;
        for (int i6 = 0; i6 < iArr2.length; i6++) {
            if (iArr2[i6] > 0) {
                iArr3[i5] = i6;
                i5++;
            }
        }
        if (i3 <= i) {
            this.XS = new ArrayList();
            for (int i7 : iArr3) {
                this.XS.add(new b.d(cW(i7), iArr2[i7]));
            }
            return;
        }
        this.XS = cT(i);
    }

    List<b.d> jX() {
        return this.XS;
    }

    private List<b.d> cT(int i) {
        PriorityQueue<C0031a> priorityQueue = new PriorityQueue<>(i, XW);
        priorityQueue.offer(new C0031a(0, this.PP.length - 1));
        a(priorityQueue, i);
        return b(priorityQueue);
    }

    private void a(PriorityQueue<C0031a> priorityQueue, int i) {
        C0031a c0031aPoll;
        while (priorityQueue.size() < i && (c0031aPoll = priorityQueue.poll()) != null && c0031aPoll.jY()) {
            priorityQueue.offer(c0031aPoll.kb());
            priorityQueue.offer(c0031aPoll);
        }
    }

    private List<b.d> b(Collection<C0031a> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<C0031a> it = collection.iterator();
        while (it.hasNext()) {
            b.d dVarKe = it.next().ke();
            if (!a(dVarKe)) {
                arrayList.add(dVarKe);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: android.support.v7.d.a$a, reason: collision with other inner class name */
    private class C0031a {
        private int XX;
        private int XY;
        private int XZ;
        private int Ya;
        private int Yb;
        private int Yc;
        private int Yd;
        private int Ye;
        private int Yf;

        C0031a(int i, int i2) {
            this.XX = i;
            this.XY = i2;
            ka();
        }

        final int getVolume() {
            return ((this.Yb - this.Ya) + 1) * ((this.Yd - this.Yc) + 1) * ((this.Yf - this.Ye) + 1);
        }

        final boolean jY() {
            return jZ() > 1;
        }

        final int jZ() {
            return (this.XY + 1) - this.XX;
        }

        final void ka() {
            int[] iArr = a.this.PP;
            int[] iArr2 = a.this.XR;
            int i = Integer.MAX_VALUE;
            int i2 = Integer.MIN_VALUE;
            int i3 = Integer.MAX_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MIN_VALUE;
            int i7 = 0;
            for (int i8 = this.XX; i8 <= this.XY; i8++) {
                int i9 = iArr[i8];
                i7 += iArr2[i9];
                int iCX = a.cX(i9);
                int iCY = a.cY(i9);
                int iCZ = a.cZ(i9);
                if (iCX > i2) {
                    i2 = iCX;
                }
                if (iCX < i) {
                    i = iCX;
                }
                if (iCY > i4) {
                    i4 = iCY;
                }
                if (iCY < i3) {
                    i3 = iCY;
                }
                if (iCZ > i6) {
                    i6 = iCZ;
                }
                if (iCZ < i5) {
                    i5 = iCZ;
                }
            }
            this.Ya = i;
            this.Yb = i2;
            this.Yc = i3;
            this.Yd = i4;
            this.Ye = i5;
            this.Yf = i6;
            this.XZ = i7;
        }

        final C0031a kb() {
            if (!jY()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int iKd = kd();
            C0031a c0031a = a.this.new C0031a(iKd + 1, this.XY);
            this.XY = iKd;
            ka();
            return c0031a;
        }

        final int kc() {
            int i = this.Yb - this.Ya;
            int i2 = this.Yd - this.Yc;
            int i3 = this.Yf - this.Ye;
            if (i < i2 || i < i3) {
                return (i2 < i || i2 < i3) ? -1 : -2;
            }
            return -3;
        }

        final int kd() {
            int iKc = kc();
            int[] iArr = a.this.PP;
            int[] iArr2 = a.this.XR;
            a.a(iArr, iKc, this.XX, this.XY);
            Arrays.sort(iArr, this.XX, this.XY + 1);
            a.a(iArr, iKc, this.XX, this.XY);
            int i = this.XZ / 2;
            int i2 = this.XX;
            int i3 = 0;
            while (true) {
                int i4 = this.XY;
                if (i2 <= i4) {
                    i3 += iArr2[iArr[i2]];
                    if (i3 >= i) {
                        return Math.min(i4 - 1, i2);
                    }
                    i2++;
                } else {
                    return this.XX;
                }
            }
        }

        final b.d ke() {
            int[] iArr = a.this.PP;
            int[] iArr2 = a.this.XR;
            int iCX = 0;
            int i = 0;
            int iCY = 0;
            int iCZ = 0;
            for (int i2 = this.XX; i2 <= this.XY; i2++) {
                int i3 = iArr[i2];
                int i4 = iArr2[i3];
                i += i4;
                iCX += a.cX(i3) * i4;
                iCY += a.cY(i3) * i4;
                iCZ += i4 * a.cZ(i3);
            }
            float f = i;
            return new b.d(a.k(Math.round(iCX / f), Math.round(iCY / f), Math.round(iCZ / f)), i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static void a(int[] iArr, int i, int i2, int i3) {
        switch (i) {
            case -2:
                while (i2 <= i3) {
                    int i4 = iArr[i2];
                    iArr[i2] = cZ(i4) | (cY(i4) << 10) | (cX(i4) << 5);
                    i2++;
                }
                break;
            case -1:
                while (i2 <= i3) {
                    int i5 = iArr[i2];
                    iArr[i2] = cX(i5) | (cZ(i5) << 10) | (cY(i5) << 5);
                    i2++;
                }
                break;
        }
    }

    private boolean cU(int i) {
        int iCW = cW(i);
        android.support.v4.a.a.a(iCW, this.XV);
        return b(iCW, this.XV);
    }

    private boolean a(b.d dVar) {
        return b(dVar.kj(), dVar.kk());
    }

    private boolean b(int i, float[] fArr) {
        b.InterfaceC0032b[] interfaceC0032bArr = this.XU;
        if (interfaceC0032bArr != null && interfaceC0032bArr.length > 0) {
            int length = interfaceC0032bArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (!this.XU[i2].c(i, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int cV(int i) {
        return l(Color.blue(i), 8, 5) | (l(Color.red(i), 8, 5) << 10) | (l(Color.green(i), 8, 5) << 5);
    }

    static int k(int i, int i2, int i3) {
        return Color.rgb(l(i, 5, 8), l(i2, 5, 8), l(i3, 5, 8));
    }

    private static int cW(int i) {
        return k(cX(i), cY(i), cZ(i));
    }
}
