package com.cmcm.cmgame.view;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f2632a;
    private InterfaceC0099a aPI;
    private FrameLayout.LayoutParams aPJ;
    private b aPK;
    private boolean c = true;
    private boolean d = true;

    /* JADX INFO: renamed from: com.cmcm.cmgame.view.a$a, reason: collision with other inner class name */
    public interface InterfaceC0099a {
        void onClick(View view);
    }

    public interface b {
        void r(MotionEvent motionEvent);

        void s(MotionEvent motionEvent);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("CmGameTopView.java", a.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.view.CmGameTopView", "android.view.View", "arg0", "", "void"), 63);
    }

    public a(View view, InterfaceC0099a interfaceC0099a) {
        this.f2632a = view;
        this.aPI = interfaceC0099a;
    }

    public void a(FrameLayout.LayoutParams layoutParams) {
        this.aPJ = layoutParams;
    }

    public void b(b bVar) {
        this.aPK = bVar;
    }

    public b yO() {
        return this.aPK;
    }

    public FrameLayout.LayoutParams yP() {
        return this.aPJ;
    }

    public void bf(boolean z) {
        this.d = z;
    }

    public boolean yQ() {
        return this.d;
    }

    public void bg(boolean z) {
        this.c = z;
    }

    public boolean yR() {
        return this.c;
    }

    public View getView() {
        return this.f2632a;
    }

    static final void a(a aVar, View view, org.a.a.a aVar2) {
        aVar.aPI.onClick(view);
    }

    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        boolean z = this instanceof View.OnClickListener;
        if (z) {
            PluginAgent.aspectOf().onClick(aVarA);
        }
        if (z) {
            f.Hn().b(new com.cmcm.cmgame.view.b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        } else {
            a(this, view, aVarA);
        }
    }
}
