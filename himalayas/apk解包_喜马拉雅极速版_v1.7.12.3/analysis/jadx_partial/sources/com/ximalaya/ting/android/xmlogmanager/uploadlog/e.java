package com.ximalaya.ting.android.xmlogmanager.uploadlog;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    protected long cZe;
    protected int cZf;
    private long cZg = 0;

    protected boolean canUpload() {
        if (this.cZg <= 0) {
            asc();
        }
        return System.currentTimeMillis() >= this.cZg + this.cZe;
    }

    protected void asc() {
        int i = this.cZf;
        if (i == 0) {
            this.cZg = 0L;
            return;
        }
        if (i == 1) {
            this.cZg = asd() + Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        } else if (i == 2) {
            this.cZg = 600000 + asd();
        } else if (i >= 3) {
            this.cZg = 1200000 + asd();
        }
    }

    private long asd() {
        return (new Random(System.currentTimeMillis()).nextInt(1800) % 1799) * 1000;
    }

    protected void ase() {
        this.cZg = 0L;
    }
}
