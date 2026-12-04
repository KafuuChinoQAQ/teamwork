package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class ExpressVideoView extends NativeVideoTsView implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean n;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            ExpressVideoView.onClick_aroundBody0((ExpressVideoView) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("ExpressVideoView.java", ExpressVideoView.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.nativeexpress.ExpressVideoView", "android.view.View", "arg0", "", "void"), 102);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void a(boolean z) {
    }

    public ExpressVideoView(Context context, k kVar, String str) {
        super(context, kVar, false, str);
        this.n = false;
        if ("draw_ad".equals(str)) {
            this.n = true;
        }
        setOnClickListener(this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void b() {
        this.d = false;
        n.h().s(String.valueOf(ah.d(this.f1863a.M())));
        super.b();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void c() {
        if (this.n) {
            super.c();
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.n = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        if (this.f1864b != null) {
            this.f1864b.f(z);
        }
    }

    public void d() {
        if (this.h != null) {
            ai.a(this.h, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        if (this.g != null && this.g.getVisibility() == 0) {
            j();
        } else {
            super.onWindowVisibilityChanged(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (this.g != null && this.g.getVisibility() == 0) {
            j();
        } else {
            super.onWindowFocusChanged(z);
        }
    }

    private void i() {
        ai.a(this.e, 0);
        ai.a(this.f, 0);
        ai.a(this.h, 8);
    }

    private void j() {
        f();
        if (this.e != null) {
            if (this.e.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.g.e.a(getContext()).a(this.f1863a.w().f(), this.f);
            }
        }
        i();
    }

    static final void onClick_aroundBody0(ExpressVideoView expressVideoView, View view, org.a.a.a aVar) {
        if (expressVideoView.g != null && expressVideoView.g.getVisibility() == 0) {
            ai.d(expressVideoView.e);
        }
        expressVideoView.c();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void setShowAdInteractionView(boolean z) {
        com.bytedance.sdk.openadsdk.core.video.nativevideo.h hVarU;
        if (this.f1864b == null || (hVarU = this.f1864b.u()) == null) {
            return;
        }
        hVarU.d(z);
    }
}
