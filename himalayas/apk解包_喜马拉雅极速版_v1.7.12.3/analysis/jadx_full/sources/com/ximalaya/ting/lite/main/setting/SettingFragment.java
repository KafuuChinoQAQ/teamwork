package com.ximalaya.ting.lite.main.setting;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment;
import com.ximalaya.ting.lite.main.setting.debug.LiteTestFragment;

/* JADX INFO: loaded from: classes2.dex */
public class SettingFragment extends BaseFragment2 implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, RadioGroup.OnCheckedChangeListener {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private RadioGroup dBN;
    private LinearLayout dBO;
    private TextView dBP;
    private LinearLayout dBQ;
    private LinearLayout dBR;
    private LinearLayout dBS;
    private LinearLayout dBT;
    private TextView dBU;
    private TextView dBV;
    private TextView dBW;
    private com.ximalaya.ting.android.framework.view.dialog.a dBX;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SettingFragment.java", SettingFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.SettingFragment", "android.view.View", "v", "", "void"), 362);
        ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.ximalaya.ting.lite.main.setting.SettingFragment", "android.widget.CompoundButton:boolean", "buttonView:isChecked", "", "void"), TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON);
        aJs = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.ximalaya.ting.lite.main.setting.SettingFragment", "android.widget.RadioGroup:int", "group:checkedId", "", "void"), TbsListener.ErrorCode.INFO_USE_BACKUP_FILE_INSTALL_BY_SERVER);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "setting";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nj() {
        return false;
    }

    public SettingFragment() {
        super(true, 0, (SlideView.a) null, com.ximalaya.ting.android.a.a.c.framework_bg_color);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dBN = (RadioGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_choose_environment);
        TextView textView = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_open_ubt_debug_dialog);
        TextView textView2 = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_debug_info_enter);
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            int i = m.fr(this.mContext).getInt("key_request_environment", (com.ximalaya.ting.android.opensdk.a.b.isDebug && com.ximalaya.ting.android.host.util.b.c.cnx) ? 4 : 1);
            if (i == 1) {
                this.dBN.check(com.ximalaya.ting.android.a.a.f.main_release);
            } else if (i == 4) {
                this.dBN.check(com.ximalaya.ting.android.a.a.f.main_debug);
            } else if (i == 6) {
                this.dBN.check(com.ximalaya.ting.android.a.a.f.main_uat);
            }
            com.ximalaya.ting.android.host.util.b.e.aad().kX(i);
            this.dBN.setVisibility(0);
            this.dBN.setOnCheckedChangeListener(this);
            textView.setVisibility(0);
            textView.setOnClickListener(this);
            textView2.setVisibility(0);
            textView2.setOnClickListener(new AnonymousClass1());
        } else {
            this.dBN.setOnCheckedChangeListener(null);
            this.dBN.setVisibility(8);
            textView.setOnClickListener(null);
            textView.setVisibility(8);
            textView2.setVisibility(8);
            textView2.setOnClickListener(null);
        }
        this.dBO = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_clear_cache);
        this.dBP = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_cache_size);
        this.dBO.setOnClickListener(this);
        this.dBQ = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_user_preference);
        this.dBQ.setOnClickListener(this);
        this.dBR = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_ll_check_update);
        this.dBR.setOnClickListener(this);
        this.dBU = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_btn_logout_login);
        this.dBU.setOnClickListener(this);
        this.dBS = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen);
        this.dBT = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_account_and_security);
        this.dBT.setOnClickListener(this);
        if (com.ximalaya.ting.android.host.util.j.Zv()) {
            this.dBS.setVisibility(8);
            this.dBS.setOnClickListener(null);
        } else {
            this.dBS.setVisibility(0);
            this.dBS.setOnClickListener(this);
        }
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            this.dBU.setText("退出登录");
        } else {
            this.dBU.setText("登录/注册");
        }
        this.dBV = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_version);
        this.dBV.setOnClickListener(this);
        this.dBW = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_user_agreement);
        findViewById(com.ximalaya.ting.android.a.a.f.main_exit).setOnClickListener(this);
        aAq();
        aAt();
        setTitle("设置");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.SettingFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SettingFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.SettingFragment$1", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_5);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                SettingFragment.this.F(new LiteTestFragment());
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void aAq() {
        if (this.dBW == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        spannableStringBuilder.append((CharSequence) "喜马拉雅极速版");
        spannableStringBuilder.append((CharSequence) "《用户协议》");
        spannableStringBuilder.append((CharSequence) "，");
        spannableStringBuilder.append((CharSequence) "《隐私协议》");
        spannableStringBuilder.setSpan(new AnonymousClass2(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.main_orange)), 7, 13, 33);
        spannableStringBuilder.setSpan(new AnonymousClass3(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.main_orange)), 14, 20, 33);
        this.dBW.setText(spannableStringBuilder);
        this.dBW.setMovementMethod(LinkMovementMethod.getInstance());
        this.dBW.setHighlightColor(0);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.SettingFragment$2, reason: invalid class name */
    class AnonymousClass2 extends com.ximalaya.ting.lite.main.view.d {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SettingFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.SettingFragment$2", "android.view.View", "widget", "", "void"), TbsListener.ErrorCode.RENAME_FAIL);
        }

        AnonymousClass2(int i) {
            super(i);
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            SettingFragment.this.F(NativeHybridFragment.f(com.ximalaya.ting.android.host.manager.login.m.XD(), true));
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new i(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.SettingFragment$3, reason: invalid class name */
    class AnonymousClass3 extends com.ximalaya.ting.lite.main.view.d {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SettingFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.SettingFragment$3", "android.view.View", "widget", "", "void"), 242);
        }

        AnonymousClass3(int i) {
            super(i);
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            SettingFragment.this.F(NativeHybridFragment.f(com.ximalaya.ting.android.host.manager.login.m.XE(), true));
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new j(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        String strEj = com.ximalaya.ting.android.host.util.a.c.ej(this.mContext);
        this.dBV.setText("V" + strEj);
        aAr();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            this.dBU.setText("退出登录");
            this.dBT.setVisibility(0);
        } else {
            this.dBU.setText("登录/注册");
            this.dBT.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ximalaya.ting.lite.main.setting.SettingFragment$4] */
    private void aAr() {
        new com.ximalaya.ting.android.opensdk.util.j<Void, Void, String>() { // from class: com.ximalaya.ting.lite.main.setting.SettingFragment.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String doInBackground(Void... voidArr) {
                return x.j(com.ximalaya.ting.android.framework.g.k.KB() + p.getDownloadService().getDownloadedFileSize());
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: gP, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(final String str) {
                SettingFragment.this.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.setting.SettingFragment.4.1
                    @Override // com.ximalaya.ting.android.framework.a.a
                    public void onReady() {
                        if (!SettingFragment.this.IX() || SettingFragment.this.dBP == null) {
                            return;
                        }
                        SettingFragment.this.dBP.setText("" + str);
                    }
                });
            }
        }.execute(new Void[0]);
    }

    private void aAs() {
        DownloadCacheFragment downloadCacheFragment = new DownloadCacheFragment();
        downloadCacheFragment.a(new com.ximalaya.ting.android.host.b.f() { // from class: com.ximalaya.ting.lite.main.setting.SettingFragment.5
            @Override // com.ximalaya.ting.android.host.b.f
            public void a(Class<?> cls, int i, Object... objArr) {
                if (!SettingFragment.this.IX() || SettingFragment.this.dBP == null || objArr == null || objArr.length <= 0) {
                    return;
                }
                SettingFragment.this.dBP.setText(x.j(((Float) objArr[0]).floatValue()));
            }
        });
        F(downloadCacheFragment);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_lite_fra_setting;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    private void aAt() {
        if (this.dBX == null) {
            this.dBX = new com.ximalaya.ting.android.framework.view.dialog.a(eY()).cX(false).jz(com.ximalaya.ting.android.a.a.i.main_logout_msg).a(new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.setting.SettingFragment.6
                @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
                public void Li() {
                    SettingFragment.this.logout();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logout() {
        com.ximalaya.ting.android.host.manager.a.c.de(this.mContext);
        finish();
    }

    static final void a(SettingFragment settingFragment, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (com.ximalaya.ting.android.a.a.f.main_ll_clear_cache == id) {
            settingFragment.aAs();
            return;
        }
        if (com.ximalaya.ting.android.a.a.f.main_ll_check_update == id) {
            if (settingFragment.eY() == null || !(settingFragment.eY() instanceof MainActivity)) {
                return;
            }
            ((MainActivity) settingFragment.eY()).MD().m(view, false);
            return;
        }
        if (com.ximalaya.ting.android.a.a.f.main_btn_logout_login == id) {
            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                if (settingFragment.dBX.isShowing()) {
                    return;
                }
                settingFragment.dBX.Ld();
                return;
            }
            com.ximalaya.ting.android.host.manager.a.c.H(settingFragment.eY(), 1);
            return;
        }
        if (com.ximalaya.ting.android.a.a.f.main_ll_user_preference == id) {
            settingFragment.F(SimpleCustomizeFragment.r(true, false));
            return;
        }
        if (com.ximalaya.ting.android.a.a.f.main_tv_version == id) {
            settingFragment.F(new DebugFragment());
            return;
        }
        if (com.ximalaya.ting.android.a.a.f.main_open_ubt_debug_dialog == id) {
            com.ximalaya.ting.android.xmtrace.g.asD().V(settingFragment.eY());
            return;
        }
        if (com.ximalaya.ting.android.a.a.f.main_exit == id) {
            if (settingFragment.eY() instanceof MainActivity) {
                ((MainActivity) settingFragment.eY()).Mh();
            }
        } else if (com.ximalaya.ting.android.a.a.f.main_setting_lock_screen == id) {
            settingFragment.F(LockScreenSettingFragment.aAn());
        } else if (com.ximalaya.ting.android.a.a.f.main_setting_account_and_security == id) {
            settingFragment.F(new AccountSettingFragment());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new k(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_1, this, this, compoundButton, org.a.b.a.b.gJ(z)));
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        int i2;
        PluginAgent.aspectOf().rGOnCheckedChanged(org.a.b.b.b.a(aJs, this, this, radioGroup, org.a.b.a.b.pc(i)));
        if (i == com.ximalaya.ting.android.a.a.f.main_release) {
            i2 = 1;
        } else if (i == com.ximalaya.ting.android.a.a.f.main_debug) {
            i2 = 4;
        } else {
            i2 = i == com.ximalaya.ting.android.a.a.f.main_uat ? 6 : 1;
        }
        com.ximalaya.ting.android.opensdk.player.a aVarES = com.ximalaya.ting.android.opensdk.player.a.eS(this.mActivity);
        if (aVarES.isPlaying()) {
            aVarES.pause();
        }
        aVarES.ala();
        aVarES.JY();
        aVarES.alt();
        aVarES.JZ();
        com.ximalaya.ting.android.host.util.b.e.aad().kX(i2);
        m.fr(this.mContext).av("local_store_radio_channel_list", "");
        MainApplication.getMyApplicationContext().getSharedPreferences(com.sina.util.dnscache.a.isMainProcess ? "HttpDNSConstantsJson_main" : "HttpDNSConstantsJson_player", 0).edit().remove("ConfigText").apply();
        m.fr(this.mContext).m("key_request_environment", i2);
        logout();
        if (eY() instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) eY();
            Bundle bundle = new Bundle();
            bundle.putBoolean("tab_show_replace", true);
            mainActivity.b(com.ximalaya.ting.android.host.manager.x.a.cjj, bundle);
        }
        com.ximalaya.ting.android.host.hybrid.b.c.QK();
        MainApplication.initRiskVerifyConfig(this.mContext);
    }
}
