package com.ximalaya.ting.android.host.manager.l;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;
import com.ximalaya.ting.android.opensdk.player.service.XmPlayerException;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class c implements com.ximalaya.ting.android.opensdk.player.service.c {
    private static volatile c ccc;
    private com.cmcm.cmgame.view.a ccd;
    private e cce;

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kl() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Km() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kn() {
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void jp(int i) {
    }

    public static c VV() {
        if (ccc == null) {
            synchronized (c.class) {
                if (ccc == null) {
                    ccc = new c();
                }
            }
        }
        return ccc;
    }

    public void register() {
        if (this.cce == null) {
            this.ccd = null;
        }
        if (this.ccd == null) {
            this.ccd = VW();
        }
        this.cce.VX();
        com.cmcm.cmgame.a.aLz.a(this.ccd);
        com.ximalaya.ting.android.host.c.b.log("注册播放器监听,注册添加悬浮框");
        com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).b(this);
    }

    public void release() {
        com.ximalaya.ting.android.opensdk.player.a.eS(BaseApplication.getMyApplicationContext()).c(this);
        com.cmcm.cmgame.a.aLz.a((com.cmcm.cmgame.view.a) null);
        this.ccd = null;
        this.cce = null;
        com.ximalaya.ting.android.host.c.b.log("释放播放器监听，释放悬浮框等资源");
    }

    private com.cmcm.cmgame.view.a VW() {
        com.cmcm.cmgame.view.a aVar = this.ccd;
        if (aVar != null) {
            return aVar;
        }
        this.cce = new e();
        this.ccd = new com.cmcm.cmgame.view.a(this.cce.VY(), new AnonymousClass1());
        this.cce.b(this.ccd);
        this.ccd.bg(true);
        this.ccd.bf(false);
        this.ccd.b(new com.cmcm.cmgame.view.a.b() { // from class: com.ximalaya.ting.android.host.manager.l.c.2
            @Override // com.cmcm.cmgame.view.a.b
            public void r(MotionEvent motionEvent) {
                if (c.this.ccd == null) {
                    return;
                }
                if (motionEvent.getAction() == 1) {
                    FrameLayout.LayoutParams layoutParamsYP = c.this.ccd.yP();
                    layoutParamsYP.gravity = 8388613;
                    layoutParamsYP.rightMargin = 0;
                    c.this.ccd.a(layoutParamsYP);
                }
                FrameLayout.LayoutParams layoutParamsYP2 = c.this.ccd.yP();
                com.ximalaya.ting.android.host.c.b.log("拖拽宽度==" + layoutParamsYP2.width + "  " + layoutParamsYP2.height);
            }

            @Override // com.cmcm.cmgame.view.a.b
            public void s(MotionEvent motionEvent) {
                if (c.this.cce == null || c.this.ccd == null) {
                    return;
                }
                c.this.cce.a(c.this.ccd, false);
            }
        });
        return this.ccd;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.l.c$1, reason: invalid class name */
    class AnonymousClass1 implements com.cmcm.cmgame.view.a.InterfaceC0099a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("CMGameTopViewManager.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.manager.earn.CMGameTopViewManager$1", "android.view.View", "v", "", "void"), 99);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (c.this.cce == null || c.this.ccd == null) {
                return;
            }
            c.this.cce.c(c.this.ccd);
        }

        @Override // com.cmcm.cmgame.view.a.InterfaceC0099a
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kh() {
        e eVar = this.cce;
        if (eVar != null) {
            eVar.Od();
            this.cce.dw(true);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Ki() {
        e eVar = this.cce;
        if (eVar != null) {
            eVar.dw(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kj() {
        e eVar = this.cce;
        if (eVar != null) {
            eVar.dw(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void Kk() {
        e eVar = this.cce;
        if (eVar != null) {
            eVar.dw(false);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void a(PlayableModel playableModel, PlayableModel playableModel2) {
        e eVar = this.cce;
        if (eVar != null) {
            eVar.Od();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public void bK(int i, int i2) {
        e eVar = this.cce;
        if (eVar != null) {
            eVar.bN(i, i2);
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.player.service.c
    public boolean a(XmPlayerException xmPlayerException) {
        e eVar = this.cce;
        if (eVar != null) {
            eVar.Od();
        }
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            return false;
        }
        if (com.ximalaya.ting.android.host.util.c.c.eB(myApplicationContext)) {
            if (xmPlayerException != null && xmPlayerException.anV() == 726 && !TextUtils.isEmpty(xmPlayerException.getMessage())) {
                com.ximalaya.ting.android.framework.g.g.fz(xmPlayerException.getMessage());
                return false;
            }
            com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.host.a.h.host_play_fail);
            return false;
        }
        com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.host.a.h.host_net_error);
        return false;
    }
}
