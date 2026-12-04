package com.ximalaya.ting.android.host.manager.l;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static volatile j ccB;
    private boolean ccC = false;

    public static j Wl() {
        if (ccB == null) {
            synchronized (j.class) {
                if (ccB == null) {
                    ccB = new j();
                }
            }
        }
        return ccB;
    }

    public void ei(boolean z) {
        this.ccC = z;
    }

    public boolean Wm() {
        return this.ccC;
    }
}
