package com.cmcm.cmgame.activity;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends FragmentActivity implements View.OnClickListener {
    private static final /* synthetic */ org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2549a = "gamesdk_" + getClass().getSimpleName();

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseActivity.kt", a.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmcm.cmgame.activity.a", "android.view.View", "arg0", "", "void"), 0);
    }

    protected void a() {
    }

    protected void a(View view) {
        a.b.b.c.i(view, "v");
    }

    protected void b() {
    }

    protected void init() {
    }

    protected void initView() {
    }

    protected int xu() {
        return -1;
    }

    protected final void a(String str) {
        a.b.b.c.i(str, "msg");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Log.d(this.f2549a, str);
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a("===================" + getClass().getSimpleName());
        if (xu() > 0) {
            setContentView(xu());
        }
        init();
        initView();
        a();
        b();
    }

    static final /* synthetic */ void a(a aVar, View view, org.a.a.a aVar2) {
        a.b.b.c.i(view, "v");
        aVar.a(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }
}
