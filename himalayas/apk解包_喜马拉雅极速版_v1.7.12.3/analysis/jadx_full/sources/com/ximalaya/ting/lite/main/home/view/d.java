package com.ximalaya.ting.lite.main.home.view;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.g.q;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import com.ximalaya.ting.android.xmtrace.widget.BasePopupWindow;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends BasePopupWindow implements View.OnClickListener, View.OnKeyListener {
    private static final org.a.a.a.InterfaceC0333a aJs = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_1 = null;
    private static final org.a.a.a.InterfaceC0333a bsq = null;
    private BaseFragment2 drb;
    private List<TextView> duQ;
    private List<com.ximalaya.ting.lite.main.model.album.e> duR;
    private LinearLayout duS;
    private ImageView duT;
    private ImageView duU;
    public int duV;
    public int duW;
    private com.ximalaya.ting.lite.main.model.album.e duX;
    private LayoutInflater lb;
    private Context mContext;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("DislikeFeedbackWindowNew.java", d.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 56);
        ajc$tjp_1 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 95);
        aJs = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.home.view.DislikeFeedbackWindowNew", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.DOWNLOAD_THROWABLE);
        bsq = bVar.a("method-call", bVar.b("1", "showAtLocation", "com.ximalaya.ting.lite.main.home.view.DislikeFeedbackWindowNew", "android.view.View:int:int:int", "parent:gravity:x:y", "", "void"), 197);
    }

    public void f(BaseFragment2 baseFragment2) {
        this.drb = baseFragment2;
    }

    public d(Context context, List<com.ximalaya.ting.lite.main.model.album.e> list) {
        super(context);
        this.duQ = new ArrayList();
        this.mContext = context;
        this.duR = list;
        this.lb = LayoutInflater.from(context);
        LayoutInflater layoutInflater = this.lb;
        int i = com.ximalaya.ting.android.a.a.h.main_view_dislike_feedback_new;
        View view = (View) com.ximalaya.a.c.Hm().a(new e(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(i), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_dislike_reason_1).setSelected(true);
        AutoTraceHelper.a(view, "default", "");
        this.duT = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_top_tail);
        this.duU = (ImageView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_iv_bottom_tail);
        view.setOnClickListener(this);
        view.setFocusable(true);
        view.setId(com.ximalaya.ting.android.a.a.f.main_content);
        view.setFocusableInTouchMode(true);
        view.setOnKeyListener(this);
        this.duS = (LinearLayout) view.findViewById(com.ximalaya.ting.android.a.a.f.main_ll_container);
        TextView textView = (TextView) view.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_dislike_reason_1);
        textView.setOnClickListener(this);
        textView.setSelected(true);
        AutoTraceHelper.a(textView, "default", "");
        this.duQ.add(textView);
        if (list.size() > 0) {
            textView.setText(list.get(0).name);
            textView.setTag(list.get(0));
        }
        axG();
        setWidth(-1);
        setHeight(-1);
        setBackgroundDrawable(null);
        setTouchable(true);
        setFocusable(true);
        setClippingEnabled(false);
        setContentView(view);
    }

    static final View a(d dVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    private void axG() {
        for (int i = 1; i < this.duR.size(); i += 2) {
            LayoutInflater layoutInflater = this.lb;
            int i2 = com.ximalaya.ting.android.a.a.h.main_view_dislike_feedback_row_item_new;
            LinearLayout linearLayout = this.duS;
            LinearLayout linearLayout2 = (LinearLayout) ((View) com.ximalaya.a.c.Hm().a(new f(new Object[]{this, layoutInflater, org.a.b.a.b.pc(i2), linearLayout, org.a.b.a.b.gJ(false), org.a.b.b.b.a(ajc$tjp_1, (Object) this, (Object) layoutInflater, new Object[]{org.a.b.a.b.pc(i2), linearLayout, org.a.b.a.b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING)));
            this.duS.addView(linearLayout2);
            TextView textView = (TextView) linearLayout2.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_dislike_reason_1);
            textView.setOnClickListener(this);
            AutoTraceHelper.a(textView, "default", "");
            this.duQ.add(textView);
            TextView textView2 = (TextView) linearLayout2.findViewById(com.ximalaya.ting.android.a.a.f.main_tv_dislike_reason_2);
            textView2.setOnClickListener(this);
            AutoTraceHelper.a(textView2, "default", "");
            this.duQ.add(textView2);
            textView.setText(this.duR.get(i).name);
            textView.setTag(this.duR.get(i));
            int i3 = i + 1;
            if (i3 < this.duR.size()) {
                textView2.setText(this.duR.get(i3).name);
                textView2.setTag(this.duR.get(i3));
            } else {
                textView2.setVisibility(4);
            }
        }
    }

    static final View a(d dVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    static final void a(d dVar, View view, org.a.a.a aVar) {
        if (q.KC().cV(view)) {
            if (view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_dislike_reason_1 || view.getId() == com.ximalaya.ting.android.a.a.f.main_tv_dislike_reason_2) {
                for (TextView textView : dVar.duQ) {
                    if (view == textView) {
                        textView.setSelected(true);
                        dVar.duX = (com.ximalaya.ting.lite.main.model.album.e) textView.getTag();
                    } else {
                        textView.setSelected(false);
                    }
                }
                dVar.dismiss();
                return;
            }
            if (view.getId() == com.ximalaya.ting.android.a.a.f.main_content) {
                dVar.dismiss();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        org.a.a.a aVarA = org.a.b.b.b.a(aJs, this, this, view);
        PluginAgent.aspectOf().onClick(aVarA);
        com.ximalaya.a.f.Hn().b(new g(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
    }

    public void a(Activity activity, View view) {
        int measuredHeight;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int measuredWidth = iArr[0] + (view.getMeasuredWidth() / 2);
        int iD = measuredWidth > com.ximalaya.ting.android.framework.g.b.d(this.mContext, 310.0f) ? measuredWidth - com.ximalaya.ting.android.framework.g.b.d(this.mContext, 310.0f) : 0;
        getContentView().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight2 = getContentView().getMeasuredHeight();
        int iX = X(activity);
        if (iArr[1] + view.getMeasuredHeight() + iX + measuredHeight2 > activity.getResources().getDisplayMetrics().heightPixels) {
            measuredHeight = ((iArr[1] - iX) - measuredHeight2) - this.duW;
            this.duT.setVisibility(4);
        } else {
            measuredHeight = ((iArr[1] + view.getMeasuredHeight()) - iX) + this.duV;
            this.duU.setVisibility(4);
        }
        getContentView().setPadding(iD, measuredHeight, 0, 0);
        getContentView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.ximalaya.ting.lite.main.home.view.d.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
                View contentView = d.this.getContentView();
                contentView.removeOnAttachStateChangeListener(this);
                int[] iArr2 = new int[2];
                contentView.getLocationOnScreen(iArr2);
                if (iArr2[1] == 0) {
                    contentView.setPadding(contentView.getPaddingLeft(), contentView.getPaddingTop() + com.ximalaya.ting.android.framework.g.b.cq(d.this.mContext), contentView.getPaddingRight(), contentView.getPaddingBottom());
                }
            }
        });
        org.a.a.a aVarA = org.a.b.b.b.a(bsq, (Object) this, (Object) this, new Object[]{view, org.a.b.a.b.pc(0), org.a.b.a.b.pc(0), org.a.b.a.b.pc(0)});
        try {
            showAtLocation(view, 0, 0, 0);
        } finally {
            PluginAgent.aspectOf().afterShowAtLocation(aVarA);
        }
    }

    private int X(Activity activity) {
        return com.ximalaya.ting.android.framework.g.b.cq(activity);
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        dismiss();
        return true;
    }

    public com.ximalaya.ting.lite.main.model.album.e axH() {
        return this.duX;
    }
}
