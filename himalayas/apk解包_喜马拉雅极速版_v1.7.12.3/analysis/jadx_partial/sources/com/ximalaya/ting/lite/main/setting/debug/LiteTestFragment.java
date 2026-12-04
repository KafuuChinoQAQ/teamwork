package com.ximalaya.ting.lite.main.setting.debug;

import android.os.Bundle;
import android.support.v4.app.j;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.c.n;
import com.ximalaya.ting.android.host.c.p;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.l.i;
import com.ximalaya.ting.android.host.model.earn.FuliBallDialogDataModel;
import com.ximalaya.ting.android.host.model.earn.SignInDialogDataModel;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment;
import com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment;
import com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class LiteTestFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private TextView dCs;
    private TextView dCt;
    private TextView dCu;
    private EditText dCv;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LiteTestFragment.java", LiteTestFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.setting.debug.FindFragment3$ClearSpDialog", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 184);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.play.dialog.PlayFunctionMoreDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), 271);
        aJs = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_5);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "LiteTestFragment";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    public LiteTestFragment() {
        super(true, null);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("测试");
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_create_uuid).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_save_h5_url).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_open_h5_url).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_list_task_time).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_remove_sp).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_sign_in_dialog).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_coin_ad_center).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_oneyuansp).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_play).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_btn_time).setOnClickListener(this);
        this.dCt = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_time);
        this.dCs = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_list_task_time);
        this.dCu = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_local_h5_url);
        this.dCu.setOnClickListener(this);
        this.dCv = (EditText) findViewById(com.ximalaya.ting.android.a.a.f.main_et_h5_url);
        CheckBox checkBox = (CheckBox) findViewById(com.ximalaya.ting.android.a.a.f.main_check_weburl);
        checkBox.setChecked(m.fr(this.mActivity).getBoolean(com.ximalaya.ting.android.host.a.a.bGh, true));
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment.1
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("LiteTestFragment.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment$1", "android.widget.CompoundButton:boolean", "buttonView:isChecked", "", "void"), 96);
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z)));
                m.fr(LiteTestFragment.this.mActivity).j(com.ximalaya.ting.android.host.a.a.bGh, z);
            }
        });
        findViewById(com.ximalaya.ting.android.a.a.f.main_ll_lianxidingyue).setOnClickListener(new AnonymousClass2());
        findViewById(com.ximalaya.ting.android.a.a.f.main_ll_pay_wxin).setOnClickListener(new AnonymousClass3());
        aAw();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LiteTestFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment$2", "android.view.View", "v", "", "void"), 103);
        }

        AnonymousClass2() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            LiteTestFragment.this.F(NativeHybridFragment.f("http://m.test.ximalaya.com/business-sign-mobile-web/subscription/loginSign/1234?itemId=1010500100000222248&context=%7B%22H5%22%3A%22test_12345%22%7D", true));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LiteTestFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment$3", "android.view.View", "v", "", "void"), 112);
        }

        AnonymousClass3() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            LiteTestFragment.this.F(NativeHybridFragment.f("http://m.test.ximalaya.com/business-vip-presale-web/speed/product/page/1581584398554", true));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fre_lite_test;
    }

    static final void a(LiteTestFragment liteTestFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_save_h5_url) {
                liteTestFragment.aAu();
                com.ximalaya.ting.android.host.manager.p.a.d(new Runnable() { // from class: com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (LiteTestFragment.this.IX()) {
                            g.fA("保存成功");
                            LiteTestFragment.this.aAw();
                        }
                    }
                }, 200L);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_open_h5_url) {
                liteTestFragment.f(view, liteTestFragment.dCv.getText().toString());
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_tv_local_h5_url) {
                liteTestFragment.f(view, liteTestFragment.aAv());
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_create_uuid) {
                m.fr(liteTestFragment.mActivity).av("uuid_for_test", UUID.randomUUID().toString());
                g.fA("修改成功，重启app生效");
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_list_task_time) {
                int iCV = p.RD().cV(MainApplication.getMyApplicationContext());
                liteTestFragment.dCs.setText("自然时长(秒):" + iCV);
                com.ximalaya.ting.android.host.c.e.log("自然时长获取:" + iCV);
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_remove_sp) {
                FindFragment3.ClearSpDialog clearSpDialog = new FindFragment3.ClearSpDialog();
                j jVarEZ = liteTestFragment.eZ();
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, liteTestFragment, clearSpDialog, jVarEZ, "");
                try {
                    clearSpDialog.a(jVarEZ, "");
                    return;
                } finally {
                    PluginAgent.aspectOf().afterDFShow(aVarA);
                }
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_sign_in_dialog) {
                n.Ry().a(new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment.5
                    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
                    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

                    static {
                        ajc$preClinit();
                    }

                    private static void ajc$preClinit() {
                        org.a.b.b.b bVar = new org.a.b.b.b("LiteTestFragment.java", AnonymousClass5.class);
                        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM);
                        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.earn.dialog.FuliSignInDialogFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsListener.ErrorCode.DEXOPT_EXCEPTION);
                    }

                    @Override // com.ximalaya.ting.android.host.c.a.d
                    public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                        com.ximalaya.ting.android.host.c.e.log("请求广告====成功=====成功了");
                        FuliSignInDialogFragment fuliSignInDialogFragment = new FuliSignInDialogFragment();
                        fuliSignInDialogFragment.b(eVar);
                        SignInDialogDataModel signInDialogDataModel = new SignInDialogDataModel();
                        signInDialogDataModel.amount = 100;
                        signInDialogDataModel.signInDay = "5";
                        signInDialogDataModel.myCoinBalance = 108226;
                        fuliSignInDialogFragment.setArguments(FuliSignInDialogFragment.a(signInDialogDataModel));
                        j jVarEZ2 = LiteTestFragment.this.eZ();
                        org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_0, this, fuliSignInDialogFragment, jVarEZ2, "");
                        try {
                            fuliSignInDialogFragment.a(jVarEZ2, "");
                        } finally {
                            PluginAgent.aspectOf().afterDFShow(aVarA2);
                        }
                    }

                    @Override // com.ximalaya.ting.android.host.c.a.d
                    public void v(int i, String str) {
                        com.ximalaya.ting.android.host.c.e.log("请求广告====成功=====失败了====");
                        FuliSignInDialogFragment fuliSignInDialogFragment = new FuliSignInDialogFragment();
                        fuliSignInDialogFragment.b((com.ximalaya.ting.android.host.model.ad.e) null);
                        j jVarEZ2 = LiteTestFragment.this.eZ();
                        org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_1, this, fuliSignInDialogFragment, jVarEZ2, "");
                        try {
                            fuliSignInDialogFragment.a(jVarEZ2, "");
                        } finally {
                            PluginAgent.aspectOf().afterDFShow(aVarA2);
                        }
                    }
                });
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_coin_ad_center) {
                n.Ry().a(new com.ximalaya.ting.android.host.c.a.d() { // from class: com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment.6
                    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                    static {
                        ajc$preClinit();
                    }

                    private static void ajc$preClinit() {
                        org.a.b.b.b bVar = new org.a.b.b.b("LiteTestFragment.java", AnonymousClass6.class);
                        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.lite.main.earn.dialog.FuliCoinBallDialogAdThemeCenterFragment", "android.support.v4.app.FragmentManager:java.lang.String", "manager:tag", "", "void"), TbsListener.ErrorCode.RENAME_SUCCESS);
                    }

                    @Override // com.ximalaya.ting.android.host.c.a.d
                    public void v(int i, String str) {
                    }

                    @Override // com.ximalaya.ting.android.host.c.a.d
                    public void a(com.ximalaya.ting.android.host.model.ad.e eVar) {
                        com.ximalaya.ting.android.host.c.e.log("请求广告====成功=====成功了");
                        FuliBallDialogDataModel fuliBallDialogDataModel = new FuliBallDialogDataModel(0, 0);
                        fuliBallDialogDataModel.awardDesc = "";
                        fuliBallDialogDataModel.amount = 100;
                        fuliBallDialogDataModel.myCoinBalance = 2000;
                        fuliBallDialogDataModel.adPositionName = "xxx";
                        fuliBallDialogDataModel.adCSJCode = "xxx";
                        Bundle bundleC = FuliCoinBallDialogAdThemeCenterFragment.c(fuliBallDialogDataModel);
                        FuliCoinBallDialogAdThemeCenterFragment fuliCoinBallDialogAdThemeCenterFragment = new FuliCoinBallDialogAdThemeCenterFragment();
                        fuliCoinBallDialogAdThemeCenterFragment.b(eVar);
                        fuliCoinBallDialogAdThemeCenterFragment.setArguments(bundleC);
                        j jVarEZ2 = LiteTestFragment.this.eZ();
                        org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_0, this, fuliCoinBallDialogAdThemeCenterFragment, jVarEZ2, "");
                        try {
                            fuliCoinBallDialogAdThemeCenterFragment.a(jVarEZ2, "");
                        } finally {
                            PluginAgent.aspectOf().afterDFShow(aVarA2);
                        }
                    }
                });
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_oneyuansp) {
                i.Wi();
                i.Wh();
                com.ximalaya.ting.android.host.manager.l.m.Wt();
                g.fz("清除成功");
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_time) {
                long jCR = com.ximalaya.ting.android.host.c.j.Re().cR(liteTestFragment.mActivity);
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd HH:mm:ss", Locale.getDefault());
                    liteTestFragment.dCt.setText("时间：" + simpleDateFormat.format(Long.valueOf(jCR)));
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_oneyuansp) {
                i.Wi();
                i.Wh();
                com.ximalaya.ting.android.host.manager.l.m.Wt();
                g.fz("清除成功");
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_play) {
                PlayFunctionMoreDialogFragment playFunctionMoreDialogFragment = new PlayFunctionMoreDialogFragment();
                j jVarEZ2 = liteTestFragment.eZ();
                org.a.a.a aVarA2 = org.a.b.b.b.a(ajc$tjp_1, liteTestFragment, playFunctionMoreDialogFragment, jVarEZ2, "");
                try {
                    playFunctionMoreDialogFragment.a(jVarEZ2, "");
                } finally {
                    PluginAgent.aspectOf().afterDFShow(aVarA2);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void f(View view, String str) {
        if (TextUtils.isEmpty(str)) {
            g.fz("h5链接不能为空");
            return;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("iting") || strTrim.startsWith("uting") || strTrim.startsWith("http") || strTrim.startsWith("https")) {
            if (str.contains("test.") && com.ximalaya.ting.android.host.util.b.c.environmentId == 1 && com.ximalaya.ting.android.opensdk.a.b.isDebug && m.fr(MainApplication.getMyApplicationContext()).getBoolean(com.ximalaya.ting.android.host.a.a.bGh, true)) {
                g.fz("线上环境url中含有test字段,url = " + str);
            }
            l.a(this, strTrim, view);
            return;
        }
        g.fz("url错误");
    }

    public void aAu() {
        String strTrim = this.dCv.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            g.fz("保存链接不能为空");
            return;
        }
        if (strTrim.startsWith("iting") || strTrim.startsWith("uting") || strTrim.startsWith("http") || strTrim.startsWith("https")) {
            m.fr(this.mActivity).av("sp_temp_save_h5_open_temp", strTrim);
        } else {
            g.fz("url错误，保持失败");
        }
    }

    public String aAv() {
        return m.fr(this.mActivity).getString("sp_temp_save_h5_open_temp");
    }

    public void aAw() {
        StringBuilder sb = new StringBuilder();
        sb.append("本地保存的url(点击可以直接打开):");
        String strAAv = aAv();
        if (!TextUtils.isEmpty(strAAv)) {
            sb.append("\n");
            sb.append(strAAv);
        }
        this.dCu.setText(sb.toString());
    }
}
