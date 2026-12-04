package com.ximalaya.ting.lite.main.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.bugly.Bugly;
import com.ximalaya.ting.android.host.activity.web.WebActivity;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public class SmsLoginFragment extends BaseLoginFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private TextView bEO;
    private LoginView dvy;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SmsLoginFragment.java", SmsLoginFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 38);
    }

    @Override // com.ximalaya.ting.lite.main.login.BaseLoginFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "smsLogin";
    }

    static final View a(SmsLoginFragment smsLoginFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = com.ximalaya.ting.android.a.a.h.main_sms_login_layout;
        View view = (View) com.ximalaya.a.c.Hm().a(new k(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        this.bEO = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_sms_login_title);
        this.dvy = (LoginView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_login_view);
        this.dvy.a(this, getArguments());
        this.bEO.setText(com.ximalaya.ting.android.host.manager.login.b.J(getArguments()));
        ImageView imageView = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_close);
        imageView.setAlpha(0.4f);
        imageView.setOnClickListener(new AnonymousClass1());
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_regiset_hint);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
        spannableStringBuilder.append((CharSequence) "登录即代表您同意喜马拉雅");
        spannableStringBuilder.append((CharSequence) "《用户协议》");
        spannableStringBuilder.append((CharSequence) "，");
        spannableStringBuilder.append((CharSequence) "《隐私协议》");
        spannableStringBuilder.setSpan(new AnonymousClass2(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.host_color_999999), true), 12, 18, 33);
        spannableStringBuilder.setSpan(new AnonymousClass3(android.support.v4.content.a.m(this.mContext, com.ximalaya.ting.android.a.a.c.host_color_999999), true), 19, 25, 33);
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        this.dvy.setShowLayoutListener(new g() { // from class: com.ximalaya.ting.lite.main.login.SmsLoginFragment.4
            @Override // com.ximalaya.ting.lite.main.login.g
            public void nP(int i2) {
                if (SmsLoginFragment.this.bEO == null) {
                    return;
                }
                if (i2 == 0) {
                    SmsLoginFragment.this.bEO.setVisibility(0);
                } else {
                    SmsLoginFragment.this.bEO.setVisibility(4);
                }
            }
        });
        new com.ximalaya.ting.android.xmtrace.g.j().J(11509, "logIn").bj("currPage", "logIn").bj("oneKeyLogin", Bugly.SDK_IS_DEV).bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, "halfScreen").ath();
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.SmsLoginFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SmsLoginFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.SmsLoginFragment$1", "android.view.View", "v", "", "void"), 50);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (SmsLoginFragment.this.mActivity != null) {
                SmsLoginFragment.this.mActivity.finish();
            } else {
                SmsLoginFragment.this.ID();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.SmsLoginFragment$2, reason: invalid class name */
    class AnonymousClass2 extends com.ximalaya.ting.lite.main.view.d {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SmsLoginFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.SmsLoginFragment$2", "android.view.View", "widget", "", "void"), 72);
        }

        AnonymousClass2(int i, boolean z) {
            super(i, z);
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            Intent intent = new Intent(SmsLoginFragment.this.mContext, (Class<?>) WebActivity.class);
            intent.putExtra("extra_url", com.ximalaya.ting.android.host.manager.login.m.XD());
            SmsLoginFragment.this.startActivity(intent);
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

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.SmsLoginFragment$3, reason: invalid class name */
    class AnonymousClass3 extends com.ximalaya.ting.lite.main.view.d {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SmsLoginFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.SmsLoginFragment$3", "android.view.View", "widget", "", "void"), 85);
        }

        AnonymousClass3(int i, boolean z) {
            super(i, z);
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            Intent intent = new Intent(SmsLoginFragment.this.mContext, (Class<?>) WebActivity.class);
            intent.putExtra("extra_url", com.ximalaya.ting.android.host.manager.login.m.XE());
            SmsLoginFragment.this.startActivity(intent);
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

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        LoginView loginView = this.dvy;
        if (loginView != null) {
            loginView.IJ();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        LoginView loginView = this.dvy;
        if (loginView != null) {
            loginView.onPause();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        LoginView loginView = this.dvy;
        if (loginView != null) {
            loginView.onDestroy();
        }
        new com.ximalaya.ting.android.xmtrace.g.j().nn(11510).bj("oneKeyLogin", Bugly.SDK_IS_DEV).bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, "halfScreen").ath();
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
