package com.ximalaya.ting.android.framework.activity;

import android.R;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.o;
import android.view.MotionEvent;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.framework.c;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.r;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmutil.d;
import org.a.a.a;
import org.a.b.b.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseFragmentActivity extends FragmentActivity {
    private static final a.InterfaceC0333a ajc$tjp_0 = null;
    int brB;
    private Bundle brw;
    protected int height;
    protected int width;
    public long brx = 0;
    public boolean bry = false;
    public boolean brz = false;
    private boolean brA = false;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        b bVar = new b("BaseFragmentActivity.java", BaseFragmentActivity.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onBackPressed", "com.ximalaya.ting.android.framework.activity.BaseFragmentActivity", "", "", "", "void"), TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED);
    }

    public abstract void C(Fragment fragment);

    public void IA() {
    }

    public boolean Ix() {
        return true;
    }

    public int Iy() {
        return -1;
    }

    public void Iz() {
    }

    public void cJ(boolean z) {
    }

    public void cK(boolean z) {
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.brx = System.currentTimeMillis();
        d.i("BaseFragmentActivity", (System.currentTimeMillis() - this.brx) + " time_consume00 ");
        m.a(getWindow());
        d.i("BaseFragmentActivity", (System.currentTimeMillis() - this.brx) + " time_consume0 ");
        if (!com.ximalaya.ting.android.framework.g.b.cs(this) || !getClass().getName().contains("MainActivity")) {
            m.p(this);
        }
        d.i("BaseFragmentActivity", (System.currentTimeMillis() - this.brx) + " time_consume1 ");
        super.onCreate(bundle);
        this.width = r.t(this);
        this.height = r.u(this);
        if (r.cy(this)) {
            if (getResources().getConfiguration().orientation == 2 && !this.bry) {
                r.d(this, Iw());
            }
        } else if (!this.brz) {
            setRequestedOrientation(1);
        }
        BaseApplication.setTopActivity(this);
        if (Ix()) {
            BaseApplication.sInstance.init();
        }
        d.i("BaseFragmentActivity", (System.currentTimeMillis() - this.brx) + " time_consume2 ");
        int iIy = Iy();
        if (iIy > 0) {
            setContentView(iIy);
        } else {
            setContentView(c.i.framework_act_fragment);
        }
        d.i("BaseFragmentActivity", (System.currentTimeMillis() - this.brx) + " time_consume3 ");
        if (bundle == null) {
            this.brw = getIntent().getExtras();
        } else {
            this.brw = bundle;
        }
        d.i("BaseFragmentActivity", (System.currentTimeMillis() - this.brx) + " time_consume4 ");
    }

    protected int Iw() {
        return Math.abs(this.width - this.height) / 2;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (r.cy(this)) {
            if (configuration.orientation == 2 && !this.bry) {
                r.d(this, Iw());
            } else if (configuration.orientation == 1) {
                r.d(this, 0);
            }
        }
        if (com.ximalaya.ting.android.framework.g.b.co(this)) {
            setRequestedOrientation(2);
        } else if (com.ximalaya.ting.android.framework.g.b.Kt()) {
            setRequestedOrientation(1);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z || this.brA) {
            return;
        }
        this.brA = true;
        if (getClass().getName().contains("WelComeActivity") || getClass().getName().contains("LockScreenActivity")) {
            return;
        }
        m.a(getWindow());
        m.p(this);
        m.c(getWindow(), true);
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
        try {
            super.onSaveInstanceState(bundle);
        } catch (Exception unused) {
        }
        Bundle bundle2 = this.brw;
        if (bundle2 == null || bundle == null) {
            return;
        }
        bundle.putAll(bundle2);
    }

    public void d(int i, Fragment fragment) {
        if (fragment != null) {
            BaseFragment baseFragment = (BaseFragment) fragment;
            if (baseFragment.IZ()) {
                return;
            }
            baseFragment.cQ(true);
            a(getSupportFragmentManager().fK().a(i, fragment));
        }
    }

    protected void a(int i, Fragment fragment, int i2, int i3) {
        if (fragment != null) {
            BaseFragment baseFragment = (BaseFragment) fragment;
            if (baseFragment.IZ()) {
                return;
            }
            baseFragment.cQ(true);
            o oVarFK = getSupportFragmentManager().fK();
            if (i2 != 0 && i3 != 0) {
                oVarFK.g(i2, i3, i2, i3);
            }
            oVarFK.a(i, fragment);
            a(oVarFK);
        }
    }

    protected void e(int i, Fragment fragment) {
        a(i, fragment, 0, 0);
    }

    protected void a(Fragment fragment, int i, int i2) {
        if (fragment == null || !fragment.isAdded()) {
            return;
        }
        o oVarFK = getSupportFragmentManager().fK();
        if (i != 0 && i2 != 0) {
            oVarFK.g(i, i2, i, i2);
        }
        oVarFK.c(fragment);
        a(oVarFK);
    }

    protected void b(Fragment fragment, int i, int i2) {
        if (fragment == null || !fragment.isAdded() || fragment.isHidden()) {
            return;
        }
        o oVarFK = getSupportFragmentManager().fK();
        if (i != 0 && i2 != 0) {
            oVarFK.g(i, i2, i, i2);
        }
        oVarFK.b(fragment);
        a(oVarFK);
    }

    public void f(int i, Fragment fragment) {
        a(getSupportFragmentManager().fK().b(i, fragment));
    }

    private void a(o oVar) {
        if (oVar != null) {
            oVar.commitNowAllowingStateLoss();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BaseApplication.setTopActivity(this);
        Iz();
        IB();
        PluginAgent.onActivityResume(this);
        com.ximalaya.ting.android.firework.a.onActivityResume(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        IA();
        PluginAgent.onActivityPause(this);
        com.ximalaya.ting.android.firework.a.onActivityPause(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        PluginAgent.onActivityDestroy(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        super.setContentView(i);
        this.brB = i;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        com.ximalaya.ting.android.firework.a.HT().a(b.a(ajc$tjp_0, this, this));
        super.onBackPressed();
    }

    private void IB() {
        try {
            PluginAgent.setBuryPageAndLayoutTag(this, this, getWindow().getDecorView().findViewById(R.id.content), this.brB);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
