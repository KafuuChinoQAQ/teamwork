package com.ximalaya.ting.lite.main.setting;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.m;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class LockScreenSettingFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private RelativeLayout dBE;
    private RelativeLayout dBF;
    private ImageView dBG;
    private ImageView dBH;
    private LinearLayout dBI;
    private View dBJ;
    private ViewGroup dBK;
    private ViewGroup dBL;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LockScreenSettingFragment.java", LockScreenSettingFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.LockScreenSettingFragment", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_5);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "锁屏显示";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    public static LockScreenSettingFragment aAn() {
        Bundle bundle = new Bundle();
        LockScreenSettingFragment lockScreenSettingFragment = new LockScreenSettingFragment();
        lockScreenSettingFragment.setArguments(bundle);
        return lockScreenSettingFragment;
    }

    public LockScreenSettingFragment() {
        super(true, 1, null);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("锁屏显示");
        CheckBox checkBox = (CheckBox) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_show_checkbox);
        this.dBF = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_ximalaya_rl);
        this.dBE = (RelativeLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_system_rl);
        this.dBG = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_xm_iv);
        this.dBH = (ImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_sys_iv);
        this.dBI = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_ximalaya_ll);
        this.dBL = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_show_container_rl);
        findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_android_q_goto_setting).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_goto_setting_tv).setOnClickListener(this);
        findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_goto_help_tv).setOnClickListener(this);
        this.dBJ = findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_divider);
        this.dBK = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_android_q_permission);
        if (Build.VERSION.SDK_INT >= 29 && !com.ximalaya.ting.android.host.util.j.eb(this.mContext)) {
            this.dBK.setVisibility(0);
            this.dBJ.setVisibility(8);
            int iD = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 16.0f);
            this.dBL.setPadding(iD, iD, iD, com.ximalaya.ting.android.framework.g.b.d(this.mContext, 6.0f));
        } else {
            this.dBK.setVisibility(8);
            this.dBJ.setVisibility(0);
        }
        boolean zAAp = aAp();
        boolean zAAo = aAo();
        if (!zAAp) {
            checkBox.setChecked(false);
            com.ximalaya.ting.android.host.util.e.i.a(4, this.dBG, this.dBH);
            this.dBI.setVisibility(8);
            this.dBF.setOnClickListener(null);
            this.dBE.setOnClickListener(null);
        } else {
            checkBox.setChecked(true);
            gq(zAAo);
            this.dBI.setVisibility(0);
        }
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ximalaya.ting.lite.main.setting.LockScreenSettingFragment.1
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("LockScreenSettingFragment.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.ximalaya.ting.lite.main.setting.LockScreenSettingFragment$1", "android.widget.CompoundButton:boolean", "buttonView:isChecked", "", "void"), 107);
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z)));
                if (z) {
                    LockScreenSettingFragment.this.gq(LockScreenSettingFragment.this.aAo());
                    LockScreenSettingFragment.this.dBI.setVisibility(0);
                } else {
                    com.ximalaya.ting.android.host.util.e.i.a(4, LockScreenSettingFragment.this.dBG, LockScreenSettingFragment.this.dBH);
                    LockScreenSettingFragment.this.dBI.setVisibility(8);
                    LockScreenSettingFragment.this.dBF.setOnClickListener(null);
                    LockScreenSettingFragment.this.dBE.setOnClickListener(null);
                }
                LockScreenSettingFragment.this.gs(z);
            }
        });
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_title_bar;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 111878;
        super.IJ();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_lock_screen_setting;
    }

    static final void a(LockScreenSettingFragment lockScreenSettingFragment, View view, org.a.a.a aVar) {
        int id = view.getId();
        if (id == com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_system_rl) {
            lockScreenSettingFragment.gq(false);
            lockScreenSettingFragment.gr(false);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_ximalaya_rl) {
            lockScreenSettingFragment.gq(true);
            lockScreenSettingFragment.gr(true);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_goto_setting_tv) {
            m.cw(lockScreenSettingFragment.mContext);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_goto_help_tv) {
            String str = "http://m.ximalaya.com/marketing/activity/1527/ts-" + System.currentTimeMillis();
            Bundle bundle = new Bundle();
            bundle.putString("extra_url", str);
            bundle.putBoolean("show_share_btn", true);
            lockScreenSettingFragment.a(NativeHybridFragment.class, bundle, (View) null);
            return;
        }
        if (id == com.ximalaya.ting.android.a.a.f.main_setting_lock_screen_android_q_goto_setting) {
            com.ximalaya.ting.android.host.util.j.ec(lockScreenSettingFragment.mContext);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq(boolean z) {
        if (z) {
            this.dBE.setOnClickListener(this);
            this.dBG.setVisibility(0);
            this.dBF.setOnClickListener(null);
            this.dBH.setVisibility(4);
            return;
        }
        this.dBF.setOnClickListener(this);
        this.dBH.setVisibility(0);
        this.dBE.setOnClickListener(null);
        this.dBG.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aAo() {
        return com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("KEY_LOCK_SCREEN_OPEN", true);
    }

    private boolean aAp() {
        return com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).getBoolean("KEY_LOCK_SCREEN_CHECKBOX_CHECKED", true);
    }

    private void gr(boolean z) {
        com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).j("KEY_LOCK_SCREEN_OPEN", z);
        gt(z || aAp());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gs(boolean z) {
        com.ximalaya.ting.android.opensdk.util.m.fr(this.mContext).j("KEY_LOCK_SCREEN_CHECKBOX_CHECKED", z);
        gt(z || aAo());
    }

    private void gt(boolean z) {
        if (com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext) != null) {
            com.ximalaya.ting.android.opensdk.player.a.eS(this.mContext).fa(z);
        }
    }
}
