package a.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public class e extends d {
    public static final boolean d(int[] iArr, int i) {
        a.b.b.c.i(iArr, "receiver$0");
        return a.e(iArr, i) >= 0;
    }

    public static final int e(int[] iArr, int i) {
        a.b.b.c.i(iArr, "receiver$0");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }
}
