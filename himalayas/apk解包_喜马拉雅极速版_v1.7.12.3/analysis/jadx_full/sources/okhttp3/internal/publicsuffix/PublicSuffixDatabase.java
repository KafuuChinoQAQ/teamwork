package okhttp3.internal.publicsuffix;

import b.l;
import b.n;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.internal.e;
import okhttp3.internal.h.f;

/* JADX INFO: loaded from: classes2.dex */
public final class PublicSuffixDatabase {
    private static final byte[] dRO = {42};
    private static final String[] dRP = new String[0];
    private static final String[] dRQ = {"*"};
    private static final PublicSuffixDatabase dRR = new PublicSuffixDatabase();
    private final AtomicBoolean dRS = new AtomicBoolean(false);
    private final CountDownLatch dRT = new CountDownLatch(1);
    private byte[] dRU;
    private byte[] dRV;

    public static PublicSuffixDatabase aFA() {
        return dRR;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String oX(String str) {
        int length;
        if (str == null) {
            throw new NullPointerException("domain == null");
        }
        String[] strArrSplit = IDN.toUnicode(str).split("\\.");
        String[] strArrQ = q(strArrSplit);
        if (strArrSplit.length == strArrQ.length && strArrQ[0].charAt(0) != '!') {
            return null;
        }
        if (strArrQ[0].charAt(0) == '!') {
            length = strArrSplit.length - strArrQ.length;
        } else {
            length = strArrSplit.length - (strArrQ.length + 1);
        }
        StringBuilder sb = new StringBuilder();
        String[] strArrSplit2 = str.split("\\.");
        while (length < strArrSplit2.length) {
            sb.append(strArrSplit2[length]);
            sb.append('.');
            length++;
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private String[] q(String[] strArr) {
        String strA;
        String strA2;
        String strA3;
        String[] strArrSplit;
        String[] strArrSplit2;
        int i = 0;
        if (!this.dRS.get() && this.dRS.compareAndSet(false, true)) {
            aFB();
        } else {
            try {
                this.dRT.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        synchronized (this) {
            if (this.dRU == null) {
                throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        byte[][] bArr = new byte[strArr.length][];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            bArr[i2] = strArr[i2].getBytes(e.UTF_8);
        }
        int i3 = 0;
        while (true) {
            if (i3 >= bArr.length) {
                strA = null;
                break;
            }
            strA = a(this.dRU, bArr, i3);
            if (strA != null) {
                break;
            }
            i3++;
        }
        if (bArr.length <= 1) {
            strA2 = null;
            break;
        }
        byte[][] bArr2 = (byte[][]) bArr.clone();
        int i4 = 0;
        while (true) {
            if (i4 >= bArr2.length - 1) {
                strA2 = null;
                break;
            }
            bArr2[i4] = dRO;
            strA2 = a(this.dRU, bArr2, i4);
            if (strA2 != null) {
                break;
            }
            i4++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        while (true) {
            if (i >= bArr.length - 1) {
                strA3 = null;
                break;
            }
            strA3 = a(this.dRV, bArr, i);
            if (strA3 != null) {
                break;
            }
            i++;
        }
        if (strA3 != null) {
            return ("!" + strA3).split("\\.");
        }
        if (strA == null && strA2 == null) {
            return dRQ;
        }
        if (strA != null) {
            strArrSplit = strA.split("\\.");
        } else {
            strArrSplit = dRP;
        }
        if (strA2 != null) {
            strArrSplit2 = strA2.split("\\.");
        } else {
            strArrSplit2 = dRP;
        }
        return strArrSplit.length > strArrSplit2.length ? strArrSplit : strArrSplit2;
    }

    private static String a(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        int i3;
        int i4;
        int length = bArr.length;
        int i5 = 0;
        while (i5 < length) {
            int i6 = (i5 + length) / 2;
            while (i6 > -1 && bArr[i6] != 10) {
                i6--;
            }
            int i7 = i6 + 1;
            int i8 = 1;
            while (true) {
                i2 = i7 + i8;
                if (bArr[i2] == 10) {
                    break;
                }
                i8++;
            }
            int i9 = i2 - i7;
            int i10 = i;
            boolean z = false;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (z) {
                    z = false;
                    i3 = 46;
                } else {
                    i3 = bArr2[i10][i11] & 255;
                }
                i4 = i3 - (bArr[i7 + i12] & 255);
                if (i4 == 0) {
                    i12++;
                    i11++;
                    if (i12 == i9) {
                        break;
                    }
                    if (bArr2[i10].length == i11) {
                        if (i10 == bArr2.length - 1) {
                            break;
                        }
                        i10++;
                        z = true;
                        i11 = -1;
                    }
                } else {
                    break;
                }
            }
            if (i4 < 0) {
                length = i7 - 1;
            } else if (i4 > 0) {
                i5 = i2 + 1;
            } else {
                int i13 = i9 - i12;
                int length2 = bArr2[i10].length - i11;
                while (true) {
                    i10++;
                    if (i10 >= bArr2.length) {
                        break;
                    }
                    length2 += bArr2[i10].length;
                }
                if (length2 < i13) {
                    length = i7 - 1;
                } else {
                    if (length2 <= i13) {
                        return new String(bArr, i7, i9, e.UTF_8);
                    }
                    i5 = i2 + 1;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void aFB() {
        boolean z = false;
        while (true) {
            try {
                try {
                    aFC();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    f.aFx().b(5, "Failed to read public suffix list", e);
                    if (z) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private void aFC() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        b.e eVarC = n.c(new l(n.s(resourceAsStream)));
        try {
            byte[] bArr = new byte[eVarC.readInt()];
            eVarC.readFully(bArr);
            byte[] bArr2 = new byte[eVarC.readInt()];
            eVarC.readFully(bArr2);
            e.b(eVarC);
            synchronized (this) {
                this.dRU = bArr;
                this.dRV = bArr2;
            }
            this.dRT.countDown();
        } catch (Throwable th) {
            e.b(eVarC);
            throw th;
        }
    }
}
