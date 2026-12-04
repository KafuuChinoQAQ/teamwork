package com.cmic.sso.sdk.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.cmic.sso.sdk.AuthThemeConfig;
import com.cmic.sso.sdk.auth.AuthnHelper;
import com.cmic.sso.sdk.utils.c;
import com.cmic.sso.sdk.utils.g;
import com.cmic.sso.sdk.utils.h;
import com.cmic.sso.sdk.utils.l;
import com.cmic.sso.sdk.utils.o;
import com.cmic.sso.sdk.utils.p;
import com.cmic.sso.sdk.utils.q;
import com.cmic.sso.sdk.utils.w;
import com.cmic.sso.sdk.utils.y;
import com.cmic.sso.sdk.widget.LoadingImageView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.a.b.b.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OAuthActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f2663a = "OAuthActivity";
    private static a q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EditText f2664b;
    private EditText c;
    private RelativeLayout d;
    private TextView e;
    private LoadingImageView f;
    private TextView g;
    private Bundle h;
    private String k;
    private Context s;
    private AuthThemeConfig v;
    private String i = "";
    private String j = "";
    private String l = "未知错误";
    private int m = 0;
    private boolean n = false;
    private boolean o = false;
    private int p = 0;
    private JSONObject r = new JSONObject();
    private long t = 0;
    private boolean u = false;

    /* JADX INFO: renamed from: com.cmic.sso.sdk.activity.OAuthActivity$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.cmic.sso.sdk.activity.OAuthActivity$1$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass1.onClick_aroundBody0((AnonymousClass1) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        AnonymousClass1() {
        }

        private static void ajc$preClinit() {
            b bVar = new b("<Unknown>", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmic.sso.sdk.activity.OAuthActivity$1", "android.view.View", "arg0", "", "void"), 0);
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            c.a("SMSPageReturn");
            OAuthActivity.this.t();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.cmic.sso.sdk.activity.OAuthActivity$6, reason: invalid class name */
    class AnonymousClass6 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.cmic.sso.sdk.activity.OAuthActivity$6$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass6.onClick_aroundBody0((AnonymousClass6) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        AnonymousClass6() {
        }

        private static void ajc$preClinit() {
            b bVar = new b("<Unknown>", AnonymousClass6.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmic.sso.sdk.activity.OAuthActivity$6", "android.view.View", "arg0", "", "void"), 0);
        }

        static final void onClick_aroundBody0(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
            c.a("SMSClick");
            OAuthActivity.this.u();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.cmic.sso.sdk.activity.OAuthActivity$7, reason: invalid class name */
    class AnonymousClass7 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.cmic.sso.sdk.activity.OAuthActivity$7$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass7.onClick_aroundBody0((AnonymousClass7) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        AnonymousClass7() {
        }

        private static void ajc$preClinit() {
            b bVar = new b("<Unknown>", AnonymousClass7.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.cmic.sso.sdk.activity.OAuthActivity$7", "android.view.View", "arg0", "", "void"), 0);
        }

        static final void onClick_aroundBody0(AnonymousClass7 anonymousClass7, View view, org.a.a.a aVar) {
            OAuthActivity.this.x();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        WeakReference<OAuthActivity> f2677a;

        a(OAuthActivity oAuthActivity) {
            this.f2677a = new WeakReference<>(oAuthActivity);
        }

        private void a(Message message) {
            try {
                OAuthActivity oAuthActivity = this.f2677a.get();
                if (oAuthActivity != null) {
                    int i = message.what;
                    if (i == 14) {
                        oAuthActivity.q();
                    } else if (i != 42) {
                        switch (i) {
                            case 1:
                                oAuthActivity.n();
                                break;
                            case 2:
                                oAuthActivity.j();
                                break;
                            case 3:
                                oAuthActivity.l();
                                break;
                            default:
                                switch (i) {
                                    case 6:
                                        oAuthActivity.r();
                                        break;
                                    case 7:
                                        oAuthActivity.o();
                                        break;
                                    case 8:
                                        oAuthActivity.p();
                                        break;
                                    case 9:
                                        oAuthActivity.l = "请求超时";
                                        oAuthActivity.n = false;
                                        OAuthActivity.q.sendEmptyMessage(1);
                                        break;
                                    default:
                                        switch (i) {
                                            case 11:
                                                oAuthActivity.y();
                                                break;
                                            case 12:
                                                oAuthActivity.z();
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                    } else {
                        oAuthActivity.k();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                a(message);
            } catch (Exception e) {
                com.cmic.sso.sdk.c.a.f2734a.add(e);
                e.printStackTrace();
            }
        }
    }

    private void A() {
        this.f2664b.setText(this.i);
        this.c.setText(this.j);
        if (TextUtils.isEmpty(this.i) || TextUtils.isEmpty(this.j)) {
            this.d.setEnabled(false);
        }
        this.d.setOnClickListener(new AnonymousClass6());
        this.g.setOnClickListener(new AnonymousClass7());
        this.f2664b.addTextChangedListener(new TextWatcher() { // from class: com.cmic.sso.sdk.activity.OAuthActivity.8
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                OAuthActivity oAuthActivity = OAuthActivity.this;
                oAuthActivity.j = oAuthActivity.c.getText().toString().trim();
                OAuthActivity.this.d.setEnabled(!TextUtils.isEmpty(OAuthActivity.this.j) && OAuthActivity.this.j.length() == 6 && !TextUtils.isEmpty(charSequence.toString().trim()) && charSequence.toString().trim().length() == 11);
                OAuthActivity.this.g.setEnabled(charSequence.toString().trim().length() == 11 && OAuthActivity.this.m <= 0);
            }
        });
        this.c.addTextChangedListener(new TextWatcher() { // from class: com.cmic.sso.sdk.activity.OAuthActivity.9
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                OAuthActivity oAuthActivity = OAuthActivity.this;
                oAuthActivity.i = oAuthActivity.f2664b.getText().toString().trim();
                OAuthActivity.this.d.setEnabled(!TextUtils.isEmpty(OAuthActivity.this.i) && OAuthActivity.this.i.length() == 11 && !TextUtils.isEmpty(charSequence.toString().trim()) && charSequence.toString().trim().length() == 6);
            }
        });
        a(this.n);
        this.j = this.c.getText().toString().trim();
        if (TextUtils.isEmpty(this.i) || TextUtils.isEmpty(this.j) || this.j.length() != 6) {
            return;
        }
        this.d.setEnabled(true);
    }

    private int a(int i) {
        try {
            return (int) ((i * i().getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            return 0;
        }
    }

    private void a(boolean z) {
        boolean z2;
        TextView textView;
        try {
            if (z) {
                this.f.b();
                z2 = false;
                this.d.setClickable(false);
                this.f2664b.setEnabled(false);
                this.c.setEnabled(false);
                textView = this.g;
            } else {
                this.f.c();
                z2 = true;
                this.d.setClickable(true);
                this.f2664b.setEnabled(true);
                this.c.setEnabled(true);
                textView = this.g;
            }
            textView.setClickable(z2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private ViewGroup b() {
        LinearLayout linearLayout = new LinearLayout(i());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (TextUtils.isEmpty(AuthnHelper.getInstance(i()).getAuthThemeConfig().getSmsBGImgPath())) {
            linearLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        } else {
            linearLayout.setBackgroundResource(o.a(i(), AuthnHelper.getInstance(i()).getAuthThemeConfig().getSmsBGImgPath()));
        }
        RelativeLayout relativeLayoutA = y.a(i(), 69905, 139810, AuthnHelper.getInstance(i()).getAuthThemeConfig().getSmsNavText(), new AnonymousClass1());
        linearLayout.addView(relativeLayoutA, new LinearLayout.LayoutParams(-1, a(50)));
        if (AuthnHelper.getInstance(this.s).getAuthThemeConfig().getSmsNavTransparent()) {
            relativeLayoutA.getBackground().setAlpha(0);
        }
        linearLayout.addView(e(), new LinearLayout.LayoutParams(-1, -1));
        return linearLayout;
    }

    private void c() {
        this.s = this;
        q = new a(this);
        this.h = getIntent().getExtras();
        if (this.h == null) {
            this.h = new Bundle();
        }
        if (!this.h.getBoolean("isLoginSwitch", false)) {
            c.a("SMSIn");
        }
        h.a().a(new h.b() { // from class: com.cmic.sso.sdk.activity.OAuthActivity.2
            @Override // com.cmic.sso.sdk.utils.h.b
            public void a() {
                c.a("SMSPageOut");
                OAuthActivity.this.t();
            }
        });
    }

    private ViewGroup d() {
        this.d = new RelativeLayout(i());
        this.d.setBackgroundColor(-16711936);
        this.d.setMinimumWidth(a(280));
        this.d.setClickable(true);
        try {
            this.d.setBackgroundResource(o.a(i(), AuthnHelper.getInstance(i()).getAuthThemeConfig().getSmsLogBtnImgPath()));
        } catch (Exception e) {
            e.printStackTrace();
            this.d.setBackgroundResource(o.a(i(), "umcsdk_login_btn_bg"));
        }
        TextView textView = new TextView(i());
        textView.setText(AuthnHelper.getInstance(this).getAuthThemeConfig().getSmsLogBtnText());
        try {
            textView.setTextColor(AuthnHelper.getInstance(this).getAuthThemeConfig().getSmsLogBtnTextColor());
        } catch (Exception e2) {
            e2.printStackTrace();
            textView.setTextColor(-1);
        }
        textView.setTextSize(2, 15.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        this.d.addView(textView, layoutParams);
        this.f = new LoadingImageView(i());
        this.f.setBackgroundResource(o.a(i(), "umcsdk_load_dot_white"));
        this.f.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(11, -1);
        layoutParams2.rightMargin = a(12);
        this.d.addView(this.f, layoutParams2);
        return this.d;
    }

    private ViewGroup e() {
        LinearLayout linearLayout = new LinearLayout(i());
        linearLayout.setOrientation(1);
        f();
        View viewG = g();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, a(36));
        layoutParams.leftMargin = a(47);
        layoutParams.rightMargin = a(47);
        layoutParams.topMargin = a(37);
        linearLayout.addView(viewG, layoutParams);
        View viewH = h();
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a(36));
        layoutParams2.leftMargin = a(47);
        layoutParams2.rightMargin = a(47);
        layoutParams2.topMargin = a(22);
        linearLayout.addView(viewH, layoutParams2);
        TextView textView = new TextView(i());
        textView.setText("中国移动提供认证服务");
        textView.setTextSize(2, this.v.getSloganTextSize());
        try {
            textView.setTextColor(AuthnHelper.getInstance(this).getAuthThemeConfig().getSmsSloganTextColor());
        } catch (Exception unused) {
            textView.setTextColor(-6710887);
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 1;
        layoutParams3.topMargin = a(51);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        View viewD = d();
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, a(36));
        layoutParams4.topMargin = a(11);
        layoutParams4.bottomMargin = a(TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR);
        layoutParams4.leftMargin = a(46);
        layoutParams4.rightMargin = a(46);
        linearLayout.addView(viewD, layoutParams4);
        return linearLayout;
    }

    private void f() {
        this.e = new TextView(i());
        this.e.setGravity(17);
        this.e.setTextColor(-1);
        this.e.setTextSize(2, 14.0f);
        this.e.setPadding(y.a(i(), 16.0f), 0, y.a(i(), 16.0f), 0);
        this.e.setBackgroundResource(o.a(i(), "umcsdk_toast_bg"));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        this.e.setLayoutParams(layoutParams);
    }

    private ViewGroup g() {
        LinearLayout linearLayout = new LinearLayout(i());
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundResource(o.a(i(), "umcsdk_shape_input"));
        this.f2664b = new EditText(i());
        this.f2664b.setHint("请输入手机号");
        this.f2664b.setBackgroundColor(0);
        this.f2664b.setCompoundDrawablePadding(y.a(i(), 10.0f));
        this.f2664b.setHintTextColor(-6710887);
        this.f2664b.setTextColor(-13421773);
        this.f2664b.setInputType(3);
        this.f2664b.setTextSize(2, 11.0f);
        this.f2664b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(11)});
        this.f2664b.setPadding(y.a(i(), 16.0f), 0, 5, 0);
        this.f2664b.setGravity(16);
        linearLayout.addView(this.f2664b, new LinearLayout.LayoutParams(-1, y.a(i(), 44.0f)));
        return linearLayout;
    }

    private ViewGroup h() {
        RelativeLayout relativeLayout = new RelativeLayout(i());
        relativeLayout.setBackgroundResource(o.a(i(), "umcsdk_shape_input"));
        relativeLayout.setVerticalGravity(16);
        this.c = new EditText(i());
        this.c.setBackgroundColor(0);
        this.c.setHint("请输入短信验证码");
        this.c.setCompoundDrawablePadding(y.a(i(), 10.0f));
        this.c.setHintTextColor(-6710887);
        this.c.setTextColor(-13421773);
        this.c.setInputType(2);
        this.c.setTextSize(2, 11.0f);
        this.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        this.c.setPadding(y.a(i(), 16.0f), 0, 5, 0);
        this.c.setGravity(16);
        this.g = new TextView(i());
        try {
            this.g.setTextColor(AuthnHelper.getInstance(i()).getAuthThemeConfig().getSmsCodeBtnTextColor());
        } catch (Exception e) {
            e.printStackTrace();
            this.g.setTextColor(-1);
        }
        this.g.setTextSize(2, 11.0f);
        this.g.setEnabled(false);
        int iA = y.a(i(), 5.0f);
        int iA2 = y.a(i(), 16.0f);
        this.g.setPadding(iA2, iA, iA2, iA);
        this.g.setText("获取验证码");
        try {
            this.g.setBackgroundResource(o.a(i(), AuthnHelper.getInstance(i()).getAuthThemeConfig().getSmsCodeImgPath()));
        } catch (Exception e2) {
            e2.printStackTrace();
            this.g.setBackgroundResource(o.a(i(), "umcsdk_get_smscode_btn_bg"));
        }
        this.g.setGravity(16);
        relativeLayout.addView(this.c, new RelativeLayout.LayoutParams(-1, y.a(i(), 35.0f)));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, y.a(i(), 36.0f));
        layoutParams.addRule(11);
        relativeLayout.addView(this.g, layoutParams);
        return relativeLayout;
    }

    private Context i() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        try {
            this.m--;
            if (this.m > 0) {
                this.g.setText(String.format(Locale.getDefault(), "重新获取(%d)", Integer.valueOf(this.m)));
                q.sendEmptyMessageDelayed(2, 1000L);
            } else {
                this.g.setText("获取验证码");
                if (!this.n && this.f2664b.getText().toString().trim().length() == 11) {
                    this.g.setEnabled(true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        try {
            g.a(f2663a, "showException " + this.l);
            if (TextUtils.isEmpty(this.l)) {
                return;
            }
            this.e.setText(this.l);
            Toast toast = new Toast(i());
            toast.setGravity(49, 0, y.a(i(), 400.0f));
            toast.setDuration(0);
            toast.setView(this.e);
            toast.show();
            q.removeMessages(3);
            q.sendEmptyMessageDelayed(3, 5000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            this.e.setText("");
            this.l = "";
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void m() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            this.p++;
            if (this.l.equals("验证码错误，请重新输入")) {
                this.c.setText("");
            }
            if (this.m <= 0) {
                this.g.setText("获取验证码");
                if (this.f2664b.getText().toString().trim().length() == 11) {
                    this.g.setEnabled(true);
                }
                q.removeCallbacksAndMessages(null);
            } else {
                this.g.setEnabled(false);
                q.removeMessages(9);
            }
            a(this.n);
            k();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        try {
            this.p = 0;
            a(false);
            q.removeCallbacksAndMessages(null);
            q.sendEmptyMessageDelayed(8, 500L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        try {
            String strOptString = this.r.optString("resultCode");
            String strOptString2 = this.r.optString("resultString");
            this.h.putString("loginMethod", "sms");
            if (this.h == null) {
                return;
            }
            if ("200020".equals(strOptString)) {
                this.h.putString("authtype", "2");
                AuthnHelper.getInstance(this).callBackResult(strOptString, strOptString2, this.h, this.r, null);
                m();
            } else {
                AuthnHelper.getInstance(this).callBackResult(strOptString, strOptString2, this.h, this.r, null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        try {
            Toast.makeText(this.s, "请返回后重试", 1).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        try {
            this.o = true;
            this.p = 0;
            g.a(f2663a, "获取验证码成功");
            this.l = "获取验证码成功";
            q.removeMessages(3);
            q.sendEmptyMessageDelayed(3, 5000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        try {
            this.m = 0;
            this.n = false;
            q.sendEmptyMessage(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        this.r = new JSONObject();
        try {
            this.r.put("resultCode", "200020");
            this.r.put("resultString", "用户取消登录");
        } catch (Exception e) {
            e.printStackTrace();
        }
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        try {
            if (!this.o) {
                this.l = "请先发送短信验证码";
                q.sendEmptyMessage(1);
                return;
            }
            if (this.p >= 3) {
                this.l = "请重新获取验证码";
                q.sendEmptyMessage(1);
                return;
            }
            if (this.u) {
                q.sendEmptyMessage(14);
                a(false);
                return;
            }
            this.i = this.f2664b.getText().toString().trim();
            this.j = this.c.getText().toString().trim();
            this.n = true;
            a(true);
            q.removeMessages(9);
            q.sendEmptyMessageDelayed(9, 10000L);
            com.cmic.sso.sdk.a.b.a().a(this, l.a(this, "android.permission.READ_PHONE_STATE"));
            v();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void v() {
        try {
            g.a(f2663a, "createKsByCondition beging.....");
            this.h.putString("authtype", "2");
            this.h.putString("account", this.i);
            this.h.putString("passwd", this.j);
            this.h.putString("imei", p.a(i()).c());
            this.h.putString("imsi", p.a(i()).a());
            w.a(new w.a() { // from class: com.cmic.sso.sdk.activity.OAuthActivity.3
                @Override // com.cmic.sso.sdk.utils.w.a
                protected void a() throws Throwable {
                    com.cmic.sso.sdk.auth.a.a(OAuthActivity.this).b(OAuthActivity.this.h, new com.cmic.sso.sdk.auth.b() { // from class: com.cmic.sso.sdk.activity.OAuthActivity.3.1
                        @Override // com.cmic.sso.sdk.auth.b
                        public void a(String str, String str2, Bundle bundle, JSONObject jSONObject) {
                            a aVar;
                            if (OAuthActivity.this.n) {
                                OAuthActivity.this.n = false;
                                int i = 1;
                                if ("103000".equals(str)) {
                                    c.a("SMSVerifySuccess");
                                    OAuthActivity.this.k = jSONObject.optString("token");
                                    OAuthActivity.this.r = jSONObject;
                                    OAuthActivity.this.h.putString("token", OAuthActivity.this.k);
                                    OAuthActivity.this.u = true;
                                    aVar = OAuthActivity.q;
                                    i = 7;
                                } else {
                                    c.a("SMSVerifyFailed");
                                    OAuthActivity.this.l = jSONObject.optString("resultCode") + " " + jSONObject.optString("desc");
                                    aVar = OAuthActivity.q;
                                }
                                aVar.sendEmptyMessage(i);
                            }
                        }
                    });
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void w() {
        g.a(f2663a, "getSmsCode ");
        q.a("sendsmstimes", System.currentTimeMillis());
        this.i = this.f2664b.getText().toString().trim();
        if (TextUtils.isEmpty(this.i) || this.i.length() < 11) {
            g.a(f2663a, "mMobileNumber is " + this.i);
            this.l = "请输入正确的手机号码！";
            k();
            return;
        }
        this.h.putString("phonenumber", this.i);
        this.h.putString("authtype", "2");
        this.g.setEnabled(false);
        this.m = 60;
        this.g.setText(String.format(Locale.getDefault(), "重新获取(%d)", Integer.valueOf(this.m)));
        q.sendEmptyMessageDelayed(2, 0L);
        w.a(new w.a(i(), this.h) { // from class: com.cmic.sso.sdk.activity.OAuthActivity.4
            @Override // com.cmic.sso.sdk.utils.w.a
            protected void a() {
                com.cmic.sso.sdk.b.b.c cVar = new com.cmic.sso.sdk.b.b.c(OAuthActivity.this.getApplicationContext());
                OAuthActivity oAuthActivity = OAuthActivity.this;
                cVar.b(oAuthActivity, oAuthActivity.h, new com.cmic.sso.sdk.b.b.b() { // from class: com.cmic.sso.sdk.activity.OAuthActivity.4.1
                    @Override // com.cmic.sso.sdk.b.b.b
                    public void a(String str, String str2, JSONObject jSONObject) {
                        OAuthActivity oAuthActivity2;
                        String str3;
                        String string = OAuthActivity.this.h.getString("interfacecode", "");
                        OAuthActivity.this.h.putString("interfacecode", string + str + ";");
                        long jCurrentTimeMillis = System.currentTimeMillis() - q.b("sendsmstimes", 0L);
                        q.a("tokenbetweentimes", jCurrentTimeMillis);
                        String string2 = OAuthActivity.this.h.getString("interfaceelasped", "");
                        OAuthActivity.this.h.putString("interfaceelasped", string2 + jCurrentTimeMillis + ";");
                        if ("103000".equals(str)) {
                            c.a("getSMSCodeSuccess");
                            q.a("randomnum", jSONObject.optString("randomnum"));
                            OAuthActivity.q.sendEmptyMessage(6);
                            return;
                        }
                        c.a("getSMSCodeFailed");
                        g.a(OAuthActivity.f2663a, jSONObject.toString());
                        if ("103125".equals(str)) {
                            oAuthActivity2 = OAuthActivity.this;
                            str3 = "请输入正确的手机号码";
                        } else if ("103901".equals(str)) {
                            oAuthActivity2 = OAuthActivity.this;
                            str3 = "短信验证码下发次数已达上限";
                        } else {
                            oAuthActivity2 = OAuthActivity.this;
                            str3 = "发送短信验证码失败" + str2;
                        }
                        oAuthActivity2.l = str3;
                        OAuthActivity.this.s();
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        try {
            if (q.b("validated", false)) {
                w();
            } else {
                w.a(new w.a() { // from class: com.cmic.sso.sdk.activity.OAuthActivity.5
                    @Override // com.cmic.sso.sdk.utils.w.a
                    protected void a() throws Throwable {
                        com.cmic.sso.sdk.auth.a.a(OAuthActivity.this).b("2", OAuthActivity.this.h, new com.cmic.sso.sdk.auth.b() { // from class: com.cmic.sso.sdk.activity.OAuthActivity.5.1
                            @Override // com.cmic.sso.sdk.auth.b
                            public void a(String str, String str2, Bundle bundle, JSONObject jSONObject) {
                                a aVar;
                                int i;
                                if ("103000".equals(str)) {
                                    aVar = OAuthActivity.q;
                                    i = 11;
                                } else {
                                    g.a(OAuthActivity.f2663a, jSONObject.toString());
                                    OAuthActivity.this.l = str2;
                                    if (TextUtils.isEmpty(OAuthActivity.this.l)) {
                                        OAuthActivity.this.l = "未知错误";
                                    }
                                    aVar = OAuthActivity.q;
                                    i = 12;
                                }
                                aVar.sendEmptyMessage(i);
                            }
                        });
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        try {
            q.a("validated", true);
            w();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z() {
        try {
            q.a("validated", false);
            q.sendEmptyMessage(42);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            this.v = AuthnHelper.getInstance(this.s).getAuthThemeConfig();
            this.t = System.currentTimeMillis();
            if (Build.VERSION.SDK_INT >= 21) {
                getWindow().addFlags(67108864);
                getWindow().addFlags(134217728);
                if (this.v.getStatusBarColor() != 0) {
                    getWindow().addFlags(Integer.MIN_VALUE);
                    getWindow().clearFlags(67108864);
                    getWindow().setStatusBarColor(this.v.getStatusBarColor());
                    getWindow().setNavigationBarColor(this.v.getStatusBarColor());
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (this.v.isLightColor()) {
                    getWindow().getDecorView().setSystemUiVisibility(8192);
                } else {
                    getWindow().getDecorView().setSystemUiVisibility(0);
                }
            }
            c();
            ViewGroup viewGroupB = b();
            setContentView(viewGroupB);
            viewGroupB.setFitsSystemWindows(true);
            viewGroupB.setClipToPadding(true);
            A();
        } catch (Exception e) {
            try {
                e.printStackTrace();
                com.cmic.sso.sdk.c.a.f2734a.add(e);
                this.r.put("resultCode", "200025");
                this.r.put("resultString", "发生未知错误");
                p();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            c.a("timeOnSMSPage", (System.currentTimeMillis() - this.t) + "");
            c.a(i(), this.h);
            c.a();
            h.a().e();
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return true;
        }
        try {
            c.a("SMSPageReturn");
            t();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }
}
