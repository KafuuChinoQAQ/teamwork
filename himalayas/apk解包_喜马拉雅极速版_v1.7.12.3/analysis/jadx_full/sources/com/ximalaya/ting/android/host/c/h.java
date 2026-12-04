package com.ximalaya.ting.android.host.c;

import android.app.Activity;
import android.os.Bundle;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;

/* JADX INFO: loaded from: classes.dex */
public class h implements com.ximalaya.ting.android.host.b.i {
    private boolean bTe;
    private int bTt;

    /* JADX INFO: loaded from: classes2.dex */
    private static class a {
        private static final h bTw = new h();
    }

    private h() {
        this.bTe = false;
        this.bTt = -1;
    }

    public static h QZ() {
        return a.bTw;
    }

    public void register() {
        e.log("登录：注册监听");
        this.bTe = false;
        com.ximalaya.ting.android.host.manager.a.c.SH().a(this);
    }

    public void unRegister() {
        e.log("登录：取消注册");
        this.bTe = true;
        com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
        e.log("登录：退出登录");
        if (this.bTe) {
            return;
        }
        Rb();
        com.ximalaya.ting.android.host.manager.login.f.dK(BaseApplication.getMyApplicationContext());
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        e.log("登录：登录成功");
        if (this.bTe) {
            return;
        }
        p.RD().RE();
        e.log("登录成功---触发一次同步操作");
        s.RO().kg(1);
        c.QT().cP(BaseApplication.getMyApplicationContext());
        final boolean z = com.ximalaya.ting.android.host.manager.l.a.VS() && (this.bTt == 1);
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.c.h.1
            @Override // java.lang.Runnable
            public void run() {
                if (h.this.bTe) {
                    return;
                }
                com.ximalaya.ting.android.host.manager.l.i.eh(z);
            }
        }, 1000L);
        Ra();
        com.ximalaya.ting.android.host.manager.l.i.Wf();
    }

    private void Ra() {
        if (this.bTt == 2) {
            com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.c.h.2
                @Override // java.lang.Runnable
                public void run() {
                    if (h.this.bTe) {
                        return;
                    }
                    Activity topActivity = BaseApplication.getTopActivity();
                    if (!(topActivity instanceof MainActivity)) {
                        topActivity = BaseApplication.getMainActivity();
                    }
                    if (topActivity instanceof MainActivity) {
                        ((MainActivity) topActivity).F((Bundle) null);
                    }
                }
            }, 500L);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
        e.log("登录：onUserChange");
        if (this.bTe) {
        }
    }

    public void ke(int i) {
        this.bTt = i;
    }

    public void Rb() {
        this.bTt = -1;
    }
}
