package com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.hybrid.HybridBaseFragment;
import com.ximalaya.ting.android.host.hybrid.HybridFragment;
import com.ximalaya.ting.android.hybridview.f;
import com.ximalaya.ting.android.hybridview.view.CrossFadeIcon;
import com.ximalaya.ting.android.hybridview.view.g;
import com.ximalaya.ting.android.hybridview.view.h;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultFadeTitleView extends LinearLayout implements g {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private CrossFadeIcon bPB;
    private CrossFadeIcon bPC;
    private Drawable bPD;
    private boolean bPE;
    private HashMap<String, com.ximalaya.ting.android.hybridview.view.d> bPF;
    private float bPG;
    private TextView bPm;
    private ViewGroup bPn;
    private LinkedList<com.ximalaya.ting.android.hybridview.view.c> bPr;
    private Context context;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DefaultFadeTitleView.java", DefaultFadeTitleView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 84);
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public ProgressBar getProgressBar() {
        return null;
    }

    public void setContentView(View view) {
    }

    public DefaultFadeTitleView(Context context) {
        super(context);
        this.context = context;
    }

    public DefaultFadeTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
    }

    @TargetApi(11)
    public DefaultFadeTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
    }

    static final View a(DefaultFadeTitleView defaultFadeTitleView, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @TargetApi(11)
    public View a(int i, String str, boolean z, HybridBaseFragment hybridBaseFragment) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        View view = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), this, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), this)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        if (i == f.aC("component_actionbar_for_fade", "layout")) {
            this.bPE = z;
            this.bPB = (CrossFadeIcon) view.findViewById(f.aC("comp_actionbar_fade_back", "id"));
            this.bPB.setOnClickListener(new AnonymousClass1(hybridBaseFragment));
            AutoTraceHelper.d(this.bPB, "");
            this.bPC = (CrossFadeIcon) view.findViewById(f.aC("comp_actionbar_fade_close", "id"));
            this.bPC.setOnClickListener(new AnonymousClass2(hybridBaseFragment));
            AutoTraceHelper.d(this.bPC, "");
            this.bPm = (TextView) view.findViewById(f.aC("comp_actionbar_fade_title", "id"));
            this.bPn = (ViewGroup) view.findViewById(f.aC("comp_fade_actionbar", "id"));
            this.bPn.setOnTouchListener(new View.OnTouchListener() { // from class: com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return true;
                }
            });
            this.bPD = getResources().getDrawable(f.aC("component_title_bg", "drawable"));
            Drawable drawable = this.bPD;
            if (drawable != null) {
                drawable.setAlpha(0);
            }
            if (Build.VERSION.SDK_INT >= 16) {
                setBackground(this.bPD);
            } else {
                setBackgroundDrawable(this.bPD);
            }
            ApplicationInfo applicationInfo = this.context.getApplicationInfo();
            PackageManager packageManager = this.context.getPackageManager();
            TextView textView = this.bPm;
            CharSequence charSequenceLoadLabel = str;
            if (str == null) {
                charSequenceLoadLabel = applicationInfo.loadLabel(packageManager);
            }
            textView.setText(charSequenceLoadLabel);
        }
        return view;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ HybridBaseFragment bPs;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DefaultFadeTitleView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView$1", "android.view.View", "v", "", "void"), 93);
        }

        AnonymousClass1(HybridBaseFragment hybridBaseFragment) {
            this.bPs = hybridBaseFragment;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            HybridBaseFragment hybridBaseFragment = anonymousClass1.bPs;
            if ((hybridBaseFragment == null || !hybridBaseFragment.jE()) && (DefaultFadeTitleView.this.context instanceof Activity)) {
                ((Activity) DefaultFadeTitleView.this.context).onBackPressed();
            }
        }

        @Override // android.view.View.OnClickListener
        @TargetApi(5)
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ HybridBaseFragment bPs;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DefaultFadeTitleView.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView$2", "android.view.View", "v", "", "void"), 106);
        }

        AnonymousClass2(HybridBaseFragment hybridBaseFragment) {
            this.bPs = hybridBaseFragment;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            Object tag = view.getTag();
            if (tag != null && (tag instanceof h.a)) {
                ((h.a) tag).Qh();
                return;
            }
            HybridBaseFragment hybridBaseFragment = anonymousClass2.bPs;
            if (hybridBaseFragment != null) {
                ((HybridFragment) hybridBaseFragment).close();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.view.View
    public void getLocationInWindow(int[] iArr) {
        ViewGroup viewGroup = this.bPn;
        if (viewGroup != null) {
            viewGroup.getLocationInWindow(iArr);
        }
    }

    public void setHomeButtonEnable(boolean z) {
        CrossFadeIcon crossFadeIcon;
        if (this.bPn == null || (crossFadeIcon = this.bPB) == null) {
            return;
        }
        if (z) {
            crossFadeIcon.setClickable(true);
        } else {
            crossFadeIcon.setClickable(false);
        }
    }

    public void setDisplayHomeAsUpEnabled(boolean z) {
        CrossFadeIcon crossFadeIcon;
        if (this.bPn == null || (crossFadeIcon = this.bPB) == null) {
            return;
        }
        if (z) {
            crossFadeIcon.setVisibility(0);
        } else {
            crossFadeIcon.setVisibility(4);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void a(com.ximalaya.ting.android.hybridview.view.c cVar) {
        if (this.bPr == null) {
            this.bPr = new LinkedList<>();
        }
        boolean z = false;
        for (int i = 0; i < this.bPr.size(); i++) {
            if (this.bPr.get(i).cJr.equals(cVar.cJr)) {
                this.bPr.set(i, cVar);
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        this.bPr.addFirst(cVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public com.ximalaya.ting.android.hybridview.view.c gT(String str) {
        if (this.bPr == null) {
            return null;
        }
        for (int i = 0; i < this.bPr.size(); i++) {
            com.ximalaya.ting.android.hybridview.view.c cVar = this.bPr.get(i);
            if (cVar.cJr.equals(str)) {
                return cVar;
            }
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void gU(String str) {
        LinearLayout linearLayout = (LinearLayout) this.bPn.findViewById(f.aC("comp_actionbar_fade_content", "id"));
        LinkedList<com.ximalaya.ting.android.hybridview.view.c> linkedList = this.bPr;
        if (linkedList == null || linearLayout == null) {
            return;
        }
        for (com.ximalaya.ting.android.hybridview.view.c cVar : linkedList) {
            if (str.equals(cVar.cJr)) {
                this.bPr.remove(cVar);
                break;
            }
        }
        View viewFindViewWithTag = linearLayout.findViewWithTag(str);
        if (viewFindViewWithTag != null) {
            linearLayout.removeView(viewFindViewWithTag);
        }
        this.bPF.remove(str);
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void Qj() {
        LinearLayout linearLayout = (LinearLayout) this.bPn.findViewById(f.aC("comp_actionbar_fade_content", "id"));
        LinkedList<com.ximalaya.ting.android.hybridview.view.c> linkedList = this.bPr;
        if (linkedList == null || linearLayout == null) {
            return;
        }
        Iterator<com.ximalaya.ting.android.hybridview.view.c> it = linkedList.iterator();
        while (it.hasNext()) {
            View viewFindViewWithTag = linearLayout.findViewWithTag(it.next().cJr);
            if (viewFindViewWithTag != null) {
                linearLayout.removeView(viewFindViewWithTag);
            }
        }
        this.bPr.clear();
        this.bPr = null;
        View viewFindViewWithTag2 = this.bPn.findViewWithTag("centerContentView");
        if (viewFindViewWithTag2 != null) {
            this.bPn.removeView(viewFindViewWithTag2);
            this.bPm.setVisibility(0);
        }
        HashMap<String, com.ximalaya.ting.android.hybridview.view.d> map = this.bPF;
        if (map != null) {
            map.clear();
            this.bPF = null;
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    @TargetApi(21)
    public void Qk() {
        LinearLayout linearLayout = (LinearLayout) this.bPn.findViewById(f.aC("comp_actionbar_fade_content", "id"));
        LinkedList<com.ximalaya.ting.android.hybridview.view.c> linkedList = this.bPr;
        if (linkedList == null || linkedList.size() == 0 || linearLayout == null) {
            return;
        }
        for (com.ximalaya.ting.android.hybridview.view.c cVar : this.bPr) {
            View viewFindViewWithTag = linearLayout.findViewWithTag(cVar.cJr);
            if (viewFindViewWithTag != null) {
                linearLayout.removeView(viewFindViewWithTag);
            }
            if (cVar.cJs != null || !TextUtils.isEmpty(cVar.icon)) {
                View viewInflate = cVar.cJs;
                if (viewInflate == null) {
                    viewInflate = View.inflate(this.context, f.aC("component_actionbar_fade_menu_text_and_icon", "layout"), null);
                    CrossFadeIcon crossFadeIcon = (CrossFadeIcon) viewInflate.findViewById(f.aC("comp_actionbar_fade_icon", "id"));
                    cVar.cJt = crossFadeIcon;
                    if (!TextUtils.isEmpty(cVar.icon)) {
                        crossFadeIcon.setVisibility(0);
                        a(crossFadeIcon, cVar.icon);
                    }
                }
                viewInflate.setPadding(0, 0, 20, 0);
                viewInflate.setTag(cVar.cJr);
                viewInflate.setOnClickListener(new AnonymousClass4(cVar));
                AutoTraceHelper.d(viewInflate, "");
                linearLayout.addView(viewInflate, new LinearLayout.LayoutParams(-2, -1));
            }
        }
        ad(this.bPG);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.android.hybridview.view.c bPu;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DefaultFadeTitleView.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView$4", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER);
        }

        AnonymousClass4(com.ximalaya.ting.android.hybridview.view.c cVar) {
            this.bPu = cVar;
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            anonymousClass4.bPu.NT();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void a(CrossFadeIcon crossFadeIcon, String str) {
        int iAC;
        int iAC2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.isEmpty(str) && (iAC2 = f.aC(str, "drawable")) > 0) {
            crossFadeIcon.setHighLayerIconResId(iAC2);
        }
        String str2 = str + "_low";
        if (TextUtils.isEmpty(str2) || (iAC = f.aC(str2, "drawable")) <= 0) {
            return;
        }
        crossFadeIcon.setLowLayerIconResId(iAC);
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void setTitle(String str) {
        View viewFindViewWithTag;
        TextView textView = this.bPm;
        if (textView != null) {
            if (this.bPG == 1.0f) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(4);
            }
            this.bPm.setText(str);
            ViewGroup viewGroup = this.bPn;
            if (viewGroup == null || (viewFindViewWithTag = viewGroup.findViewWithTag("centerContentView")) == null) {
                return;
            }
            this.bPn.removeView(viewFindViewWithTag);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public View Ql() {
        return this.bPm;
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public View getContentView() {
        return this.bPn;
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void setTitleViewVisible(boolean z) {
        if (z) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void setShowClose() {
        CrossFadeIcon crossFadeIcon = this.bPC;
        if (crossFadeIcon != null) {
            crossFadeIcon.setVisibility(0);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void Qm() {
        CrossFadeIcon crossFadeIcon = this.bPC;
        if (crossFadeIcon != null) {
            crossFadeIcon.setVisibility(8);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public View Qn() {
        return this.bPC;
    }

    public boolean Po() {
        return this.bPE;
    }

    @TargetApi(11)
    public void ad(float f) {
        this.bPG = f;
        Drawable drawable = this.bPD;
        if (drawable != null) {
            drawable.setAlpha((int) (255.0f * f));
        }
        int i = (int) (100.0f * f);
        this.bPB.setCrossFadePercentage(i);
        CrossFadeIcon crossFadeIcon = this.bPC;
        if (crossFadeIcon != null && crossFadeIcon.getVisibility() == 0) {
            this.bPC.setCrossFadePercentage(i);
        }
        LinkedList<com.ximalaya.ting.android.hybridview.view.c> linkedList = this.bPr;
        if (linkedList != null) {
            for (com.ximalaya.ting.android.hybridview.view.c cVar : linkedList) {
                if (cVar.cJt != null) {
                    cVar.cJt.setCrossFadePercentage(i);
                }
            }
        }
        HashMap<String, com.ximalaya.ting.android.hybridview.view.d> map = this.bPF;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                this.bPF.get(it.next()).aj(f);
            }
        }
        if (f == 1.0f) {
            this.bPm.setVisibility(0);
        } else {
            this.bPm.setVisibility(4);
        }
    }

    public void setSpecialIconFadeListener(String str, com.ximalaya.ting.android.hybridview.view.d dVar) {
        if (this.bPF == null) {
            this.bPF = new HashMap<>();
        }
        this.bPF.put(str, dVar);
    }
}
