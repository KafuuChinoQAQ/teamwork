package com.ximalaya.ting.lite.main.login;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.bugly.Bugly;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.g.x;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes2.dex */
public class LoginView extends RelativeLayout {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private BaseLoginFragment dvA;
    private FragmentActivity dvB;
    private ViewGroup dvC;
    private EditText dvD;
    private TextView dvE;
    private LinearLayout dvF;
    private ViewGroup dvG;
    private TextView dvH;
    private TextView[] dvI;
    private EditText dvJ;
    private TextView dvK;
    private TextView dvL;
    private com.ximalaya.ting.android.host.util.e dvM;
    private int dvN;
    private boolean dvO;
    private Bundle dvP;
    private g dvQ;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("LoginView.java", LoginView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), TbsListener.ErrorCode.STARTDOWNLOAD_6);
    }

    public void IJ() {
    }

    public LoginView(Context context) {
        super(context);
        this.dvN = 0;
        this.dvO = false;
    }

    public LoginView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dvN = 0;
        this.dvO = false;
    }

    public LoginView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dvN = 0;
        this.dvO = false;
    }

    public void a(BaseLoginFragment baseLoginFragment, Bundle bundle) {
        this.dvA = baseLoginFragment;
        this.dvB = this.dvA.eY();
        this.dvP = bundle;
        initView();
    }

    public void onPause() {
        aut();
    }

    public void onDestroy() {
        axZ();
        aut();
    }

    public boolean jE() {
        if (!IX()) {
            return false;
        }
        if (this.dvN == 1 && this.dvO) {
            aya();
            return true;
        }
        if (this.dvN != 1) {
            return false;
        }
        axU();
        return true;
    }

    static final View a(LoginView loginView, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private void initView() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i = com.ximalaya.ting.android.a.a.h.main_view_login_custom_view;
        addView((View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
        axT();
        axV();
        axU();
    }

    private void axT() {
        this.dvC = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_phone_input);
        this.dvD = (EditText) findViewById(com.ximalaya.ting.android.a.a.f.main_phone_input_et_number);
        this.dvE = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_phone_input_tv_login);
        this.dvF = (LinearLayout) findViewById(com.ximalaya.ting.android.a.a.f.main_phone_input_ll_quick_login);
        this.dvD.addTextChangedListener(new TextWatcher() { // from class: com.ximalaya.ting.lite.main.login.LoginView.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                LoginView.this.dvE.setEnabled(!TextUtils.isEmpty(LoginView.this.dvD.getText().toString()));
            }
        });
        this.dvE.setOnClickListener(new AnonymousClass2());
        this.dvF.setOnClickListener(new AnonymousClass3());
        AutoTraceHelper.a(this.dvE, "default", "");
        AutoTraceHelper.a(this.dvF, "default", "");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.LoginView$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LoginView.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.LoginView$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.UNZIP_IO_ERROR);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                new com.ximalaya.ting.android.xmtrace.g.j().no(11511).bj("currPage", "logIn").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "登录").bj("oneKeyLogin", Bugly.SDK_IS_DEV).bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, com.ximalaya.ting.android.host.manager.login.b.I(LoginView.this.dvP) == 1 ? "fullScreen" : "halfScreen").ath();
                if (com.ximalaya.ting.android.xmutil.f.fN(LoginView.this.getContext())) {
                    String string = LoginView.this.dvD.getText().toString();
                    if (!TextUtils.isEmpty(string)) {
                        if (x.U(LoginView.this.dvA.dvh, string)) {
                            LoginView.this.dvA.a(string, LoginView.this.dvA.dvh, new SoftReference<>(LoginView.this.dvA), new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.login.LoginView.2.1
                                @Override // com.ximalaya.ting.android.framework.a.a
                                public void onReady() {
                                    if (LoginView.this.IX()) {
                                        LoginView.this.axX();
                                    }
                                }
                            });
                            return;
                        } else {
                            LoginView.this.nv("请输入正确的手机号码");
                            return;
                        }
                    }
                    com.ximalaya.ting.android.framework.g.g.fz("手机号为空！");
                    return;
                }
                com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_exeption_toast);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.LoginView$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LoginView.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.LoginView$3", "android.view.View", "v", "", "void"), 252);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                com.ximalaya.ting.android.host.manager.a.c.a(LoginView.this.dvB, com.ximalaya.ting.android.host.manager.login.b.I(LoginView.this.dvP), LoginView.this.dvP);
                if (LoginView.this.dvB == null || (LoginView.this.dvB instanceof MainActivity)) {
                    return;
                }
                LoginView.this.dvB.finish();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axU() {
        this.dvN = 0;
        this.dvC.setVisibility(0);
        this.dvG.setVisibility(8);
        this.dvF.setVisibility(com.ximalaya.ting.android.host.manager.login.f.XB() ? 0 : 8);
        axW();
        axZ();
        this.dvD.setFocusable(true);
        this.dvD.setFocusableInTouchMode(true);
        this.dvD.requestFocus();
        this.dvA.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.login.LoginView.4
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                LoginView.this.dvD.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.login.LoginView.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (LoginView.this.IX()) {
                            LoginView.this.a(LoginView.this.dvD);
                        }
                    }
                }, 200L);
            }
        });
        g gVar = this.dvQ;
        if (gVar != null) {
            gVar.nP(0);
        }
    }

    private void axV() {
        this.dvG = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_layout_sms_input);
        this.dvH = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_sms_input_title);
        this.dvJ = (EditText) findViewById(com.ximalaya.ting.android.a.a.f.main_sms_input_et_number);
        this.dvK = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_sms_input_timer_down);
        this.dvL = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_sms_input_sms_retry);
        this.dvI = new TextView[4];
        this.dvI[0] = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_number_1);
        this.dvI[1] = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_number_2);
        this.dvI[2] = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_number_3);
        this.dvI[3] = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_number_4);
        this.dvJ.setText("");
        this.dvJ.addTextChangedListener(new TextWatcher() { // from class: com.ximalaya.ting.lite.main.login.LoginView.5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            @SuppressLint({"SetTextI18n"})
            public void afterTextChanged(Editable editable) {
                final String string = LoginView.this.dvJ.getText().toString();
                char[] charArray = string.toCharArray();
                for (int i = 0; i < LoginView.this.dvI.length; i++) {
                    if (i > charArray.length - 1) {
                        LoginView.this.dvI[i].setText("");
                    } else {
                        LoginView.this.dvI[i].setText(charArray[i] + "");
                    }
                }
                if (editable.length() == 4) {
                    LoginView.this.dvJ.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.login.LoginView.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (LoginView.this.IX()) {
                                if (com.ximalaya.ting.android.xmutil.f.fN(LoginView.this.getContext())) {
                                    LoginView.this.dvA.bp(LoginView.this.dvD.getText().toString(), string);
                                } else {
                                    com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_exeption_toast);
                                }
                            }
                        }
                    }, 200L);
                }
            }
        });
        this.dvL.setOnClickListener(new AnonymousClass6());
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.login.LoginView$6, reason: invalid class name */
    class AnonymousClass6 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("LoginView.java", AnonymousClass6.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.login.LoginView$6", "android.view.View", "v", "", "void"), 372);
        }

        AnonymousClass6() {
        }

        static final void a(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
            if (q.KC().cV(view)) {
                if (com.ximalaya.ting.android.xmutil.f.fN(LoginView.this.getContext())) {
                    new com.ximalaya.ting.android.xmtrace.g.j().no(11512).bj("currPage", "logIn").bj(com.ximalaya.ting.android.host.xdcs.a.b.ITEM, "重新获取验证码").bj("oneKeyLogin", Bugly.SDK_IS_DEV).bj(com.ximalaya.ting.android.host.xdcs.a.b.SCREEN_TYPE, com.ximalaya.ting.android.host.manager.login.b.I(LoginView.this.dvP) == 1 ? "fullScreen" : "halfScreen").ath();
                    LoginView.this.dvA.a(LoginView.this.dvD.getText().toString(), LoginView.this.dvA.dvh, new SoftReference<>(LoginView.this.dvA), new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.login.LoginView.6.1
                        @Override // com.ximalaya.ting.android.framework.a.a
                        public void onReady() {
                            if (LoginView.this.IX()) {
                                LoginView.this.axX();
                            }
                        }
                    });
                    return;
                }
                com.ximalaya.ting.android.framework.g.g.jt(com.ximalaya.ting.android.a.a.i.main_network_exeption_toast);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void axW() {
        this.dvH.setText("验证码已发送至：");
        this.dvJ.setText("");
        this.dvL.setVisibility(8);
        this.dvK.setVisibility(0);
        this.dvK.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void axX() {
        this.dvN = 1;
        this.dvC.setVisibility(8);
        this.dvG.setVisibility(0);
        axW();
        String string = this.dvD.getText().toString();
        this.dvH.setText("验证码已发送至：" + string);
        axY();
        this.dvJ.setFocusable(true);
        this.dvJ.setFocusableInTouchMode(true);
        this.dvJ.requestFocus();
        this.dvA.a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.lite.main.login.LoginView.7
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                LoginView.this.dvJ.postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.login.LoginView.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (LoginView.this.IX()) {
                            LoginView.this.a(LoginView.this.dvJ);
                        }
                    }
                }, 200L);
            }
        });
        g gVar = this.dvQ;
        if (gVar != null) {
            gVar.nP(1);
        }
    }

    private void axY() {
        if (this.dvM == null) {
            this.dvM = new com.ximalaya.ting.android.host.util.e(60000L, 1000L) { // from class: com.ximalaya.ting.lite.main.login.LoginView.8
                @Override // com.ximalaya.ting.android.host.util.e
                @SuppressLint({"SetTextI18n"})
                public void onTick(long j) {
                    long j2 = j / 1000;
                    if (LoginView.this.dvK != null) {
                        LoginView.this.dvK.setText(j2 + "s 后再次发送");
                    }
                }

                @Override // com.ximalaya.ting.android.host.util.e
                public void onFinish() {
                    LoginView.this.dvO = false;
                    if (LoginView.this.dvK != null) {
                        LoginView.this.dvK.setText("");
                    }
                    if (LoginView.this.dvL != null) {
                        LoginView.this.dvL.setVisibility(0);
                    }
                }
            };
        }
        axZ();
        this.dvO = true;
        this.dvM.Zm();
    }

    private void axZ() {
        com.ximalaya.ting.android.host.util.e eVar = this.dvM;
        if (eVar != null) {
            eVar.cancel();
        }
        this.dvO = false;
    }

    public void nv(String str) {
        FragmentActivity fragmentActivity = this.dvB;
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            new com.ximalaya.ting.android.framework.view.dialog.a(this.dvB).D(str).Lc();
        } else {
            com.ximalaya.ting.android.framework.g.g.fz(str);
        }
    }

    public void aya() {
        new com.ximalaya.ting.android.framework.view.dialog.a(this.dvB).D("验证码短信可能略有延迟，要再等等吗？").fN("再等等").de(false).c("不等了", new com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a() { // from class: com.ximalaya.ting.lite.main.login.LoginView.9
            @Override // com.ximalaya.ting.android.framework.view.dialog.a.InterfaceC0193a
            public void Li() {
                LoginView.this.axU();
            }
        }).Ld();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(EditText editText) {
        InputMethodManager inputMethodManager;
        FragmentActivity fragmentActivity = this.dvB;
        if (fragmentActivity == null || (inputMethodManager = (InputMethodManager) fragmentActivity.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.showSoftInput(editText, 0);
    }

    private void aut() {
        InputMethodManager inputMethodManager;
        FragmentActivity fragmentActivity = this.dvB;
        if (fragmentActivity == null || (inputMethodManager = (InputMethodManager) fragmentActivity.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean IX() {
        BaseLoginFragment baseLoginFragment;
        return (this.dvB == null || (baseLoginFragment = this.dvA) == null || !baseLoginFragment.IX()) ? false : true;
    }

    public void setShowLayoutListener(g gVar) {
        this.dvQ = gVar;
    }
}
