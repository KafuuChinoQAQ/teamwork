package com.ximalaya.ting.android.host.manager.c;

/* JADX INFO: loaded from: classes2.dex */
public class n extends com.ximalaya.ting.android.host.util.b.e {
    private static volatile n bXH;

    private n() {
    }

    public static n SV() {
        if (bXH == null) {
            synchronized (n.class) {
                if (bXH == null) {
                    bXH = new n();
                }
            }
        }
        return bXH;
    }

    public String SW() {
        return aam() + "subapp/loading";
    }

    public String SX() {
        return aam() + "subapp/direct";
    }

    public String SY() {
        return aam() + "subapp/feed";
    }

    public String SZ() {
        return aam() + "subapp/popup";
    }

    public String Ta() {
        return aam() + "subapp/person";
    }
}
