package com.ximalaya.ting.android.host.hybrid.provider.ui;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.host.hybrid.HybridBaseFragment;
import com.ximalaya.ting.android.host.hybrid.HybridFragment;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultTitleView extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener, com.ximalaya.ting.android.hybridview.view.h {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private View bPk;
    private ImageView bPl;
    private TextView bPm;
    private ViewGroup bPn;
    private View bPo;
    private ProgressBar bPp;
    private View bPq;
    private LinkedList<com.ximalaya.ting.android.hybridview.view.c> bPr;
    private Context context;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DefaultTitleView.java", DefaultTitleView.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 94);
    }

    protected int getExtraBackMarginWidth() {
        return 0;
    }

    public DefaultTitleView(Context context) {
        super(context);
        this.context = context;
    }

    public DefaultTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
    }

    @TargetApi(11)
    public DefaultTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.context = context;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    static final View a(DefaultTitleView defaultTitleView, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @TargetApi(4)
    public void a(int i, String str, HybridBaseFragment hybridBaseFragment) throws Exception {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        View view = (View) com.ximalaya.a.c.Hm().a(new d(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(i), this, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(i), this)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        if (i == com.ximalaya.ting.android.hybridview.f.aC("component_actionbar", "layout")) {
            this.bPk = view.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_up", "id"));
            this.bPo = view.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_back", "id"));
            this.bPq = view.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_close", "id"));
            this.bPp = (ProgressBar) view.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_progress_bar", "id"));
            this.bPp.setProgress(0);
            int iAC = com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_icon", "id");
            if (iAC > 0) {
                this.bPl = (ImageView) view.findViewById(iAC);
            } else {
                this.bPl = null;
            }
            this.bPm = (TextView) view.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_title", "id"));
            this.bPn = (ViewGroup) view.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar", "id"));
            ApplicationInfo applicationInfo = this.context.getApplicationInfo();
            PackageManager packageManager = this.context.getPackageManager();
            TextView textView = this.bPm;
            CharSequence charSequenceLoadLabel = str;
            if (str == null) {
                charSequenceLoadLabel = applicationInfo.loadLabel(packageManager);
            }
            textView.setText(charSequenceLoadLabel);
            ImageView imageView = this.bPl;
            if (imageView != null) {
                imageView.setImageDrawable(applicationInfo.loadIcon(packageManager));
            }
            this.bPo.setOnClickListener(new AnonymousClass1(hybridBaseFragment));
            AutoTraceHelper.d(this.bPo, "");
            this.bPq.setOnClickListener(new AnonymousClass2(hybridBaseFragment));
            AutoTraceHelper.d(this.bPq, "");
            getViewTreeObserver().addOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.DefaultTitleView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ HybridBaseFragment bPs;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DefaultTitleView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.provider.ui.DefaultTitleView$1", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.DOWNLOAD_HAS_COPY_TBS_ERROR);
        }

        AnonymousClass1(HybridBaseFragment hybridBaseFragment) {
            this.bPs = hybridBaseFragment;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            HybridBaseFragment hybridBaseFragment = anonymousClass1.bPs;
            if ((hybridBaseFragment == null || !hybridBaseFragment.jE()) && (DefaultTitleView.this.context instanceof Activity)) {
                ((Activity) DefaultTitleView.this.context).onBackPressed();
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

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.DefaultTitleView$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ HybridBaseFragment bPs;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DefaultTitleView.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.provider.ui.DefaultTitleView$2", "android.view.View", "v", "", "void"), 134);
        }

        AnonymousClass2(HybridBaseFragment hybridBaseFragment) {
            this.bPs = hybridBaseFragment;
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            Object tag = view.getTag();
            if (tag != null && (tag instanceof com.ximalaya.ting.android.hybridview.view.h.a)) {
                ((com.ximalaya.ting.android.hybridview.view.h.a) tag).Qh();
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
        View view;
        if (this.bPn == null || (view = this.bPo) == null) {
            return;
        }
        if (true == z) {
            view.setClickable(true);
        } else {
            view.setClickable(false);
        }
    }

    public void setDisplayHomeAsUpEnabled(boolean z) {
        View view;
        if (this.bPn == null || (view = this.bPk) == null) {
            return;
        }
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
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
        LinearLayout linearLayout = (LinearLayout) this.bPn.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_content", "id"));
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
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void Qj() {
        LinearLayout linearLayout = (LinearLayout) this.bPn.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_content", "id"));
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
            ImageView imageView = this.bPl;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            this.bPm.setVisibility(0);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    @TargetApi(21)
    public void Qk() {
        LinearLayout linearLayout = (LinearLayout) this.bPn.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_content", "id"));
        LinkedList<com.ximalaya.ting.android.hybridview.view.c> linkedList = this.bPr;
        if (linkedList == null || linkedList.size() == 0 || linearLayout == null) {
            return;
        }
        for (com.ximalaya.ting.android.hybridview.view.c cVar : this.bPr) {
            View viewFindViewWithTag = linearLayout.findViewWithTag(cVar.cJr);
            if (viewFindViewWithTag != null) {
                linearLayout.removeView(viewFindViewWithTag);
            }
            View viewInflate = cVar.cJs;
            if (viewInflate == null) {
                viewInflate = View.inflate(this.context, com.ximalaya.ting.android.hybridview.f.aC("component_actionbar_menu_text_and_icon", "layout"), null);
                TextView textView = (TextView) viewInflate.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_text", "id"));
                ImageView imageView = (ImageView) viewInflate.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_icon", "id"));
                textView.setText(cVar.title);
                if (cVar.bIc == 1) {
                    if (!TextUtils.isEmpty(cVar.title)) {
                        textView.setVisibility(0);
                    } else {
                        textView.setVisibility(8);
                    }
                    if (cVar.textColor != -1) {
                        textView.setTextColor(cVar.textColor);
                    }
                    if (!TextUtils.isEmpty(cVar.icon)) {
                        imageView.setVisibility(0);
                        a(imageView, cVar.icon);
                    } else {
                        imageView.setVisibility(8);
                    }
                } else {
                    textView.setVisibility(8);
                    if (!TextUtils.isEmpty(cVar.icon)) {
                        imageView.setVisibility(0);
                        a(imageView, cVar.icon);
                    } else {
                        imageView.setVisibility(8);
                        textView.setVisibility(0);
                    }
                }
            }
            viewInflate.setPadding(0, 0, 20, 0);
            viewInflate.setTag(cVar.cJr);
            viewInflate.setOnClickListener(new AnonymousClass3(cVar));
            AutoTraceHelper.d(viewInflate, "");
            linearLayout.addView(viewInflate, new LinearLayout.LayoutParams(-2, -1));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.ui.DefaultTitleView$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ com.ximalaya.ting.android.hybridview.view.c bPu;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("DefaultTitleView.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.provider.ui.DefaultTitleView$3", "android.view.View", "v", "", "void"), 325);
        }

        AnonymousClass3(com.ximalaya.ting.android.hybridview.view.c cVar) {
            this.bPu = cVar;
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            anonymousClass3.bPu.NT();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void a(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("http") || str.startsWith("https")) {
            com.ximalaya.ting.android.framework.c.h.bZ(getContext()).a(imageView, str, -1, com.ximalaya.ting.android.framework.g.b.d(getContext(), 30.0f), com.ximalaya.ting.android.framework.g.b.d(getContext(), 30.0f));
            return;
        }
        if (com.ximalaya.ting.android.host.hybrid.b.d.hj(str)) {
            try {
                imageView.setImageDrawable(new BitmapDrawable(getResources(), BitmapFactory.decodeFile(str)));
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        imageView.setImageResource(com.ximalaya.ting.android.hybridview.f.aC(str, "drawable"));
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void setTitle(String str) {
        View viewFindViewWithTag;
        TextView textView = this.bPm;
        if (textView != null) {
            textView.setText(str);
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
    public ProgressBar getProgressBar() {
        return this.bPp;
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void setShowClose() {
        View view = this.bPq;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public void Qm() {
        View view = this.bPq;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.view.h
    public View Qn() {
        return this.bPq;
    }

    public void setContentView(View view) {
        LinearLayout linearLayout = (LinearLayout) this.bPn.findViewById(com.ximalaya.ting.android.hybridview.f.aC("comp_actionbar_home", "id"));
        if (linearLayout != null) {
            ImageView imageView = this.bPl;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = this.bPm;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View viewFindViewWithTag = linearLayout.findViewWithTag("contentView");
            if (viewFindViewWithTag != null) {
                linearLayout.removeView(viewFindViewWithTag);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
            layoutParams.weight = 1.0f;
            linearLayout.addView(view, layoutParams);
            view.setTag("contentView");
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i = getContext().getResources().getDisplayMetrics().widthPixels;
        View view = this.bPo;
        int width = 0;
        if (view != null && view.getVisibility() == 0) {
            width = 0 + this.bPo.getWidth();
        }
        View view2 = this.bPq;
        if (view2 != null && view2.getVisibility() == 0) {
            width += this.bPq.getWidth();
        }
        int iMax = Math.max(com.ximalaya.ting.android.framework.g.b.d(getContext(), 160.0f), i - (width * 2));
        TextView textView = this.bPm;
        if (textView == null || iMax == textView.getMaxWidth()) {
            return;
        }
        this.bPm.setMaxWidth(iMax);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
