package com.ximalaya.ting.android.host.c;

import android.app.Activity;
import com.ximalaya.ting.android.framework.BaseApplication;

/* JADX INFO: loaded from: classes2.dex */
public class g implements com.ximalaya.ting.android.framework.g.a.InterfaceC0191a {
    private static volatile g bTr;

    private g() {
    }

    public static g QY() {
        if (bTr == null) {
            synchronized (g.class) {
                if (bTr == null) {
                    bTr = new g();
                }
            }
        }
        return bTr;
    }

    @Override // com.ximalaya.ting.android.framework.g.a.InterfaceC0191a
    public void r(Activity activity) {
        e.log("app切换到前台====");
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.c.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.ximalaya.ting.android.framework.g.b.cr(BaseApplication.getMyApplicationContext())) {
                    s.RO().kg(2);
                    e.log("1元提现:切换到前台，检测");
                    com.ximalaya.ting.android.host.manager.l.m.Wp().Wq();
                    l.Ri().Rl();
                }
            }
        }, 100L);
    }

    @Override // com.ximalaya.ting.android.framework.g.a.InterfaceC0191a
    public void s(Activity activity) {
        e.log("app切换到后台====");
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.c.g.2
            @Override // java.lang.Runnable
            public void run() {
                if (com.ximalaya.ting.android.framework.g.b.cr(BaseApplication.getMyApplicationContext())) {
                }
            }
        }, 100L);
    }
}
