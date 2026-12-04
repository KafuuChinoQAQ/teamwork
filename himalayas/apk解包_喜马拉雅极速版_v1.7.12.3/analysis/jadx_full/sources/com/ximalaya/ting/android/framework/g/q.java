package com.ximalaya.ting.android.framework.g;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class q {
    private static long bwI = 600;
    private static long bwJ = 3000;
    private static long bwK = 10000;
    private static q bwL;
    private long aYT;
    private WeakReference<View> bwH;

    private q() {
    }

    public static q KC() {
        if (bwL == null) {
            bwL = new q();
        }
        return bwL;
    }

    public boolean cV(View view) {
        WeakReference<View> weakReference;
        if (System.currentTimeMillis() - this.aYT < bwI && (weakReference = this.bwH) != null && weakReference.get() == view) {
            return false;
        }
        this.bwH = new WeakReference<>(view);
        this.aYT = System.currentTimeMillis();
        return true;
    }
}
