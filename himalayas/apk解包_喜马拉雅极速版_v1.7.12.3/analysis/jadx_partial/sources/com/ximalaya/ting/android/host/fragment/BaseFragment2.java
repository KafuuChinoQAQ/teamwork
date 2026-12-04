package com.ximalaya.ting.android.host.fragment;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.fragment.ManageFragment;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseFragment2 extends BaseActivityLikeFragment {
    private int bGA;
    private int bGB;
    private String bGC;
    private String bGD;
    private String bGE;
    private Object[] bGF;
    private com.ximalaya.ting.android.host.b.g bGG;
    private boolean bGH;
    private boolean bGI;
    private e bGJ;
    protected com.ximalaya.ting.android.host.b.f bGu;
    protected boolean bGv;
    protected SparseArray<String> bGw;
    protected com.ximalaya.ting.android.host.util.e.f bGx;
    protected int bGy;
    private TextView bGz;

    protected boolean LN() {
        return true;
    }

    protected boolean LO() {
        return false;
    }

    protected boolean Ni() {
        return true;
    }

    protected boolean Nj() {
        return true;
    }

    protected boolean Nk() {
        return false;
    }

    protected boolean Nl() {
        return false;
    }

    public BaseFragment2 No() {
        return this;
    }

    protected boolean Np() {
        return false;
    }

    protected boolean Nq() {
        return false;
    }

    protected boolean Nr() {
        return true;
    }

    protected void Nu() {
    }

    protected void Nv() {
    }

    protected void Nw() {
    }

    protected void a(com.ximalaya.ting.android.host.util.e.f fVar) {
    }

    public Animation.AnimationListener b(int i, boolean z, int i2) {
        return null;
    }

    protected void dc(View view) {
    }

    protected void dd(View view) {
    }

    public BaseFragment2() {
        this.bGv = true;
        this.bGw = new SparseArray<>();
        this.bGy = 0;
        this.bGA = com.ximalaya.ting.android.host.a.d.host_bg_rect_stroke_0d000000_radius_4;
        this.bGB = com.ximalaya.ting.android.host.a.d.host_no_content;
        this.bGC = "暂无内容";
        this.bGD = "";
        this.bGE = "去看看";
    }

    public BaseFragment2(boolean z, SlideView.a aVar) {
        super(z, aVar);
        this.bGv = true;
        this.bGw = new SparseArray<>();
        this.bGy = 0;
        this.bGA = com.ximalaya.ting.android.host.a.d.host_bg_rect_stroke_0d000000_radius_4;
        this.bGB = com.ximalaya.ting.android.host.a.d.host_no_content;
        this.bGC = "暂无内容";
        this.bGD = "";
        this.bGE = "去看看";
    }

    public BaseFragment2(boolean z, int i, SlideView.a aVar) {
        super(z, i, aVar);
        this.bGv = true;
        this.bGw = new SparseArray<>();
        this.bGy = 0;
        this.bGA = com.ximalaya.ting.android.host.a.d.host_bg_rect_stroke_0d000000_radius_4;
        this.bGB = com.ximalaya.ting.android.host.a.d.host_no_content;
        this.bGC = "暂无内容";
        this.bGD = "";
        this.bGE = "去看看";
    }

    public BaseFragment2(boolean z, int i, SlideView.a aVar, int i2) {
        super(z, i, aVar, i2);
        this.bGv = true;
        this.bGw = new SparseArray<>();
        this.bGy = 0;
        this.bGA = com.ximalaya.ting.android.host.a.d.host_bg_rect_stroke_0d000000_radius_4;
        this.bGB = com.ximalaya.ting.android.host.a.d.host_no_content;
        this.bGC = "暂无内容";
        this.bGD = "";
        this.bGE = "去看看";
    }

    public BaseFragment2(boolean z, int i, SlideView.a aVar, boolean z2) {
        super(z, i, aVar, z2);
        this.bGv = true;
        this.bGw = new SparseArray<>();
        this.bGy = 0;
        this.bGA = com.ximalaya.ting.android.host.a.d.host_bg_rect_stroke_0d000000_radius_4;
        this.bGB = com.ximalaya.ting.android.host.a.d.host_no_content;
        this.bGC = "暂无内容";
        this.bGD = "";
        this.bGE = "去看看";
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        boolean z;
        super.IJ();
        if (this.bGy != 0) {
            com.ximalaya.ting.android.host.manager.p.a.e(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.BaseFragment2.1
                @Override // java.lang.Runnable
                public void run() {
                    CrashReport.setUserSceneTag(BaseFragment2.this.mContext, BaseFragment2.this.bGy);
                }
            }, 0L);
        }
        if (this.bGv) {
            Ny();
            Nx();
        }
        Fragment fragmentFc = this;
        do {
            fragmentFc = fragmentFc.fc();
            z = fragmentFc instanceof ManageFragment;
            if (z) {
                break;
            }
        } while (fragmentFc != null);
        if ((eY() instanceof MainActivity) && ((z || ((MainActivity) eY()).Mo().Jf() > 0) && !Nn())) {
            if (Ni()) {
                Mq();
            } else {
                Mr();
            }
        }
        if (eY() instanceof MainActivity) {
            ((MainActivity) eY()).ds(Nj());
        }
        a(new com.ximalaya.ting.android.framework.a.a() { // from class: com.ximalaya.ting.android.host.fragment.BaseFragment2.4
            @Override // com.ximalaya.ting.android.framework.a.a
            public void onReady() {
                if (BaseFragment2.this.Nm()) {
                    return;
                }
                if (BaseFragment2.this.LO()) {
                    com.ximalaya.ting.android.framework.c.m.b(BaseFragment2.this.getWindow(), true);
                    return;
                }
                com.ximalaya.ting.android.framework.c.m.b(BaseFragment2.this.getWindow(), false);
                if (BaseFragment2.this.LN()) {
                    com.ximalaya.ting.android.framework.c.m.c(BaseFragment2.this.getWindow(), true);
                } else {
                    com.ximalaya.ting.android.framework.c.m.c(BaseFragment2.this.getWindow(), false);
                }
            }
        });
        com.ximalaya.ting.android.host.manager.c.a.SS();
        com.ximalaya.ting.android.host.c.j.Re().cQ(this.mActivity);
        if (com.ximalaya.ting.android.host.manager.login.f.ceZ) {
            com.ximalaya.ting.android.host.manager.login.f.dK(this.mActivity);
        }
        e eVar = this.bGJ;
        if (eVar != null) {
            eVar.J(this);
        }
    }

    protected boolean Nm() {
        return Nl() || this.bGH;
    }

    private boolean Nn() {
        return Nl() || ((eY() instanceof MainActivity) && this != ((MainActivity) eY()).Mn());
    }

    public void du(boolean z) {
        this.bGH = z;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (this.bGI) {
            return;
        }
        super.onHiddenChanged(z);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        com.ximalaya.ting.android.host.b.g gVar = this.bGG;
        if (gVar != null) {
            gVar.reset();
        }
        e eVar = this.bGJ;
        if (eVar != null) {
            eVar.K(this);
        }
        super.onPause();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        com.ximalaya.ting.android.host.b.g gVar;
        super.setUserVisibleHint(z);
        e eVar = this.bGJ;
        if (eVar != null) {
            eVar.q(this, z);
        }
        if (z || (gVar = this.bGG) == null) {
            return;
        }
        gVar.reset();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View wI() {
        try {
            return View.inflate(eY(), com.ximalaya.ting.android.host.a.f.host_view_progress, null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IR() {
        TextView textView;
        View viewInflate = null;
        try {
            viewInflate = View.inflate(eY(), Np() ? com.ximalaya.ting.android.host.a.f.host_no_net_layout_on_dark_bg : com.ximalaya.ting.android.host.a.f.host_no_net_layout, null);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (viewInflate != null && (textView = (TextView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.btn_no_net)) != null) {
            textView.setVisibility(0);
            textView.setOnClickListener(new AnonymousClass5());
            AutoTraceHelper.d(textView, "");
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.BaseFragment2$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseFragment2.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.BaseFragment2$3", "android.view.View", "v", "", "void"), 294);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            BaseFragment2.this.a(BaseFragment.a.LOADING);
            BaseFragment2.this.loadData();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.android.host.fragment.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    protected void gf(String str) {
        if (str != null) {
            this.bGC = str;
        }
    }

    protected void gg(String str) {
        if (str != null) {
            this.bGD = str;
        }
    }

    public void jQ(int i) {
        if (i > 0) {
            this.bGB = i;
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected View IS() {
        boolean zNq = Nq();
        View viewInflate = View.inflate(eY(), com.ximalaya.ting.android.host.a.f.host_no_content_layout, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.image_no_content);
        if (Nr()) {
            imageView.setImageResource(this.bGB);
        }
        TextView textView = (TextView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.tv_no_content_title);
        if (!TextUtils.isEmpty(this.bGC)) {
            textView.setText(this.bGC);
        } else {
            textView.setVisibility(8);
        }
        dd(textView);
        TextView textView2 = (TextView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.tv_no_content_subtitle);
        if (!TextUtils.isEmpty(this.bGD)) {
            textView2.setText(this.bGD);
        } else {
            textView2.setVisibility(8);
        }
        if (zNq) {
            TextView textView3 = (TextView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.btn_no_content);
            textView3.setVisibility(0);
            textView3.setText(this.bGE);
            textView3.setOnClickListener(new AnonymousClass6());
            AutoTraceHelper.d(textView3, "");
            com.ximalaya.ting.android.host.util.e.b.setBackgroundDrawable(textView3, android.support.v4.content.a.k(this.mActivity, this.bGA));
        } else {
            imageView.setOnClickListener(new AnonymousClass7());
            AutoTraceHelper.d(imageView, "");
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.BaseFragment2$6, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass6 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseFragment2.java", AnonymousClass6.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.BaseFragment2$4", "android.view.View", "v", "", "void"), 424);
        }

        AnonymousClass6() {
        }

        static final void a(AnonymousClass6 anonymousClass6, View view, org.a.a.a aVar) {
            BaseFragment2.this.dc(view);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.android.host.fragment.b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.BaseFragment2$7, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass7 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseFragment2.java", AnonymousClass7.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.BaseFragment2$5", "android.view.View", "v", "", "void"), 435);
        }

        AnonymousClass7() {
        }

        static final void a(AnonymousClass7 anonymousClass7, View view, org.a.a.a aVar) {
            BaseFragment2.this.dc(view);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (this.mActivity instanceof com.ximalaya.ting.android.host.b.g) {
            this.bGG = (com.ximalaya.ting.android.host.b.g) this.mActivity;
        }
        SparseArray<String> sparseArray = this.bGw;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        View viewFindViewById = findViewById(com.ximalaya.ting.android.host.a.e.title_tv);
        if (viewFindViewById != null) {
            this.bGz = (TextView) viewFindViewById;
        }
        setSlideListener(new SlideView.b() { // from class: com.ximalaya.ting.android.host.fragment.BaseFragment2.8
            @Override // com.ximalaya.ting.android.framework.view.SlideView.b
            public void KZ() {
            }

            @Override // com.ximalaya.ting.android.framework.view.SlideView.b
            public void KY() {
                BaseFragment2.this.j(false, true);
            }

            @Override // com.ximalaya.ting.android.framework.view.SlideView.b
            public void La() {
                BaseFragment2.this.k(false, true);
            }
        });
        Nt();
        super.onActivityCreated(bundle);
        setOnFinishListener(new b(IM()));
    }

    public int Ns() {
        return com.ximalaya.ting.android.host.a.e.title_bar;
    }

    private void Nt() {
        ViewGroup viewGroup = (ViewGroup) findViewById(Ns());
        if (viewGroup == null || viewGroup.getChildCount() > 0) {
            return;
        }
        this.bGx = new com.ximalaya.ting.android.host.util.e.f(this.mActivity).u(viewGroup).a(com.ximalaya.ting.android.host.util.e.f.a.agi(), (View.OnClickListener) null).a(com.ximalaya.ting.android.host.util.e.f.a.agj(), new AnonymousClass9()).agg();
        AutoTraceHelper.d(this.bGx.jX("back"), "");
        a(this.bGx);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.BaseFragment2$9, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass9 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseFragment2.java", AnonymousClass9.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.BaseFragment2$7", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS);
        }

        AnonymousClass9() {
        }

        static final void a(AnonymousClass9 anonymousClass9, View view, org.a.a.a aVar) {
            BaseFragment2.this.ID();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.support.v4.app.Fragment
    public final Animation a(int i, final boolean z, int i2) {
        this.brP = true;
        this.brO = z && i2 > 0;
        this.brN = this.brO;
        if (i2 <= 0) {
            if (z && !isHidden()) {
                k(Nk(), false);
            }
            if (this.brM != null) {
                Iterator<com.ximalaya.ting.android.framework.a.a> it = this.brM.iterator();
                while (it.hasNext()) {
                    it.next().onReady();
                }
                dv(z);
            }
            this.brN = false;
            return super.a(i, z, i2);
        }
        if (eY() != null && i2 > 0) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(eY(), i2);
            if (z) {
                animationLoadAnimation.setAnimationListener(new a(new Animation.AnimationListener() { // from class: com.ximalaya.ting.android.host.fragment.BaseFragment2.10
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        BaseFragment2.this.brN = true;
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        if (BaseFragment2.this.IX()) {
                            BaseFragment2.this.brN = false;
                            if (!this.isHidden()) {
                                BaseFragment2 baseFragment2 = BaseFragment2.this;
                                baseFragment2.k(baseFragment2.Nk(), false);
                            }
                            if (BaseFragment2.this.brM != null) {
                                Iterator it2 = BaseFragment2.this.brM.iterator();
                                while (it2.hasNext()) {
                                    ((com.ximalaya.ting.android.framework.a.a) it2.next()).onReady();
                                }
                                BaseFragment2.this.dv(z);
                            }
                        }
                    }
                }, b(i, z, i2)));
            } else {
                animationLoadAnimation.setAnimationListener(new a(new Animation.AnimationListener() { // from class: com.ximalaya.ting.android.host.fragment.BaseFragment2.11
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        if (this.isHidden() && BaseFragment2.this.IX()) {
                            BaseFragment2 baseFragment2 = BaseFragment2.this;
                            baseFragment2.j(baseFragment2.Nk(), false);
                        }
                    }
                }, b(i, z, i2)));
            }
            return animationLoadAnimation;
        }
        return super.a(i, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dv(boolean z) {
        this.brM.clear();
    }

    public void setTitle(String str) {
        View viewAge;
        TextView textView = this.bGz;
        if (textView != null && str != null) {
            textView.setText(str);
        }
        com.ximalaya.ting.android.host.util.e.f fVar = this.bGx;
        if (fVar == null || (viewAge = fVar.age()) == null || !(viewAge instanceof TextView)) {
            return;
        }
        ((TextView) viewAge).setText(str);
    }

    public void setTitle(int i) {
        View viewAge;
        TextView textView = this.bGz;
        if (textView != null && i != 0) {
            textView.setText(jm(i));
        }
        com.ximalaya.ting.android.host.util.e.f fVar = this.bGx;
        if (fVar == null || (viewAge = fVar.age()) == null || !(viewAge instanceof TextView)) {
            return;
        }
        ((TextView) viewAge).setText(jm(i));
    }

    public void K(View view, int i) {
        p(view, 0, i);
    }

    public void p(View view, int i, int i2) {
        FragmentActivity fragmentActivityEY = eY();
        if (fragmentActivityEY == null || fragmentActivityEY.isFinishing() || !(fragmentActivityEY instanceof MainActivity)) {
            return;
        }
        ((MainActivity) fragmentActivityEY).p(view, i, i2);
    }

    public Fragment a(Class<?> cls, Bundle bundle) {
        return a(cls, bundle, (View) null);
    }

    public Fragment a(Class<?> cls, Bundle bundle, View view) {
        return a(cls, bundle, view, 0, 0);
    }

    public Fragment a(Class<?> cls, Bundle bundle, View view, int i, int i2) {
        FragmentActivity fragmentActivityEY = eY();
        if (fragmentActivityEY == null || fragmentActivityEY.isFinishing() || !(fragmentActivityEY instanceof MainActivity)) {
            return null;
        }
        return ((MainActivity) fragmentActivityEY).a(cls, bundle, view, i, i2);
    }

    public void a(final Fragment fragment, final View view, final int i, final int i2) {
        final FragmentActivity fragmentActivityEY = eY();
        if (fragmentActivityEY == null || fragmentActivityEY.isFinishing()) {
            return;
        }
        fragmentActivityEY.runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.BaseFragment2.2
            @Override // java.lang.Runnable
            public void run() {
                int i3;
                Activity activity = fragmentActivityEY;
                if (!(activity instanceof MainActivity)) {
                    android.support.v4.app.o oVarFK = BaseFragment2.this.eZ().fK();
                    int i4 = i;
                    if (i4 == 0 || (i3 = i2) == 0) {
                        oVarFK.g(com.ximalaya.ting.android.host.a.C0195a.framework_slide_in_right, com.ximalaya.ting.android.host.a.C0195a.framework_slide_out_right, com.ximalaya.ting.android.host.a.C0195a.framework_slide_in_right, com.ximalaya.ting.android.host.a.C0195a.framework_slide_out_right);
                    } else {
                        oVarFK.g(i4, i3, i4, i3);
                    }
                    oVarFK.a(R.id.content, fragment);
                    oVarFK.X(null);
                    oVarFK.commitAllowingStateLoss();
                    return;
                }
                MainActivity mainActivity = (MainActivity) activity;
                View view2 = view;
                if (view2 != null) {
                    mainActivity.a(fragment, view2);
                } else {
                    mainActivity.d(fragment, i, i2);
                }
            }
        });
    }

    public void d(Fragment fragment, int i, int i2) {
        a(fragment, (View) null, i, i2);
    }

    public void F(Fragment fragment) {
        a(fragment, (View) null, 0, 0);
    }

    public void a(Fragment fragment, View view) {
        a(fragment, view, 0, 0);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void a(BaseFragment.a aVar) {
        super.a(aVar);
        switch (aVar) {
            case NETWOEKERROR:
                Nv();
                break;
            case NOCONTENT:
                Nv();
                break;
            case OK:
                Nu();
                break;
            case LOADING:
                Nw();
                break;
        }
    }

    public void Mr() {
        if (eY() == null || !(eY() instanceof MainActivity)) {
            return;
        }
        ((MainActivity) eY()).Mr();
    }

    public void Mq() {
        if (eY() == null || !(eY() instanceof MainActivity)) {
            return;
        }
        ((MainActivity) eY()).Mq();
    }

    public void a(com.ximalaya.ting.android.host.b.f fVar) {
        this.bGu = fVar;
    }

    public void Ms() {
        if (eY() == null || !(eY() instanceof MainActivity)) {
            return;
        }
        ((MainActivity) eY()).Ms();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        com.ximalaya.ting.android.host.manager.p.a.bm(this);
        super.onDestroy();
        com.ximalaya.ting.android.host.util.e.f fVar = this.bGx;
        if (fVar != null) {
            fVar.release();
        }
        com.ximalaya.ting.android.host.b.f fVar2 = this.bGu;
        if (fVar2 != null) {
            fVar2.a(getClass(), this.bse, this.bGF);
            this.bGF = null;
            this.bGu = null;
        }
        IL();
        IO();
        this.bGu = null;
    }

    public void j(boolean z, boolean z2) {
        if (eY() == null || !(eY() instanceof MainActivity)) {
            return;
        }
        ((MainActivity) eY()).j(z, z2);
    }

    public void k(boolean z, boolean z2) {
        if (eY() == null || !(eY() instanceof MainActivity)) {
            return;
        }
        ((MainActivity) eY()).k(z, z2);
    }

    public void h(Object... objArr) {
        this.bGF = objArr;
    }

    protected void Nx() {
        this.bGw.put(0, com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmSource());
        this.bGw.put(1, com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmMedium());
        this.bGw.put(2, com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmTerm());
        this.bGw.put(3, com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmRecTrack());
        this.bGw.put(4, com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXMRecSrc());
        this.bGw.put(5, com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmItem());
        this.bGw.put(6, com.ximalaya.ting.android.host.xdcs.a.a.getInstance().getXmCategoryId());
    }

    protected void Ny() {
        if (this.bGw.size() > 0) {
            com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmContent(this.bGw.get(0), this.bGw.get(1), this.bGw.get(2), this.bGw.get(3), this.bGw.get(4), this.bGw.get(5), this.bGw.get(6));
        }
    }

    public void a(Map<String, Integer> map, IMainFunctionAction.b bVar) {
        if (bVar == null) {
            return;
        }
        if (eY() instanceof IMainFunctionAction.d) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(eY(), (IMainFunctionAction.d) eY(), map, bVar);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                bVar.v(map);
                return;
            }
        }
        com.ximalaya.ting.android.xmutil.d.e("BaseFragment2", "activity没有实现ISetRequestPermissionCallBack 不能检查权限");
    }

    public com.ximalaya.ting.android.host.b.g Nz() {
        return this.bGG;
    }

    protected void j(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.ximalaya.ting.android.host.manager.p.a.b(this, runnable);
    }

    protected void b(Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        com.ximalaya.ting.android.host.manager.p.a.a(this, runnable, j);
    }

    protected void removeCallbacks(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        com.ximalaya.ting.android.host.manager.p.a.removeCallbacks(runnable);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class a implements Animation.AnimationListener {
        private Animation.AnimationListener bGS;
        private Animation.AnimationListener bGT;

        public a(Animation.AnimationListener animationListener, Animation.AnimationListener animationListener2) {
            this.bGS = animationListener;
            this.bGT = animationListener2;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (BaseFragment2.this.IX()) {
                Animation.AnimationListener animationListener = this.bGT;
                if (animationListener != null) {
                    animationListener.onAnimationStart(animation);
                }
                Animation.AnimationListener animationListener2 = this.bGS;
                if (animationListener2 != null) {
                    animationListener2.onAnimationStart(animation);
                }
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            if (BaseFragment2.this.IX()) {
                Animation.AnimationListener animationListener = this.bGT;
                if (animationListener != null) {
                    animationListener.onAnimationEnd(animation);
                }
                Animation.AnimationListener animationListener2 = this.bGS;
                if (animationListener2 != null) {
                    animationListener2.onAnimationEnd(animation);
                }
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            if (BaseFragment2.this.IX()) {
                Animation.AnimationListener animationListener = this.bGT;
                if (animationListener != null) {
                    animationListener.onAnimationRepeat(animation);
                }
                Animation.AnimationListener animationListener2 = this.bGS;
                if (animationListener2 != null) {
                    animationListener2.onAnimationRepeat(animation);
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class b implements SlideView.a {
        private SlideView.a bGU;

        public b(SlideView.a aVar) {
            this.bGU = aVar;
        }

        @Override // com.ximalaya.ting.android.framework.view.SlideView.a
        public boolean IF() {
            BaseFragment2.this.j(false, false);
            SlideView.a aVar = this.bGU;
            if (aVar != null) {
                return aVar.IF();
            }
            return false;
        }
    }

    public void a(e eVar) {
        this.bGJ = eVar;
    }
}
