package com.ximalaya.ting.android.host.c;

import android.app.Activity;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.c.ab;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.cmcm.cmgame.f, com.cmcm.cmgame.i, com.cmcm.cmgame.j {
    private String bTd;
    private boolean bTe;
    private boolean bTf;

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    private static class C0199a {
        private static final a bTj = new a();
    }

    private a() {
        this.bTd = "";
        this.bTe = false;
        this.bTf = false;
    }

    public static a QR() {
        return C0199a.bTj;
    }

    public void register() {
        this.bTe = false;
        b.log("注册CM游戏监听");
        com.cmcm.cmgame.a.aLz.a((com.cmcm.cmgame.j) this);
        com.cmcm.cmgame.a.aLz.a((com.cmcm.cmgame.f) this);
        com.cmcm.cmgame.a.aLz.a((com.cmcm.cmgame.i) this);
    }

    public void unRegister() {
        this.bTe = true;
        com.cmcm.cmgame.a.aLz.xn();
        com.ximalaya.ting.android.host.manager.l.c.VV().release();
        com.cmcm.cmgame.a.aLz.xm();
        com.cmcm.cmgame.a.aLz.xo();
    }

    public void B(Activity activity) {
        if (activity == null) {
            this.bTd = "";
            return;
        }
        this.bTd = activity.getClass().getName();
        if (TextUtils.isEmpty(this.bTd)) {
            return;
        }
        if (this.bTd.startsWith("com.cmcm.cmgame") || this.bTd.startsWith("com.bytedance.sdk")) {
            ab.bYh = false;
        }
    }

    @Override // com.cmcm.cmgame.j
    public void i(final String str, final int i) {
        if (this.bTe) {
            return;
        }
        com.ximalaya.ting.android.opensdk.util.j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                List<com.cmcm.cmgame.gamedata.b.i> listXp = com.cmcm.cmgame.a.aLz.xp();
                if (listXp == null) {
                    listXp = new ArrayList<>();
                }
                String name = "";
                for (int i2 = 0; i2 < listXp.size() && !TextUtils.isEmpty(str); i2++) {
                    com.cmcm.cmgame.gamedata.b.i iVar = listXp.get(i2);
                    if (iVar != null && str.equals(iVar.getGameId())) {
                        name = iVar.getName();
                    }
                }
                new com.ximalaya.ting.android.xmtrace.g.j().nl(8154).mO("gameOver").bj("gameTime", i + "").bj("gameId", str).bj("gameName", name).bj(com.ximalaya.ting.android.host.xdcs.a.b.AB_TEST, com.ximalaya.ting.android.host.manager.l.n.Ww() + "").ath();
            }
        });
        if (i == 0) {
            b.log("本次玩游戏时长小于1秒，不做处理");
            return;
        }
        b.log("游戏全局监听:本次玩游戏时长=" + i);
        c.QT().G(BaseApplication.getMyApplicationContext(), i);
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.c.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.bTe) {
                    return;
                }
                String name = MainActivity.class.getName();
                if (!TextUtils.isEmpty(name) && name.equals(a.this.bTd)) {
                    Activity topActivity = BaseApplication.getTopActivity();
                    if (topActivity instanceof FragmentActivity) {
                        FragmentActivity fragmentActivity = (FragmentActivity) topActivity;
                        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                            b.log("领金币-->已登录");
                            com.ximalaya.ting.android.host.manager.l.a.a(fragmentActivity, null);
                        } else {
                            b.log("领金币-->未登录");
                            com.ximalaya.ting.android.host.manager.l.a.c(fragmentActivity);
                        }
                    }
                }
            }
        }, 500L);
    }

    @Override // com.cmcm.cmgame.f
    public void p(String str, String str2) {
        this.bTf = true;
        if (this.bTe) {
            return;
        }
        com.ximalaya.ting.android.host.manager.l.c.VV().register();
    }

    @Override // com.cmcm.cmgame.i
    public void bj(String str) {
        this.bTf = false;
        if (this.bTe) {
            return;
        }
        com.ximalaya.ting.android.host.manager.l.c.VV().release();
    }
}
