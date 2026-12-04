package com.ximalaya.ting.android.host.c;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static volatile o bUy;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ListenEarnCoinEnterGuideManager.java", o.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 99);
    }

    public void RC() {
    }

    @Deprecated
    public void dR(boolean z) {
    }

    private o() {
    }

    public static o RB() {
        if (bUy == null) {
            synchronized (o.class) {
                if (bUy == null) {
                    bUy = new o();
                }
            }
        }
        return bUy;
    }
}
