package okhttp3.internal.e;

import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    private int dQQ;
    private final int[] dQR = new int[10];

    void clear() {
        this.dQQ = 0;
        Arrays.fill(this.dQR, 0);
    }

    m cN(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.dQR;
            if (i < iArr.length) {
                this.dQQ = (1 << i) | this.dQQ;
                iArr[i] = i2;
                return this;
            }
        }
        return this;
    }

    boolean isSet(int i) {
        return ((1 << i) & this.dQQ) != 0;
    }

    int get(int i) {
        return this.dQR[i];
    }

    int size() {
        return Integer.bitCount(this.dQQ);
    }

    int aFl() {
        if ((this.dQQ & 2) != 0) {
            return this.dQR[1];
        }
        return -1;
    }

    int oM(int i) {
        return (this.dQQ & 16) != 0 ? this.dQR[4] : i;
    }

    int oN(int i) {
        return (this.dQQ & 32) != 0 ? this.dQR[5] : i;
    }

    int aFm() {
        if ((this.dQQ & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) != 0) {
            return this.dQR[7];
        }
        return 65535;
    }

    void c(m mVar) {
        for (int i = 0; i < 10; i++) {
            if (mVar.isSet(i)) {
                cN(i, mVar.get(i));
            }
        }
    }
}
