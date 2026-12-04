package com.ximalaya.ting.lite.main.setting;

import android.os.Bundle;
import android.view.View;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class AccountSettingFragment extends BaseFragment2 {
    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    public AccountSettingFragment() {
        super(true, 0, (SlideView.a) null, com.ximalaya.ting.android.a.a.c.framework_bg_color);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.AccountSettingFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AccountSettingFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.view.dialog.LogoutUserPromptDialog", "", "", "", "void"), 46);
            ajc$tjp_1 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.AccountSettingFragment$1", "android.view.View", "v", "", "void"), 42);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (AccountSettingFragment.this.eY() != null) {
                com.ximalaya.ting.android.host.view.a.b bVar = new com.ximalaya.ting.android.host.view.a.b(AccountSettingFragment.this.eY());
                bVar.az("最近登录设备", "请前往喜马拉雅APP（非极速版）“账号-设置-账号和安全-最近登录设备”查看");
                bVar.setCanceledOnTouchOutside(false);
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, anonymousClass1, bVar);
                try {
                    bVar.show();
                } finally {
                    PluginAgent.aspectOf().afterDialogShow(aVarA);
                }
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_1, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        setTitle("设置");
        findViewById(com.ximalaya.ting.android.a.a.f.main_setting_recently_login_device).setOnClickListener(new AnonymousClass1());
        findViewById(com.ximalaya.ting.android.a.a.f.main_setting_logout_user).setOnClickListener(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.setting.AccountSettingFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("AccountSettingFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.setting.AccountSettingFragment$2", "android.view.View", "v", "", "void"), 55);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            String str;
            if (com.ximalaya.ting.android.host.util.b.c.environmentId == 1) {
                str = "http://m.ximalaya.com/account-cancellation/index.html?from=uting&v=" + System.currentTimeMillis();
            } else {
                str = "http://static2.test.ximalaya.com/yx/account-cancellation/last/dist/index.html?from=uting&v=" + System.currentTimeMillis();
            }
            Bundle bundle = new Bundle();
            bundle.putString("extra_url", str);
            bundle.putBoolean("fit_soft_keyboard", true);
            AccountSettingFragment.this.F(NativeHybridFragment.H(bundle));
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_account_setting;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }
}
