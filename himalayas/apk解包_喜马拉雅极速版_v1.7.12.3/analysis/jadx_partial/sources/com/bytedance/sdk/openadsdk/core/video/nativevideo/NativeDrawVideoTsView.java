package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class NativeDrawVideoTsView extends NativeVideoTsView implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean n;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            NativeDrawVideoTsView.onClick_aroundBody0((NativeDrawVideoTsView) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("NativeDrawVideoTsView.java", NativeDrawVideoTsView.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeDrawVideoTsView", "android.view.View", "arg0", "", "void"), 91);
    }

    public NativeDrawVideoTsView(Context context, k kVar) {
        super(context, kVar);
        this.n = false;
        setOnClickListener(this);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView
    protected void b() {
        this.d = false;
        this.i = "draw_ad";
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

    public void a(Bitmap bitmap, int i) {
        com.bytedance.sdk.openadsdk.core.h.b().a(bitmap);
        this.j = i;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        if (this.g != null && this.g.getVisibility() == 0) {
            i();
        } else {
            super.onWindowVisibilityChanged(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        if (this.g != null && this.g.getVisibility() == 0) {
            i();
        } else {
            super.onWindowFocusChanged(z);
        }
    }

    private void d() {
        ai.a(this.e, 0);
        ai.a(this.f, 0);
        ai.a(this.h, 8);
    }

    private void i() {
        f();
        if (this.e != null) {
            if (this.e.getVisibility() == 0) {
                return;
            } else {
                com.bytedance.sdk.openadsdk.g.e.a(getContext()).a(this.f1863a.w().f(), this.f);
            }
        }
        d();
    }

    static final void onClick_aroundBody0(NativeDrawVideoTsView nativeDrawVideoTsView, View view, org.a.a.a aVar) {
        if (nativeDrawVideoTsView.g != null && nativeDrawVideoTsView.g.getVisibility() == 0) {
            ai.d(nativeDrawVideoTsView.e);
        }
        nativeDrawVideoTsView.c();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
