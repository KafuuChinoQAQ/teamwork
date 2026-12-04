package com.ximalaya.ting.android.host.activity;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.j;
import com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2;
import com.ximalaya.ting.android.host.b.i;
import com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class SmsLoginDialogActivity extends BaseFragmentActivity2 implements i {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    BaseDialogFragment bEj;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SmsLoginDialogActivity.java", SmsLoginDialogActivity.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 54);
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MN();
    }

    private void MN() {
        Bundle extras;
        if (isFinishing()) {
            return;
        }
        try {
            this.bEj = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UE().Ug();
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (this.bEj == null) {
            finish();
            return;
        }
        Bundle bundle = new Bundle();
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            bundle.putAll(extras);
        }
        this.bEj.setArguments(bundle);
        BaseDialogFragment baseDialogFragment = this.bEj;
        j supportFragmentManager = getSupportFragmentManager();
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, baseDialogFragment, supportFragmentManager, "SmsLoginProxyFragment");
        try {
            baseDialogFragment.a(supportFragmentManager, "SmsLoginProxyFragment");
            PluginAgent.aspectOf().afterDFShow(aVarA);
            this.bEj.a(new BaseDialogFragment.a() { // from class: com.ximalaya.ting.android.host.activity.SmsLoginDialogActivity.1
                @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment.a
                public void onDismiss() {
                    SmsLoginDialogActivity.this.finish();
                }
            });
            this.bEj.c(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.android.host.activity.SmsLoginDialogActivity.2
                @Override // com.ximalaya.ting.android.framework.a.a
                public void onReady() {
                    SmsLoginDialogActivity.this.finish();
                }
            });
        } catch (Throwable th) {
            PluginAgent.aspectOf().afterDFShow(aVarA);
            throw th;
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        BaseDialogFragment baseDialogFragment = this.bEj;
        if (baseDialogFragment != null) {
            baseDialogFragment.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        com.ximalaya.ting.android.host.manager.a.c.bWP = false;
        l.es(this);
        l.ZT();
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle != null) {
            bundle.remove("android:support:fragments");
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            finish();
        } else {
            com.ximalaya.ting.android.host.manager.a.c.SH().a(this);
        }
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        finish();
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
        finish();
    }
}
