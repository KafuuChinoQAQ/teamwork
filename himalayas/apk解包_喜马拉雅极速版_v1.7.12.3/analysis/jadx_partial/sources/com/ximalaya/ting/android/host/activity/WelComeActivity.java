package com.ximalaya.ting.android.host.activity;

import android.R;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2;
import com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment;
import com.ximalaya.ting.android.host.fragment.guide.GuideUserForYuzhuangFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.host.manager.c.ab;
import com.ximalaya.ting.android.host.manager.d;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.manager.t.e;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.h;
import com.ximalaya.ting.android.host.util.k;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class WelComeActivity extends BaseFragmentActivity2 {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private ab bEm;
    private boolean bEn;
    private boolean bEo;
    public boolean bEl = true;
    private boolean bEp = true;
    private boolean bEq = false;
    private boolean bEr = false;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("WelComeActivity.java", WelComeActivity.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 272);
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public int Iy() {
        return com.ximalaya.ting.android.host.a.f.host_act_welcome;
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        k.log("WelCome oncreate");
        h.i(getWindow(), true);
        k.log("WelCome oncreate  1");
        super.onCreate(bundle);
        k.log("WelCome oncreate  2");
        if (!com.ximalaya.ting.android.host.e.c.dU(this)) {
            getWindow().clearFlags(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
        }
        if (getIntent() != null) {
            int flags = getIntent().getFlags();
            if ((2097152 & flags) != 0 && BaseApplication.getMainActivity() != null) {
                getIntent().setFlags(flags & (-2097153));
                finish();
                return;
            }
        }
        if (com.ximalaya.ting.android.host.manager.h.Su().Sv()) {
            MR();
        } else {
            MT();
        }
        k.log("WelCome oncreate  3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MO() throws Throwable {
        MP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MP() throws Throwable {
        this.bEo = true;
        if ((!this.bEq || this.bEp) && this.bEr) {
            return;
        }
        MQ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MQ() throws Throwable {
        MainApplication.getInstance().init();
        MainApplication.getInstance().applicationManager.TR();
        if (this.bEm == null) {
            this.bEm = new ab(this);
        }
        this.bEm.dY(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPermission() {
        d.a(this, this, new LinkedHashMap<String, Integer>() { // from class: com.ximalaya.ting.android.host.activity.WelComeActivity.1
            {
                put("android.permission.WRITE_EXTERNAL_STORAGE", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_sdcard));
                put("android.permission.READ_PHONE_STATE", Integer.valueOf(com.ximalaya.ting.android.host.a.h.host_deny_perm_read_phone_state));
            }
        }, new IMainFunctionAction.b() { // from class: com.ximalaya.ting.android.host.activity.WelComeActivity.2
            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
            public void v(Map<String, Integer> map) {
            }

            @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction.b
            public void MW() throws Throwable {
                WelComeActivity.this.MO();
            }
        }, new d.a() { // from class: com.ximalaya.ting.android.host.activity.WelComeActivity.3
            @Override // com.ximalaya.ting.android.host.manager.d.a
            public void dt(boolean z) throws Throwable {
                if (z) {
                    WelComeActivity.this.bEn = true;
                } else {
                    WelComeActivity.this.MO();
                }
            }

            @Override // com.ximalaya.ting.android.host.manager.d.a
            public void onCancel() throws Throwable {
                WelComeActivity.this.MO();
            }
        });
    }

    private void MR() throws Throwable {
        MS();
        boolean z = true;
        if (getIntent() != null && !getIntent().getBooleanExtra("isInit", true)) {
            z = false;
        }
        this.bEl = z;
        MainApplication.getInstance().init();
        MainApplication.getInstance().applicationManager.TR();
        this.bEm = new ab(this);
        this.bEm.Tv();
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ab abVar = this.bEm;
        if (abVar != null) {
            abVar.TI();
        }
        l.es(this);
    }

    @Override // com.ximalaya.ting.android.host.activity.base.BaseFragmentActivity2, com.ximalaya.ting.android.framework.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() throws Throwable {
        super.onResume();
        ab abVar = this.bEm;
        if (abVar != null) {
            abVar.onResume();
        }
        if (this.bEn) {
            this.bEn = false;
            MO();
        }
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    public boolean Ix() {
        return com.ximalaya.ting.android.host.e.c.dU(this);
    }

    public void MS() throws Throwable {
        com.ximalaya.ting.android.xmutil.d.logToSd("WelcomeActivity_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = WelcomeActivity requestData start");
        if (m.fr(this).getInt("app_start_count", 0) % 9 == 0) {
            ArrayList<String> arrayListLD = m.fr(this).lD("key_ad_downloaded_img_data");
            if (!l.c(arrayListLD)) {
                Iterator<String> it = arrayListLD.iterator();
                while (it.hasNext()) {
                    com.ximalaya.ting.android.framework.c.h.bZ(this).ff(it.next());
                }
            }
            m.fr(this).jW("key_ad_downloaded_img_data");
        }
        if (isFinishing()) {
            return;
        }
        j.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.WelComeActivity.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    l.P(WelComeActivity.this);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        if (com.ximalaya.ting.android.host.util.c.c.eB(getApplicationContext())) {
            e.l(getApplicationContext(), false);
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("WelcomeActivity_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = WelcomeActivity requestData finish");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return i == 4 || i == 3 || super.onKeyDown(i, keyEvent);
    }

    @Override // com.ximalaya.ting.android.framework.activity.BaseFragmentActivity
    protected int Iw() {
        float fMax = Math.max(this.width, this.height);
        float fMin = Math.min(this.width, this.height);
        return (int) (Math.abs(fMax - (((1.0f * fMin) / fMax) * fMin)) / 2.0f);
    }

    private void MT() {
        PrivacyPolicyDialogFragment.a aVar = new PrivacyPolicyDialogFragment.a() { // from class: com.ximalaya.ting.android.host.activity.WelComeActivity.5
            @Override // com.ximalaya.ting.android.host.fragment.PrivacyPolicyDialogFragment.a
            public void MX() throws Throwable {
                MainApplication.getInstance().init();
                MainApplication.getInstance().applicationManager.TR();
                WelComeActivity welComeActivity = WelComeActivity.this;
                welComeActivity.bEr = welComeActivity.MU();
                WelComeActivity.this.requestPermission();
            }
        };
        com.ximalaya.ting.android.host.manager.h.Su().Sw();
        PrivacyPolicyDialogFragment privacyPolicyDialogFragmentA = PrivacyPolicyDialogFragment.a(aVar);
        android.support.v4.app.j supportFragmentManager = getSupportFragmentManager();
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, privacyPolicyDialogFragmentA, supportFragmentManager, "PrivacyPolicy");
        try {
            privacyPolicyDialogFragmentA.a(supportFragmentManager, "PrivacyPolicy");
        } finally {
            PluginAgent.aspectOf().afterDFShow(aVarA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean MU() {
        if (TextUtils.isEmpty(com.ximalaya.ting.android.host.util.a.c.eh(this))) {
            return false;
        }
        CommonRequestM.canShowGuideForYz(new com.ximalaya.ting.android.opensdk.b.c<Boolean>() { // from class: com.ximalaya.ting.android.host.activity.WelComeActivity.6
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Boolean bool) throws Throwable {
                WelComeActivity.this.bEq = true;
                if (bool == null || !bool.booleanValue()) {
                    WelComeActivity.this.bEp = false;
                    if (WelComeActivity.this.bEo) {
                        WelComeActivity.this.MP();
                        return;
                    }
                    return;
                }
                WelComeActivity.this.bEp = true;
                WelComeActivity.this.MV();
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                WelComeActivity.this.bEq = true;
                WelComeActivity.this.bEp = true;
                WelComeActivity.this.MV();
            }
        });
        com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.WelComeActivity.7
            @Override // java.lang.Runnable
            public void run() {
                if (WelComeActivity.this.bEq) {
                    return;
                }
                WelComeActivity.this.MV();
            }
        }, 500L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void MV() {
        GuideUserForYuzhuangFragment guideUserForYuzhuangFragment = new GuideUserForYuzhuangFragment();
        guideUserForYuzhuangFragment.b(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.android.host.activity.WelComeActivity.8
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() throws Throwable {
                WelComeActivity.this.MQ();
            }
        });
        d(R.id.content, guideUserForYuzhuangFragment);
        m.fr(MainApplication.getMyApplicationContext()).j("key_guide_showed", true);
    }
}
