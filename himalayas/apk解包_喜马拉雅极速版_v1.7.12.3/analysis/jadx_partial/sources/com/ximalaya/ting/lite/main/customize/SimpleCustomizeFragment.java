package com.ximalaya.ting.lite.main.customize;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.g.g;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.framework.view.image.RoundImageView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.model.v.d;
import com.ximalaya.ting.android.host.util.e.f;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleCustomizeFragment extends BaseFragment2 implements View.OnClickListener {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private int dkV;
    private TextView dkW;
    private Button dkX;
    private RoundImageView dkY;
    private RoundImageView dkZ;
    private com.ximalaya.ting.lite.main.customize.ageselector.a dla;
    private View dlb;
    private View dlc;
    private d dld;
    private boolean dle;
    private RoundImageView dlf;
    private int dlg;
    private int dlh;
    private int dli;
    private int[] dlj;
    private TextView dlk;
    private TextView dll;
    private int dlm;
    private int dln;
    private int dlo;
    private int dlp;
    private int dlq;
    private View dlr;
    private boolean dls;
    private View dlt;
    private View dlu;
    private ViewGroup dlv;
    private boolean dlw;
    private boolean dlx;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("SimpleCustomizeFragment.java", SimpleCustomizeFragment.class);
        ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment", "android.view.View", "v", "", "void"), 340);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
    }

    public SimpleCustomizeFragment() {
        super(false, null);
        this.dkV = 1;
        this.dld = new d();
        this.dle = false;
        this.dlq = com.ximalaya.ting.android.framework.g.b.cn(this.mContext);
        this.dlw = false;
        this.dlx = false;
    }

    public static SimpleCustomizeFragment r(boolean z, boolean z2) {
        SimpleCustomizeFragment simpleCustomizeFragment = new SimpleCustomizeFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("allow_back", z);
        bundle.putBoolean("can_skip", z2);
        simpleCustomizeFragment.setArguments(bundle);
        return simpleCustomizeFragment;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return getClass() != null ? getClass().getSimpleName() : "";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.dlw = arguments.getBoolean("allow_back", false);
            this.dlx = arguments.getBoolean("can_skip", false);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected void a(f fVar) throws Exception {
        super.a(fVar);
        if (this.dlw) {
            fVar.agd().setVisibility(0);
        } else {
            fVar.agd().setVisibility(4);
        }
        com.ximalaya.ting.android.host.util.e.b.setBackgroundDrawable(fVar.agc(), null);
        fVar.agd().setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.d(fVar.agd(), "");
        if (this.dlx) {
            f.a aVar = new f.a("skip", 1, 0, 0, com.ximalaya.ting.android.a.a.c.main_color_999999, TextView.class);
            aVar.jZ("跳过");
            aVar.lb(14);
            fVar.a(aVar, new AnonymousClass2());
        }
        fVar.update();
        View viewJX = fVar.jX("skip");
        if (viewJX != null) {
            viewJX.setPadding(0, 0, com.ximalaya.ting.android.framework.g.b.d(eY(), 7.0f), 0);
            AutoTraceHelper.a(viewJX, "default", "");
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SimpleCustomizeFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment$1", "android.view.View", "v", "", "void"), 137);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (SimpleCustomizeFragment.this.dkV == 2) {
                SimpleCustomizeFragment.this.avZ();
            } else if (SimpleCustomizeFragment.this.dlw) {
                SimpleCustomizeFragment.this.ID();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("SimpleCustomizeFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment$2", "android.view.View", "v", "", "void"), 158);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            SimpleCustomizeFragment.this.dle = true;
            SimpleCustomizeFragment.this.ID();
            SimpleCustomizeFragment.this.awf();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.dkW = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_customize_subtitle);
        this.dlr = findViewById(com.ximalaya.ting.android.a.a.f.main_button_container);
        this.dkX = (Button) findViewById(com.ximalaya.ting.android.a.a.f.main_btn_complete);
        this.dkX.setOnClickListener(this);
        this.dlr.setVisibility(4);
        AutoTraceHelper.d(this.dkX, this.dld);
        this.dlc = findViewById(com.ximalaya.ting.android.a.a.f.main_layout_age);
        this.dla = (com.ximalaya.ting.lite.main.customize.ageselector.a) findViewById(com.ximalaya.ting.android.a.a.f.main_age_selector);
        this.dla.setOnValueChangeListener(new com.ximalaya.ting.lite.main.customize.ageselector.a.InterfaceC0306a() { // from class: com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment.3
            @Override // com.ximalaya.ting.lite.main.customize.ageselector.a.InterfaceC0306a
            public void np(String str) {
                SimpleCustomizeFragment.this.dld.ageRange = str;
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("年龄选择页").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId(str).setId("7742").statIting("pageClick");
                SimpleCustomizeFragment.this.awg();
                SimpleCustomizeFragment.this.awb();
            }
        });
        this.dlf = (RoundImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_selected_gender);
        this.dlk = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_male);
        this.dll = (TextView) findViewById(com.ximalaya.ting.android.a.a.f.main_tv_female);
        this.dlb = findViewById(com.ximalaya.ting.android.a.a.f.main_layout_gender);
        this.dlv = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_rg_choose_sex);
        this.dlt = findViewById(com.ximalaya.ting.android.a.a.f.main_rb_handsome);
        this.dlu = findViewById(com.ximalaya.ting.android.a.a.f.main_rb_beauty);
        this.dkY = (RoundImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_male);
        this.dkZ = (RoundImageView) findViewById(com.ximalaya.ting.android.a.a.f.main_iv_female);
        this.dlt.setOnClickListener(this);
        this.dlu.setOnClickListener(this);
        AutoTraceHelper.d(this.dlt, "男");
        AutoTraceHelper.d(this.dlu, "女");
        AutoTraceHelper.a(this.dlv, this.dlt, this.dlu);
        awd();
        awe();
        if (getView() != null) {
            getView().postDelayed(new Runnable() { // from class: com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    SimpleCustomizeFragment.this.dlj = new int[2];
                    SimpleCustomizeFragment.this.dlf.getLocationInWindow(SimpleCustomizeFragment.this.dlj);
                    ViewGroup.LayoutParams layoutParams = SimpleCustomizeFragment.this.dlf.getLayoutParams();
                    SimpleCustomizeFragment.this.dlg = layoutParams.height;
                    SimpleCustomizeFragment.this.dlh = layoutParams.width;
                    SimpleCustomizeFragment simpleCustomizeFragment = SimpleCustomizeFragment.this;
                    simpleCustomizeFragment.dli = com.ximalaya.ting.android.framework.g.b.d(simpleCustomizeFragment.mContext, 100.0f) - com.ximalaya.ting.android.framework.g.b.d(SimpleCustomizeFragment.this.mContext, 8.0f);
                    ViewGroup.LayoutParams layoutParams2 = SimpleCustomizeFragment.this.dkY.getLayoutParams();
                    SimpleCustomizeFragment.this.dlm = layoutParams2.height;
                    SimpleCustomizeFragment.this.dln = layoutParams2.width;
                    SimpleCustomizeFragment simpleCustomizeFragment2 = SimpleCustomizeFragment.this;
                    simpleCustomizeFragment2.dlo = Math.abs(simpleCustomizeFragment2.dlg - SimpleCustomizeFragment.this.dlm);
                    SimpleCustomizeFragment simpleCustomizeFragment3 = SimpleCustomizeFragment.this;
                    simpleCustomizeFragment3.dlp = Math.abs(simpleCustomizeFragment3.dlh - SimpleCustomizeFragment.this.dln);
                    ((View) SimpleCustomizeFragment.this.dla).setTranslationY(SimpleCustomizeFragment.this.dlq);
                    SimpleCustomizeFragment.this.dlc.setVisibility(0);
                }
            }, 200L);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        return com.ximalaya.ting.android.a.a.h.main_fra_simple_customization;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void avZ() {
        RoundImageView roundImageView = this.dkZ;
        if (roundImageView != null) {
            roundImageView.setVisibility(0);
        }
        TextView textView = this.dll;
        if (textView != null) {
            textView.setVisibility(0);
        }
        RoundImageView roundImageView2 = this.dkY;
        if (roundImageView2 != null) {
            roundImageView2.setVisibility(0);
        }
        TextView textView2 = this.dlk;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        RoundImageView roundImageView3 = this.dlf;
        if (roundImageView3 != null) {
            roundImageView3.setVisibility(8);
        }
        ((View) this.dla).setTranslationY(this.dlq);
        this.dkV = 1;
        awd();
        awe();
    }

    private void awa() {
        RoundImageView roundImageView = this.dkZ;
        if (roundImageView != null) {
            roundImageView.setVisibility(8);
        }
        TextView textView = this.dll;
        if (textView != null) {
            textView.setVisibility(8);
        }
        RoundImageView roundImageView2 = this.dkY;
        if (roundImageView2 != null) {
            roundImageView2.setVisibility(8);
        }
        TextView textView2 = this.dlk;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        RoundImageView roundImageView3 = this.dlf;
        if (roundImageView3 != null) {
            roundImageView3.setVisibility(0);
        }
        ((View) this.dla).setTranslationY(0.0f);
        this.dkV = 2;
        awd();
        awe();
    }

    static final void a(SimpleCustomizeFragment simpleCustomizeFragment, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            int id = view.getId();
            if (id == com.ximalaya.ting.android.a.a.f.main_btn_complete) {
                simpleCustomizeFragment.awb();
                simpleCustomizeFragment.awd();
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_rb_handsome) {
                simpleCustomizeFragment.dld.gender = 1;
                simpleCustomizeFragment.dlf.setImageResource(com.ximalaya.ting.android.a.a.e.main_ic_customize_male);
                simpleCustomizeFragment.awa();
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("性别选择页").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("男").setId("7739").statIting("pageClick");
                return;
            }
            if (id == com.ximalaya.ting.android.a.a.f.main_rb_beauty) {
                simpleCustomizeFragment.dld.gender = 2;
                simpleCustomizeFragment.dlf.setImageResource(com.ximalaya.ting.android.a.a.e.main_ic_customize_female);
                simpleCustomizeFragment.awa();
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("性别选择页").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("女").setId("7739").statIting("pageClick");
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awb() {
        if (this.dls) {
            return;
        }
        this.dkX.setEnabled(false);
        a(BaseFragment.a.LOADING);
        this.dls = true;
        com.ximalaya.ting.lite.main.d.a.u(awc(), new com.ximalaya.ting.android.opensdk.b.c<JSONObject>() { // from class: com.ximalaya.ting.lite.main.customize.SimpleCustomizeFragment.5
            @Override // com.ximalaya.ting.android.opensdk.b.c
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public void onSuccess(JSONObject jSONObject) {
                SimpleCustomizeFragment.this.dls = false;
                if (SimpleCustomizeFragment.this.IX()) {
                    SimpleCustomizeFragment.this.a(BaseFragment.a.OK);
                    com.ximalaya.ting.android.host.manager.h.a.Vj().a(SimpleCustomizeFragment.this.dld);
                    if (SimpleCustomizeFragment.this.dlw) {
                        g.fA("修改成功");
                        com.ximalaya.ting.android.host.manager.h.a.Vj().ef(true);
                    }
                    com.ximalaya.ting.android.host.manager.g.St().j("should_refresh_when_resume", true);
                    SimpleCustomizeFragment.this.ID();
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                SimpleCustomizeFragment.this.dls = false;
                if (SimpleCustomizeFragment.this.IX()) {
                    SimpleCustomizeFragment.this.a(BaseFragment.a.OK);
                    SimpleCustomizeFragment.this.dkX.setEnabled(true);
                    g.fz(str);
                }
            }
        });
    }

    private Map<String, String> awc() {
        HashMap map = new HashMap();
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        }
        map.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(this.mContext));
        map.put("gender", this.dld.gender + "");
        map.put("ageRange", this.dld.ageRange);
        map.put("interestedCategories", "[]");
        return map;
    }

    private void awd() {
        switch (this.dkV) {
            case 1:
                this.dlb.setVisibility(0);
                this.dlr.setVisibility(4);
                setTitle("你是？");
                this.dkW.setText("只需两步找你爱听");
                if (this.dlw) {
                    this.bGx.agd().setVisibility(0);
                } else {
                    this.bGx.agd().setVisibility(4);
                }
                this.dlu.setClickable(true);
                this.dlt.setClickable(true);
                break;
            case 2:
                this.dlr.setVisibility(4);
                awg();
                setTitle("你是？");
                this.dkW.setText("和同龄人一起听更有趣");
                this.dlu.setClickable(false);
                this.dlt.setClickable(false);
                this.bGx.agd().setVisibility(0);
                break;
        }
    }

    private void awe() {
        switch (this.dkV) {
            case 1:
                new com.ximalaya.ting.android.host.xdcs.a.b().setItem("性别选择页").setId("7737").statIting("viewItem");
                break;
            case 2:
                new com.ximalaya.ting.android.host.xdcs.a.b().setItem("年龄选择页").setId("7740").statIting("viewItem");
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awf() {
        switch (this.dkV) {
            case 1:
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("性别选择页").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("跳过").setId("7738").statIting("pageClick");
                break;
            case 2:
                new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPage("年龄选择页").setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("跳过").setId("7741").statIting("pageClick");
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void awg() {
        if (this.dld.ageRange != null) {
            this.dkX.setEnabled(true);
            this.dkX.setText("进入喜马拉雅，听到更多精彩");
        } else {
            this.dkX.setEnabled(false);
            this.dkX.setText("上下滑动选择年龄段");
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        if (this.dkV == 2 && !this.dle) {
            this.dle = false;
            avZ();
            return true;
        }
        if (!this.dle && !this.dlw) {
            return true;
        }
        this.dle = false;
        return super.jE();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment
    public void ID() {
        this.dle = true;
        super.ID();
    }
}
