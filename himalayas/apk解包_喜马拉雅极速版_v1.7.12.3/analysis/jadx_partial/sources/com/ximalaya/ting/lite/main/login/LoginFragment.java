package com.ximalaya.ting.lite.main.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.tencent.bugly.Bugly;
import com.ximalaya.ting.android.host.activity.web.WebActivity;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public class LoginFragment extends BaseLoginFragment {
    private LoginView dvy;

    @Override // com.ximalaya.ting.lite.main.login.BaseLoginFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "login";
    }

    @Override // com.ximalaya.ting.lite.main.login.BaseLoginFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void loadData() {
    }

    public LoginFragment() {
        super(true, null);
    }

    public static LoginFragment S(Bundle bundle) {
        LoginFragment loginFragment = new LoginFragment();
        loginFragment.setArguments(bundle);
        return loginFragment;
    }

    @Override // com.ximalaya.ting.lite.main.login.BaseLoginFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_login;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_head_layout;
    }

    @Override // com.ximalaya.ting.lite.main.login.BaseLoginFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        com.ximalaya.ting.android.host.manager.a.c.bWO = true;
        setTitle(com.ximalaya.ting.android.host.manager.login.b.J(getArguments()));
        initView();
    }

    private void initView() {
        this.dvy = (LoginView) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_login_view);
        this.dvy.a(this, getArguments());
        TextView textView = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_regiset_hint);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        spannableStringBuilder.append((CharSequence) "登录即代表您同意喜马拉雅");
        spannableStringBuilder.append((CharSequence) "《用户协议》");
        spannableStringBuilder.append((CharSequence) "，");
        spannableStringBuilder.append((CharSequence) "《隐私协议》");
        spannableStringBuilder.setSpan(new AnonymousClass1(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.main_orange)), 12, 18, 33);
        spannableStringBuilder.setSpan(new AnonymousClass2(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.main_orange)), 19, 25, 33);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        new com.ximalaya.ting.android.xmtrace.g.j().J(11509, "logIn").bj("currPage", "logIn").bj("oneKeyLogin", Bugly.SDK_IS_DEV).bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, "fullScreen").ath();
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.LoginFragment$1, reason: invalid class name */
    class AnonymousClass1 extends com.ximalaya.ting.lite.main.view.d {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LoginFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.LoginFragment$1", "android.view.View", "widget", "", "void"), 97);
        }

        AnonymousClass1(int i) {
            super(i);
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            Intent intent = new Intent(LoginFragment.this.mContext, (Class<?>) WebActivity.class);
            intent.putExtra("extra_url", com.ximalaya.ting.android.host.manager.login.m.XD());
            LoginFragment.this.startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.LoginFragment$2, reason: invalid class name */
    class AnonymousClass2 extends com.ximalaya.ting.lite.main.view.d {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LoginFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.LoginFragment$2", "android.view.View", "widget", "", "void"), 110);
        }

        AnonymousClass2(int i) {
            super(i);
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            Intent intent = new Intent(LoginFragment.this.mContext, (Class<?>) WebActivity.class);
            intent.putExtra("extra_url", com.ximalaya.ting.android.host.manager.login.m.XE());
            LoginFragment.this.startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        new com.ximalaya.ting.android.xmtrace.g.j().nn(11510).bj("oneKeyLogin", Bugly.SDK_IS_DEV).bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, "fullScreen").ath();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment
    public void finish() {
        super.finish();
        if (this.mActivity != null) {
            this.mActivity.finish();
            this.mActivity.overridePendingTransition(0, 0);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = 38370;
        super.IJ();
        LoginView loginView = this.dvy;
        if (loginView != null) {
            loginView.IJ();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        LoginView loginView = this.dvy;
        if (loginView != null) {
            loginView.onPause();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.ximalaya.ting.android.host.manager.a.c.bWO = false;
        com.ximalaya.ting.android.host.manager.a.c.bWQ = null;
        LoginView loginView = this.dvy;
        if (loginView != null) {
            loginView.onDestroy();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        LoginView loginView = this.dvy;
        if (loginView == null || !loginView.jE()) {
            return super.jE();
        }
        return true;
    }
}
