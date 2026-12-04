package com.ximalaya.ting.android.host.activity.base;

import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.SparseArray;
import android.view.MotionEvent;
import com.umeng.analytics.MobclickAgent;
import com.ximalaya.ting.android.framework.activity.BaseFragmentActivity;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.a;
import com.ximalaya.ting.android.host.activity.LockScreenActivity;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.manager.c;
import com.ximalaya.ting.android.host.manager.c.ab;
import com.ximalaya.ting.android.host.manager.c.p;
import com.ximalaya.ting.android.host.manager.h;
import com.ximalaya.ting.android.host.util.a.f;
import com.ximalaya.ting.android.xmutil.d;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseFragmentActivity2 extends BaseFragmentActivity implements IMainFunctionAction.d, f.c {
    private AssetManager axa;
    private Resources bEt;
    private Resources.Theme bEu;
    private IMainFunctionAction.c bEw;
    public boolean bEx;
    private List<String> bEv = new LinkedList();
    SparseArray<f.a> bEy = new SparseArray<>();

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public void C(Fragment fragment) {
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        super.onMultiWindowModeChanged(z);
        if (z) {
            g.jr(a.h.host_not_adapt_fine_in_multi_window_mode);
        }
        c.Sh().Si();
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c.Sh().Si();
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.ximalaya.ting.android.host.manager.b.a.C(this);
        this.bEx = false;
        ab.E(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // android.app.Activity
    public void finish() {
        if (isFinishing()) {
            return;
        }
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        d.i("BaseFragmentActivity2", "#########onResume:" + this);
        ab.onActivityResume(this);
        super.onResume();
        if (h.Su().Sv()) {
            p.Tc().dh(this);
            MobclickAgent.onResume(this);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        try {
            super.onStop();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ab.bYi = false;
        d.logToSd("BaseFragmentActivity2_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = BaseFragmentActivity2 onStop finish");
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        d.i("BaseFragmentActivity2", "#########onPause:" + this);
        super.onPause();
        if (getClass() != LockScreenActivity.class) {
            ab.TJ();
        }
        if (h.Su().Sv()) {
            MobclickAgent.onPause(this);
        }
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.ximalaya.ting.android.host.manager.b.a.D(this);
        this.bEy.clear();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public synchronized AssetManager getAssets() {
        if (this.axa == null) {
            return super.getAssets();
        }
        return this.axa;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public synchronized Resources getResources() {
        if (this.bEt == null) {
            return super.getResources();
        }
        return this.bEt;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.bEu;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.d
    public void a(IMainFunctionAction.c cVar) {
        this.bEw = cVar;
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.a.InterfaceC0014a
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        IMainFunctionAction.c cVar = this.bEw;
        if (cVar != null) {
            cVar.b(this, i, strArr, iArr);
            this.bEw = null;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // com.ximalaya.ting.android.host.util.a.f.c
    public void a(Integer num, f.a aVar) {
        this.bEy.put(num.intValue(), aVar);
    }

    @Override // com.ximalaya.ting.android.host.util.a.f.c
    public void d(Integer num) {
        this.bEy.remove(num.intValue());
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        SparseArray<f.a> sparseArray = this.bEy;
        if (sparseArray == null || sparseArray.get(i) == null) {
            return;
        }
        this.bEy.get(i).c(i, i2, intent);
    }
}
