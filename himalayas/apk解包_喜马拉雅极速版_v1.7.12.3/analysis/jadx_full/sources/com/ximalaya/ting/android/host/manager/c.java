package com.ximalaya.ting.android.host.manager;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static volatile c bVL;
    private int bVM = 0;

    public static c Sh() {
        if (bVL == null) {
            synchronized (c.class) {
                if (bVL == null) {
                    bVL = new c();
                }
            }
        }
        return bVL;
    }

    public void Si() {
        this.bVM = 0;
        com.ximalaya.ting.android.xmutil.d.d("FixPopuHeightManager", "屏幕高度发生变化，下次需要重新测量==");
    }
}
