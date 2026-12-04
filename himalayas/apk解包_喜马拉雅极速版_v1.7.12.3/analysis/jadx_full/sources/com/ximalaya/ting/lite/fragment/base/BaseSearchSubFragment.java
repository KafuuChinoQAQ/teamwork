package com.ximalaya.ting.lite.fragment.base;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.b.r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSearchSubFragment<T> extends BaseSearchFragment<T> implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    protected int deK;
    protected int deL;
    protected j deM;
    protected String deN;
    protected int deO;
    protected int deP;
    protected int deQ;
    protected ImageView deR;
    protected String keyword;
    protected boolean deJ = true;
    protected boolean deS = true;
    private boolean deT = true;
    protected boolean deU = false;
    protected boolean deV = false;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseSearchSubFragment.java", BaseSearchSubFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.fragment.base.BaseSearchSubFragment", "android.view.View", "v", "", "void"), 64);
    }

    protected void aur() {
    }

    protected void dO(View view) {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.deR = (ImageView) findViewById(com.ximalaya.ting.android.c.a.c.search_btn_top);
        r.a(this, this.deR);
    }

    static final void a(BaseSearchSubFragment baseSearchSubFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view) && view.getId() == com.ximalaya.ting.android.c.a.c.search_btn_top) {
            baseSearchSubFragment.dO(view);
        }
    }

    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    protected void fP(boolean z) {
        r.a(z ? 0 : 4, this.deR);
    }

    @Override // com.ximalaya.ting.lite.fragment.base.BaseSearchFragment
    protected BaseFragment.a bD(T t) {
        BaseFragment.a aVarBD = super.bD(t);
        this.deS = false;
        return aVarBD;
    }

    public void a(j jVar) {
        if (this.deM != jVar) {
            this.deM = jVar;
        }
    }

    public void a(int i, BaseSearchFragment baseSearchFragment) {
        this.deL = i;
    }

    protected boolean aus() {
        return this.deL == 0;
    }
}
