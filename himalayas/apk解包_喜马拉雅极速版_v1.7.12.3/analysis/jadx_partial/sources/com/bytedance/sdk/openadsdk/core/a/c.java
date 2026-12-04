package com.bytedance.sdk.openadsdk.core.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.i.j;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements View.OnClickListener, View.OnTouchListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    protected int p;
    protected int q;
    protected int r;
    protected int s;
    protected long t;
    protected long u;
    protected int v;
    protected int w;
    protected int x;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            c.onClick_aroundBody0((c) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("InteractionListener.java", c.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.a.c", "android.view.View", "arg0", "", "void"), 25);
    }

    protected abstract void a(View view, int i, int i2, int i3, int i4);

    static final void onClick_aroundBody0(c cVar, View view, org.a.a.a aVar) {
        if (j.a()) {
            cVar.a(view, cVar.p, cVar.q, cVar.r, cVar.s);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.p = (int) motionEvent.getRawX();
                this.q = (int) motionEvent.getRawY();
                this.t = System.currentTimeMillis();
                this.v = motionEvent.getToolType(0);
                this.w = motionEvent.getDeviceId();
                this.x = motionEvent.getSource();
                return false;
            case 1:
                this.r = (int) motionEvent.getRawX();
                this.s = (int) motionEvent.getRawY();
                this.u = System.currentTimeMillis();
                return false;
            default:
                return false;
        }
    }
}
