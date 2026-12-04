package android.support.v7.c.a;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
final class c {
    static final /* synthetic */ boolean XH = !c.class.desiredAssertionStatus();

    public static int cS(int i) {
        if (i <= 4) {
            return 8;
        }
        return i * 2;
    }

    public static <T> T[] a(T[] tArr, int i, T t) {
        if (!XH && i > tArr.length) {
            throw new AssertionError();
        }
        if (i + 1 > tArr.length) {
            Object[] objArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), cS(i));
            System.arraycopy(tArr, 0, objArr, 0, i);
            tArr = (T[]) objArr;
        }
        tArr[i] = t;
        return tArr;
    }

    public static int[] c(int[] iArr, int i, int i2) {
        if (!XH && i > iArr.length) {
            throw new AssertionError();
        }
        if (i + 1 > iArr.length) {
            int[] iArr2 = new int[cS(i)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr = iArr2;
        }
        iArr[i] = i2;
        return iArr;
    }

    private c() {
    }
}
