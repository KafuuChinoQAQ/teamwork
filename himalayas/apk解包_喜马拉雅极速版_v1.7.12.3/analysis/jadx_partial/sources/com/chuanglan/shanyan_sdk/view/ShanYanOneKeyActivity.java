package com.chuanglan.shanyan_sdk.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chuanglan.shanyan_sdk.c.i;
import com.chuanglan.shanyan_sdk.c.j;
import com.chuanglan.shanyan_sdk.c.k;
import com.chuanglan.shanyan_sdk.c.q;
import com.chuanglan.shanyan_sdk.e.l;
import com.chuanglan.shanyan_sdk.e.r;
import com.chuanglan.shanyan_sdk.e.t;
import com.chuanglan.shanyan_sdk.e.u;
import com.chuanglan.shanyan_sdk.e.v;
import com.chuanglan.shanyan_sdk.e.w;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ShanYanOneKeyActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakReference<ShanYanOneKeyActivity> f2490a;
    private String C;
    private CheckBox aJe;
    private RelativeLayout aJr;
    private com.chuanglan.shanyan_sdk.e.a aKa;
    private RelativeLayout aKb;
    private ImageView aKc;
    private RelativeLayout aKd;
    private ViewGroup aKe;
    private ViewGroup aKf;
    private RelativeLayout aKg;
    private a aKh;
    private Long aKi;
    private Long aKj;
    private Long aKk;
    private Long aKl;
    private Long aKm;
    private ViewGroup aKn;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f2491b;
    private Button c;
    private ImageView d;
    private String e;
    private String f;
    private Context g;
    private TextView j;
    private TextView m;
    private TextView n;
    private RelativeLayout p;
    private boolean q;
    private ArrayList<g> o = null;
    private boolean t = true;

    /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            com.chuanglan.shanyan_sdk.b.aHM = SystemClock.uptimeMillis();
            com.chuanglan.shanyan_sdk.b.z = System.currentTimeMillis();
            if (ShanYanOneKeyActivity.this.aJe.isChecked()) {
                ShanYanOneKeyActivity.this.aKf.setOnClickListener(null);
                ShanYanOneKeyActivity.this.aKf.setVisibility(0);
            } else {
                ShanYanOneKeyActivity.this.aKf.setVisibility(8);
            }
            if (!ShanYanOneKeyActivity.this.t) {
                com.chuanglan.shanyan_sdk.c.c.a(ShanYanOneKeyActivity.this.g, "请勾选协议!");
                return;
            }
            ShanYanOneKeyActivity.this.c.setEnabled(false);
            String str = (String) q.b(ShanYanOneKeyActivity.this.g, "SIMSerial", "");
            String str2 = (String) q.b(ShanYanOneKeyActivity.this.g, "SIMOperator", "");
            if (com.chuanglan.shanyan_sdk.c.f.b(com.chuanglan.shanyan_sdk.c.g.c(ShanYanOneKeyActivity.this.g)) && com.chuanglan.shanyan_sdk.c.g.c(ShanYanOneKeyActivity.this.g).equals(str) && com.chuanglan.shanyan_sdk.c.f.b(com.chuanglan.shanyan_sdk.c.g.d(ShanYanOneKeyActivity.this.g)) && com.chuanglan.shanyan_sdk.c.g.d(ShanYanOneKeyActivity.this.g).equals(str2) && System.currentTimeMillis() < ((Long) q.b(ShanYanOneKeyActivity.this.g, "timeend", 1L)).longValue()) {
                t.wP().a(ShanYanOneKeyActivity.this.e, ShanYanOneKeyActivity.this.f, ShanYanOneKeyActivity.this.q, ShanYanOneKeyActivity.this.aKl.longValue(), ShanYanOneKeyActivity.this.aKm.longValue());
            } else {
                u.wQ().b(4, "CTCC", ShanYanOneKeyActivity.this.aKl.longValue(), ShanYanOneKeyActivity.this.aKm.longValue());
            }
            q.a(ShanYanOneKeyActivity.this.g, "ctcc_number", "");
            q.a(ShanYanOneKeyActivity.this.g, "ctcc_accessCode", "");
            q.a(ShanYanOneKeyActivity.this.g, "ctcc_gwAuth", "");
            q.a(ShanYanOneKeyActivity.this.g, "timeend", 0L);
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$1", "android.view.View", "arg0", "", "void"), 0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            ShanYanOneKeyActivity.this.finish();
            r.wN().a(Advertis.TYPE_VIDEO_AND_DANMU, "点击返回，用户取消免密登录", 3, "", "", SystemClock.uptimeMillis(), ShanYanOneKeyActivity.this.aKl.longValue(), ShanYanOneKeyActivity.this.aKm.longValue());
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$2", "android.view.View", "arg0", "", "void"), 0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            ShanYanOneKeyActivity.this.aJe.performClick();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$3", "android.view.View", "arg0", "", "void"), 0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2492a;

        static {
            ajc$preClinit();
        }

        AnonymousClass5(int i) {
            this.f2492a = i;
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            if (((g) ShanYanOneKeyActivity.this.o.get(anonymousClass5.f2492a)).f2493a) {
                ShanYanOneKeyActivity.this.finish();
            }
            if (((g) ShanYanOneKeyActivity.this.o.get(anonymousClass5.f2492a)).aKr != null) {
                ((g) ShanYanOneKeyActivity.this.o.get(anonymousClass5.f2492a)).aKr.c(ShanYanOneKeyActivity.this.g, view);
            }
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$5", "android.view.View", "arg0", "", "void"), 0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new f(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void a() {
        this.f2491b = (TextView) findViewById(k.az(this).d("tv_per_code"));
        this.c = (Button) findViewById(k.az(this).d("bt_one_key_login"));
        this.d = (ImageView) findViewById(k.az(this).d("shanyan_navigationbar_back"));
        this.aKb = (RelativeLayout) findViewById(k.az(this).d("shanyan_navigationbar_include"));
        this.j = (TextView) findViewById(k.az(this).d("shanyan_navigationbar_title"));
        this.aKc = (ImageView) findViewById(k.az(this).d("sysdk_log_image"));
        this.aKd = (RelativeLayout) findViewById(k.az(this).d("shanyan_navigationbar_back_root"));
        this.m = (TextView) findViewById(k.az(this).d("sysdk_identify_tv"));
        this.n = (TextView) findViewById(k.az(this).d("shanyan_privacy_text"));
        this.aJe = (CheckBox) findViewById(k.az(this).d("shanyan_privacy_checkbox"));
        this.aKg = (RelativeLayout) findViewById(k.az(this).d("shanyan_privacy_checkbox_rootlayout"));
        this.aKe = (ViewGroup) findViewById(k.az(this).d("shanyan_privacy_include"));
        this.aJr = (RelativeLayout) findViewById(k.az(this).d("sysdk_ctcc_login_layout"));
        this.aKh = (a) findViewById(k.az(this).d("sysdk_video_view"));
        if (this.aKa.vK() != null) {
            this.aJr.setBackground(this.aKa.vK());
        } else if (this.aKa.vL() != null) {
            i.vG().g(getResources().openRawResource(this.g.getResources().getIdentifier(this.aKa.vL(), "drawable", this.g.getPackageName()))).a(this.aJr);
        } else {
            this.aJr.setBackgroundResource(this.g.getResources().getIdentifier("authbackground_image", "drawable", this.g.getPackageName()));
        }
        this.f2491b.setText(this.C);
        this.c.setEnabled(true);
        this.c.setOnClickListener(new AnonymousClass1());
        this.aKd.setOnClickListener(new AnonymousClass2());
        this.aKg.setOnClickListener(new AnonymousClass3());
        this.aJe.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity.4
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("<Unknown>", AnonymousClass4.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onCheckedChanged", "com.chuanglan.shanyan_sdk.view.ShanYanOneKeyActivity$4", "android.widget.CompoundButton:boolean", "arg0:arg1", "", "void"), 0);
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                CheckBox checkBox;
                Resources resources;
                String str;
                CheckBox checkBox2;
                Drawable drawableWd;
                PluginAgent.aspectOf().onCheckedChanged(org.a.b.b.b.a(ajc$tjp_0, this, this, compoundButton, org.a.b.a.b.gJ(z)));
                if (z) {
                    ShanYanOneKeyActivity.this.t = true;
                    if (ShanYanOneKeyActivity.this.aKa.we() != null) {
                        checkBox2 = ShanYanOneKeyActivity.this.aJe;
                        drawableWd = ShanYanOneKeyActivity.this.aKa.we();
                        checkBox2.setBackground(drawableWd);
                    } else {
                        checkBox = ShanYanOneKeyActivity.this.aJe;
                        resources = ShanYanOneKeyActivity.this.g.getResources();
                        str = "umcsdk_check_image";
                        checkBox.setBackgroundResource(resources.getIdentifier(str, "drawable", ShanYanOneKeyActivity.this.g.getPackageName()));
                    }
                }
                ShanYanOneKeyActivity.this.t = false;
                if (ShanYanOneKeyActivity.this.aKa.wd() != null) {
                    checkBox2 = ShanYanOneKeyActivity.this.aJe;
                    drawableWd = ShanYanOneKeyActivity.this.aKa.wd();
                    checkBox2.setBackground(drawableWd);
                } else {
                    checkBox = ShanYanOneKeyActivity.this.aJe;
                    resources = ShanYanOneKeyActivity.this.g.getResources();
                    str = "umcsdk_uncheck_image";
                    checkBox.setBackgroundResource(resources.getIdentifier(str, "drawable", ShanYanOneKeyActivity.this.g.getPackageName()));
                }
            }
        });
    }

    private void b() {
        CheckBox checkBox;
        Resources resources;
        String str;
        CheckBox checkBox2;
        Drawable drawableWd;
        RelativeLayout relativeLayout;
        if (this.aKa.vM() != null) {
            this.aKh = new a(this.g);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            w.a(this.aKh, this.g, this.aKa.vM());
            this.aJr.addView(this.aKh, 0, layoutParams);
        }
        this.aKb.setBackgroundColor(this.aKa.getNavColor());
        if (this.aKa.isAuthNavTransparent()) {
            this.aKb.getBackground().setAlpha(0);
        }
        if (this.aKa.vJ()) {
            this.aKb.setVisibility(8);
        } else {
            this.aKb.setVisibility(0);
        }
        this.j.setText(this.aKa.getNavText());
        this.j.setTextColor(this.aKa.getNavTextColor());
        this.j.setTextSize(this.aKa.getNavTextSize());
        if (this.aKa.vI() != null) {
            this.d.setImageDrawable(this.aKa.vI());
        }
        if (this.aKa.wg() != null) {
            this.aKc.setImageDrawable(this.aKa.wg());
        }
        w.b(this.g, this.aKc, this.aKa.vV(), this.aKa.getLogoOffsetY(), this.aKa.vU(), this.aKa.getLogoWidth(), this.aKa.getLogoHeight());
        if (this.aKa.isLogoHidden()) {
            this.aKc.setVisibility(8);
        } else {
            this.aKc.setVisibility(0);
        }
        if (this.aKa.vW()) {
            this.aKd.setVisibility(8);
        } else {
            this.aKd.setVisibility(0);
            w.a(this.g, this.aKd, this.aKa.vO(), this.aKa.vP(), this.aKa.vQ(), this.aKa.vN(), this.aKa.vR(), this.d);
        }
        this.f2491b.setTextColor(this.aKa.getNumberColor());
        this.f2491b.setTextSize(this.aKa.getNumberSize());
        w.b(this.g, this.f2491b, this.aKa.vZ(), this.aKa.getNumFieldOffsetY(), this.aKa.vY(), this.aKa.vT(), this.aKa.vS());
        this.c.setText(this.aKa.getLogBtnText());
        this.c.setTextColor(this.aKa.getLogBtnTextColor());
        this.c.setTextSize(this.aKa.getLogBtnTextSize());
        if (this.aKa.wc() != null) {
            this.c.setBackground(this.aKa.wc());
        }
        this.t = this.aKa.isPrivacyState();
        if (this.aKa.wf()) {
            this.aKg.setVisibility(8);
        } else {
            this.aKg.setVisibility(0);
        }
        w.a(this.g, this.aKg, this.aKa.wr(), this.aKa.wu(), this.aKa.ws(), this.aKa.wt());
        w.a(this.g, this.aJe, this.aKa.wp(), this.aKa.wq());
        if (this.t) {
            this.aJe.setChecked(true);
            if (this.aKa.we() != null) {
                checkBox2 = this.aJe;
                drawableWd = this.aKa.we();
                checkBox2.setBackground(drawableWd);
            } else {
                checkBox = this.aJe;
                resources = this.g.getResources();
                str = "umcsdk_check_image";
                checkBox.setBackgroundResource(resources.getIdentifier(str, "drawable", this.g.getPackageName()));
            }
        } else {
            this.aJe.setChecked(false);
            if (this.aKa.wd() != null) {
                checkBox2 = this.aJe;
                drawableWd = this.aKa.wd();
                checkBox2.setBackground(drawableWd);
            } else {
                checkBox = this.aJe;
                resources = this.g.getResources();
                str = "umcsdk_uncheck_image";
                checkBox.setBackgroundResource(resources.getIdentifier(str, "drawable", this.g.getPackageName()));
            }
        }
        w.a(this.g, this.c, this.aKa.wb(), this.aKa.getLogBtnOffsetY(), this.aKa.wa(), this.aKa.getLogBtnWidth(), this.aKa.getLogBtnHeight());
        this.m.setTextColor(this.aKa.getSloganTextColor());
        this.m.setTextSize(this.aKa.getSloganTextSize());
        w.a(this.g, this.m, this.aKa.wE(), this.aKa.getSloganOffsetY(), this.aKa.wD());
        if (this.aKa.wF()) {
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
        }
        if (this.o == null) {
            this.o = new ArrayList<>();
        }
        if (this.aKa.wH() != null) {
            this.o.clear();
            this.o.addAll(this.aKa.wH());
            for (int i = 0; i < this.o.size(); i++) {
                if (this.o.get(i).f2494b) {
                    if (this.o.get(i).aKq.getParent() != null) {
                        this.aKb.removeView(this.o.get(i).aKq);
                    }
                    relativeLayout = this.aKb;
                } else {
                    if (this.o.get(i).aKq.getParent() != null) {
                        this.p.removeView(this.o.get(i).aKq);
                    }
                    relativeLayout = this.p;
                }
                relativeLayout.addView(this.o.get(i).aKq);
                this.o.get(i).aKq.setOnClickListener(new AnonymousClass5(i));
            }
        }
        if (this.aKa.wI() == null) {
            this.aKf = (ViewGroup) findViewById(k.az(this).d("shanyan_onkeylogin_loading"));
            return;
        }
        this.aKf = (ViewGroup) this.aKa.wI();
        this.aKf.bringToFront();
        this.p.addView(this.aKf);
        this.aKf.setVisibility(8);
    }

    private void c() {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT < 21) {
            if (Build.VERSION.SDK_INT >= 19) {
                window.addFlags(67108864);
            }
        } else {
            window.clearFlags(201326592);
            window.getDecorView().setSystemUiVisibility(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            if (Build.VERSION.SDK_INT >= 23) {
                window.getDecorView().setSystemUiVisibility(9216);
            }
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            try {
                this.aKn = (ViewGroup) getWindow().getDecorView();
                this.g = getApplicationContext();
                com.chuanglan.shanyan_sdk.b.J = true;
                c();
                this.C = getIntent().getStringExtra("number");
                this.e = getIntent().getStringExtra("accessCode");
                this.f = getIntent().getStringExtra("gwAuth");
                this.q = getIntent().getBooleanExtra("isFinish", true);
                this.aKi = Long.valueOf(getIntent().getLongExtra("time", SystemClock.uptimeMillis()));
                this.aKj = Long.valueOf(getIntent().getLongExtra("stepTime", SystemClock.uptimeMillis()));
                this.aKk = Long.valueOf(getIntent().getLongExtra("beginTime", System.currentTimeMillis()));
                q.a(this.g, "authPageFlag", 0L);
                j.b("ProcessLogger", "授权页拉起成功===code=1000");
                com.chuanglan.shanyan_sdk.b.aHN = System.currentTimeMillis();
                com.chuanglan.shanyan_sdk.b.C = SystemClock.uptimeMillis();
                this.aKl = Long.valueOf(SystemClock.uptimeMillis());
                this.aKm = Long.valueOf(System.currentTimeMillis());
                com.chuanglan.shanyan_sdk.a.vB().b(1000, 3, Event.VALUE_TYPE_SOURCE_MODULE, "1", "授权页拉起成功", this.aKm + "", SystemClock.uptimeMillis() - this.aKi.longValue(), SystemClock.uptimeMillis() - this.aKj.longValue(), "1000", "授权页拉起成功", false, false);
                f2490a = new WeakReference<>(this);
                this.aKa = v.aB(this.g).wR();
                if (this.aKa.vX()) {
                    w.a(this, this.aKa.ww(), this.aKa.wA(), this.aKa.wy(), this.aKa.wx(), this.aKa.wz());
                }
                if (this.aKa.isFullScreen()) {
                    w.a(this);
                }
                setContentView(k.az(this).bb("sysdk_activity_onekey_login"));
                this.p = (RelativeLayout) findViewById(k.az(this).d("sysdk_login_boby"));
                a();
                b();
                this.n.setTextSize(this.aKa.getPrivacyTextSize());
                l.a(this.g, this.n, "天翼服务及隐私协议", this.aKa.getClauseName(), this.aKa.getClauseNameTwo(), this.aKa.wB(), "https://e.189.cn/sdk/agreement/detail.do?hidetop=true", this.aKa.getClauseUrl(), this.aKa.getClauseUrlTwo(), this.aKa.wC(), this.aKa.getClauseColor(), this.aKa.getClauseBaseColor(), this.aKe, this.aKa.getPrivacyOffsetY(), this.aKa.wn(), this.aKa.wo(), "CTCC");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                r.wN().a(1014, "ShanYanOneKeyActivity.onCreate()" + e.toString(), 3, "", e.toString(), this.aKi.longValue(), this.aKj.longValue(), this.aKk.longValue());
            }
        }
        finish();
        com.chuanglan.shanyan_sdk.b.aHP.set(true);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        try {
            if (this.aJr != null) {
                this.aJr.removeAllViews();
                this.aJr = null;
            }
            if (this.o != null) {
                this.o.clear();
                this.o = null;
            }
            if (this.aKb != null) {
                this.aKb.removeAllViews();
                this.aKb = null;
            }
            if (this.p != null) {
                this.p.removeAllViews();
                this.p = null;
            }
            if (this.aKh != null) {
                this.aKh.setOnCompletionListener(null);
                this.aKh.setOnPreparedListener(null);
                this.aKh.setOnErrorListener(null);
                this.aKh = null;
            }
            if (this.c != null) {
                this.c.setOnClickListener(null);
                this.c = null;
            }
            if (this.aJe != null) {
                this.aJe.setOnCheckedChangeListener(null);
                this.aJe.setOnClickListener(null);
                this.aJe = null;
            }
            if (this.aKd != null) {
                this.aKd.setOnClickListener(null);
                this.aKd.removeAllViews();
                this.aKd = null;
            }
            if (this.aKg != null) {
                this.aKg.setOnClickListener(null);
                this.aKg.removeAllViews();
                this.aKg = null;
            }
            if (this.aKn != null) {
                this.aKn.removeAllViews();
                this.aKn = null;
            }
            if (this.aKa.wH() != null) {
                this.aKa.wH().clear();
            }
            if (this.aKb != null) {
                this.aKb.removeAllViews();
                this.aKb = null;
            }
            if (this.aKe != null) {
                this.aKe.removeAllViews();
                this.aKe = null;
            }
            if (this.aKf != null) {
                this.aKf.removeAllViews();
                this.aKf = null;
            }
            this.f2491b = null;
            this.d = null;
            this.j = null;
            this.aKc = null;
            this.m = null;
            this.n = null;
            this.p = null;
            i.vG().b();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i, keyEvent);
        }
        finish();
        r.wN().a(Advertis.TYPE_VIDEO_AND_DANMU, "点击返回，用户取消免密登录", 4, "", "", SystemClock.uptimeMillis(), this.aKl.longValue(), this.aKm.longValue());
        return true;
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        if (this.aKh == null || this.aKa.vM() == null) {
            return;
        }
        w.a(this.aKh, this.g, this.aKa.vM());
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        a aVar = this.aKh;
        if (aVar != null) {
            aVar.stopPlayback();
        }
    }
}
