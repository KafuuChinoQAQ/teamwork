package com.ximalaya.ting.android.host.fragment.other;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseLoadDialogFragment extends BaseDialogFragment {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    public View brW;
    private View brX;
    private View brY;
    private View brZ;
    private ViewGroup.LayoutParams bsb;
    protected Activity mActivity;
    protected boolean brR = false;
    protected boolean bIh = true;
    private boolean bsm = true;
    private int bGA = com.ximalaya.ting.android.host.a.d.host_bg_rect_stroke_0d000000_radius_4;
    private int bGB = com.ximalaya.ting.android.host.a.d.host_no_content;
    private int bsg = com.ximalaya.ting.android.framework.c.d.framework_white_ffffff;
    private String bGC = "暂无内容";
    private String bGD = "";
    private String bGE = "去看看";

    public enum a {
        OK,
        NETWOEKERROR,
        NOCONTENT,
        LOADING
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("BaseLoadDialogFragment.java", BaseLoadDialogFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 88);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 91);
    }

    public abstract int Iy();

    protected boolean NM() {
        return true;
    }

    protected boolean Nq() {
        return false;
    }

    protected boolean Nr() {
        return true;
    }

    protected void dc(View view) {
    }

    protected void dd(View view) {
    }

    protected abstract void e(View view, Bundle bundle);

    protected abstract void loadData();

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = activity;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        View viewIR;
        Dialog dialog = getDialog();
        View viewIS = null;
        if (dialog != null) {
            dialog.requestWindowFeature(1);
            window = dialog.getWindow();
        } else {
            window = null;
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        View viewWI = wI();
        if (viewWI == null) {
            viewIR = IR();
            if (viewIR == null) {
                viewIS = IS();
            }
        } else {
            viewIR = null;
        }
        if (viewWI != null || viewIR != null || viewIS != null) {
            FrameLayout frameLayout = new FrameLayout(eY());
            frameLayout.setBackgroundResource(this.bIh ? com.ximalaya.ting.android.host.a.d.host_bg_common_dialog : 0);
            int iIy = Iy();
            this.brW = (View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflater, org.a.b.a.b.pc(iIy), frameLayout, org.a.b.a.b.gJ(true), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(iIy), frameLayout, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        } else if (window != null) {
            int iIy2 = Iy();
            ViewGroup viewGroup2 = (ViewGroup) window.findViewById(R.id.content);
            this.brW = (View) com.ximalaya.a.c.Hm().a(new g(new Object[]{this, layoutInflater, org.a.b.a.b.pc(iIy2), viewGroup2, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(iIy2), viewGroup2, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
            return this.brW;
        }
        this.brW.setLayoutParams(layoutParams);
        this.brW.setClickable(true);
        View view = this.brW;
        if (view instanceof FrameLayout) {
            this.bsb = new FrameLayout.LayoutParams(-2, -2);
            ((FrameLayout.LayoutParams) this.bsb).gravity = 17;
        } else if (view instanceof RelativeLayout) {
            this.bsb = new RelativeLayout.LayoutParams(-2, -2);
            ((RelativeLayout.LayoutParams) this.bsb).addRule(13);
        } else if (view instanceof LinearLayout) {
            this.bsb = new LinearLayout.LayoutParams(-2, -2);
            ((LinearLayout.LayoutParams) this.bsb).gravity = 17;
        } else {
            this.bsb = new ViewGroup.LayoutParams(-2, -2);
        }
        return this.brW;
    }

    static final View a(BaseLoadDialogFragment baseLoadDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final View b(BaseLoadDialogFragment baseLoadDialogFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        e(view, bundle);
    }

    @Override // com.ximalaya.ting.android.firework.dialog.FireworkBaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        this.brX = null;
        this.brY = null;
        this.brZ = null;
        if (getUserVisibleHint()) {
            this.brR = true;
            loadData();
            com.ximalaya.ting.android.xmutil.d.log(this + "__onActivityCreated_loadData");
        }
        com.ximalaya.ting.android.xmutil.d.log("BaseFragment0 onActivityCreated getUserVisibleHint11:" + getUserVisibleHint() + " classname:" + getClass().getName());
        if (!this.bsm || (view = this.brY) == null) {
            return;
        }
        view.setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.d(this.brY, "");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseLoadDialogFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$1", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_10);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            BaseLoadDialogFragment.this.a(a.LOADING);
            BaseLoadDialogFragment.this.loadData();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new com.ximalaya.ting.android.host.fragment.other.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void a(a aVar) {
        a(aVar, false);
    }

    public void a(a aVar, boolean z) {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        if (IX()) {
            switch (aVar) {
                case NETWOEKERROR:
                    View view6 = this.brX;
                    if (view6 != null) {
                        ViewGroup viewGroup = (ViewGroup) view6.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(this.brX);
                        }
                        this.brX = null;
                    }
                    View view7 = this.brZ;
                    if (view7 != null) {
                        ViewGroup viewGroup2 = (ViewGroup) view7.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(this.brZ);
                        }
                        this.brZ = null;
                    }
                    if (z && (view2 = this.brY) != null) {
                        ViewGroup viewGroup3 = (ViewGroup) view2.getParent();
                        if (viewGroup3 != null) {
                            viewGroup3.removeView(this.brY);
                        }
                        this.brY = null;
                    }
                    View view8 = this.brY;
                    if (view8 == null) {
                        this.brY = IR();
                        View view9 = this.brY;
                        if (view9 != null && (view = this.brW) != null) {
                            ((ViewGroup) view).addView(view9, this.bsb);
                        }
                    } else {
                        view8.bringToFront();
                    }
                    View view10 = this.brY;
                    if (view10 != null) {
                        if (this.bsm) {
                            view10.setOnClickListener(new AnonymousClass2());
                            AutoTraceHelper.d(this.brY, "");
                        } else {
                            view10.setOnClickListener(null);
                            AutoTraceHelper.d(this.brY, "");
                        }
                    }
                    break;
                case NOCONTENT:
                    View view11 = this.brY;
                    if (view11 != null) {
                        ViewGroup viewGroup4 = (ViewGroup) view11.getParent();
                        if (viewGroup4 != null) {
                            viewGroup4.removeView(this.brY);
                        }
                        this.brY = null;
                    }
                    View view12 = this.brX;
                    if (view12 != null) {
                        ViewGroup viewGroup5 = (ViewGroup) view12.getParent();
                        if (viewGroup5 != null) {
                            viewGroup5.removeView(this.brX);
                        }
                        this.brX = null;
                    }
                    if (z && (view4 = this.brZ) != null) {
                        ViewGroup viewGroup6 = (ViewGroup) view4.getParent();
                        if (viewGroup6 != null) {
                            viewGroup6.removeView(this.brZ);
                        }
                        this.brZ = null;
                    }
                    View view13 = this.brZ;
                    if (view13 == null) {
                        this.brZ = IS();
                        View view14 = this.brZ;
                        if (view14 != null && (view3 = this.brW) != null) {
                            ((ViewGroup) view3).addView(view14, this.bsb);
                            break;
                        }
                    } else {
                        view13.bringToFront();
                        break;
                    }
                    break;
                case OK:
                    View view15 = this.brY;
                    if (view15 != null) {
                        ViewGroup viewGroup7 = (ViewGroup) view15.getParent();
                        if (viewGroup7 != null) {
                            viewGroup7.removeView(this.brY);
                        }
                        this.brY = null;
                    }
                    View view16 = this.brX;
                    if (view16 != null) {
                        ViewGroup viewGroup8 = (ViewGroup) view16.getParent();
                        if (viewGroup8 != null) {
                            viewGroup8.removeView(this.brX);
                        }
                        this.brX = null;
                    }
                    View view17 = this.brZ;
                    if (view17 != null) {
                        ViewGroup viewGroup9 = (ViewGroup) view17.getParent();
                        if (viewGroup9 != null) {
                            viewGroup9.removeView(this.brZ);
                        }
                        this.brZ = null;
                    }
                    break;
                case LOADING:
                    View view18 = this.brY;
                    if (view18 != null) {
                        ViewGroup viewGroup10 = (ViewGroup) view18.getParent();
                        if (viewGroup10 != null) {
                            viewGroup10.removeView(this.brY);
                        }
                        this.brY = null;
                    }
                    View view19 = this.brZ;
                    if (view19 != null) {
                        ViewGroup viewGroup11 = (ViewGroup) view19.getParent();
                        if (viewGroup11 != null) {
                            viewGroup11.removeView(this.brZ);
                        }
                        this.brZ = null;
                    }
                    if (z && (view5 = this.brX) != null) {
                        ViewGroup viewGroup12 = (ViewGroup) view5.getParent();
                        if (viewGroup12 != null) {
                            viewGroup12.removeView(this.brX);
                        }
                        this.brX = null;
                    }
                    View view20 = this.brX;
                    if (view20 == null) {
                        this.brX = wI();
                        View view21 = this.brX;
                        if (view21 != null && this.brW != null) {
                            view21.setVisibility(0);
                            ((ViewGroup) this.brW).addView(this.brX, this.bsb);
                            break;
                        }
                    } else {
                        view20.bringToFront();
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseLoadDialogFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$2", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INCR_UPDATE_FAIL);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            BaseLoadDialogFragment.this.a(a.LOADING);
            BaseLoadDialogFragment.this.loadData();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    protected View wI() {
        return View.inflate(eY(), com.ximalaya.ting.android.host.a.f.host_view_progress, null);
    }

    protected View IR() {
        TextView textView;
        boolean zNM = NM();
        View viewInflate = View.inflate(eY(), com.ximalaya.ting.android.host.a.f.host_no_net_layout, null);
        if (zNM && (textView = (TextView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.btn_no_net)) != null) {
            textView.setVisibility(0);
            textView.setOnClickListener(new AnonymousClass3());
            AutoTraceHelper.d(textView, "");
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseLoadDialogFragment.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$3", "android.view.View", "v", "", "void"), 349);
        }

        AnonymousClass3() {
        }

        static final void a(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            BaseLoadDialogFragment.this.a(a.LOADING);
            BaseLoadDialogFragment.this.loadData();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new c(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    protected View IS() {
        boolean zNq = Nq();
        View viewInflate = View.inflate(eY(), com.ximalaya.ting.android.host.a.f.host_no_content_layout, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.image_no_content);
        if (Nr()) {
            imageView.setImageResource(this.bGB);
        }
        TextView textView = (TextView) viewInflate.findViewById(com.ximalaya.ting.android.host.a.e.tv_no_content_title);
        dd(textView);
        if (!TextUtils.isEmpty(this.bGC)) {
            textView.setText(this.bGC);
        } else {
            textView.setVisibility(8);
        }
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
            textView3.setOnClickListener(new AnonymousClass4());
            com.ximalaya.ting.android.host.util.e.b.setBackgroundDrawable(textView3, android.support.v4.content.a.k(this.mActivity, this.bGA));
            AutoTraceHelper.d(textView3, "");
        } else {
            imageView.setOnClickListener(new AnonymousClass5());
            AutoTraceHelper.d(imageView, "");
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$4, reason: invalid class name */
    class AnonymousClass4 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseLoadDialogFragment.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$4", "android.view.View", "v", "", "void"), 394);
        }

        AnonymousClass4() {
        }

        static final void a(AnonymousClass4 anonymousClass4, View view, org.a.a.a aVar) {
            BaseLoadDialogFragment.this.dc(view);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$5, reason: invalid class name */
    class AnonymousClass5 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BaseLoadDialogFragment.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.fragment.other.BaseLoadDialogFragment$5", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.INFO_DISABLE_X5);
        }

        AnonymousClass5() {
        }

        static final void a(AnonymousClass5 anonymousClass5, View view, org.a.a.a aVar) {
            BaseLoadDialogFragment.this.dc(view);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.other.BaseDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View view = this.brY;
        if (view != null) {
            view.setOnClickListener(null);
            AutoTraceHelper.d(this.brY, "");
        }
        View view2 = this.brZ;
        if (view2 != null) {
            view2.setOnClickListener(null);
            AutoTraceHelper.d(this.brZ, "");
        }
    }
}
