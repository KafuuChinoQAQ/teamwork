package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.dislike.c;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import org.a.b.a.b;

/* JADX INFO: loaded from: classes.dex */
public class RewardDislikeDialog extends FrameLayout {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f1562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TTDislikeListView f1563b;
    private TTDislikeListView c;
    private RelativeLayout d;
    private View e;
    private c.b f;
    private c.b g;
    private k h;
    private a i;
    private boolean j;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return RewardDislikeDialog.inflate_aroundBody0((RewardDislikeDialog) objArr2[0], (LayoutInflater) objArr2[1], b.bM(objArr2[2]), (ViewGroup) objArr2[3], b.bO(objArr2[4]), (org.a.a.a) objArr2[5]);
        }
    }

    public interface a {
        void a(int i, FilterWord filterWord);

        void a(View view);

        void b(View view);

        void c(View view);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("RewardDislikeDialog.java", RewardDislikeDialog.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 72);
    }

    public RewardDislikeDialog(Context context, k kVar) {
        this(context);
        this.h = kVar;
        c();
    }

    public RewardDislikeDialog(Context context) {
        this(context, (AttributeSet) null);
    }

    public RewardDislikeDialog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RewardDislikeDialog(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = false;
        a(context, attributeSet);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$1$AjcClosure1 */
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

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RewardDislikeDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$1", "android.view.View", "arg0", "", "void"), 67);
        }

        AnonymousClass1() {
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            RewardDislikeDialog.this.b();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void a(Context context, AttributeSet attributeSet) {
        setClickable(true);
        setOnClickListener(new AnonymousClass1());
        setBackgroundColor(Color.parseColor("#80000000"));
        int iF = ab.f(context, "tt_dislike_dialog_layout");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f1562a = (View) com.ximalaya.a.c.Hm().a(new AjcClosure1(new Object[]{this, layoutInflaterFrom, b.pc(iF), this, b.gJ(false), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{b.pc(iF), this, b.gJ(false)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        layoutParams.leftMargin = ai.c(getContext(), 20.0f);
        layoutParams.rightMargin = ai.c(getContext(), 20.0f);
        this.f1562a.setLayoutParams(layoutParams);
        this.f1562a.setClickable(true);
        d();
        c();
    }

    static final View inflate_aroundBody0(RewardDislikeDialog rewardDislikeDialog, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private void c() {
        if (this.h == null) {
            return;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.f = new c.b(layoutInflaterFrom, this.h.O());
        this.f1563b.setAdapter((ListAdapter) this.f);
        this.g = new c.b(layoutInflaterFrom, new ArrayList());
        this.g.a(false);
        this.c.setAdapter((ListAdapter) this.g);
        this.f1563b.setMaterialMeta(this.h);
        this.c.setMaterialMeta(this.h);
    }

    private void d() {
        this.d = (RelativeLayout) this.f1562a.findViewById(ab.e(getContext(), "tt_dislike_title_content"));
        this.e = this.f1562a.findViewById(ab.e(getContext(), "tt_dislike_line1"));
        this.f1562a.findViewById(ab.e(getContext(), "tt_dislike_header_back")).setOnClickListener(new AnonymousClass2());
        this.f1563b = (TTDislikeListView) this.f1562a.findViewById(ab.e(getContext(), "tt_filer_words_lv"));
        this.f1563b.setOnItemClickListener(new AnonymousClass3());
        this.c = (TTDislikeListView) this.f1562a.findViewById(ab.e(getContext(), "tt_filer_words_lv_second"));
        this.c.setOnItemClickListener(new AnonymousClass4());
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$2$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass2.onClick_aroundBody0((AnonymousClass2) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RewardDislikeDialog.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$2", "android.view.View", "arg0", "", "void"), 107);
        }

        AnonymousClass2() {
        }

        static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            RewardDislikeDialog.this.e();
            if (RewardDislikeDialog.this.i != null) {
                RewardDislikeDialog.this.i.c(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$3, reason: invalid class name */
    class AnonymousClass3 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$3$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass3.onItemClick_aroundBody0((AnonymousClass3) objArr2[0], (AdapterView) objArr2[1], (View) objArr2[2], b.bM(objArr2[3]), b.bN(objArr2[4]), (org.a.a.a) objArr2[5]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RewardDislikeDialog.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$3", "android.widget.AdapterView:android.view.View:int:long", "arg0:arg1:arg2:arg3", "", "void"), TbsListener.ErrorCode.THREAD_INIT_ERROR);
        }

        AnonymousClass3() {
        }

        static final void onItemClick_aroundBody0(AnonymousClass3 anonymousClass3, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            try {
                FilterWord filterWord = (FilterWord) adapterView.getAdapter().getItem(i);
                if (filterWord.hasSecondOptions()) {
                    RewardDislikeDialog.this.a(filterWord);
                    if (RewardDislikeDialog.this.i != null) {
                        RewardDislikeDialog.this.i.a(i, filterWord);
                        return;
                    }
                    return;
                }
            } catch (Throwable unused) {
            }
            if (RewardDislikeDialog.this.i != null) {
                try {
                    RewardDislikeDialog.this.i.a(i, RewardDislikeDialog.this.h.O().get(i));
                } catch (Throwable unused2) {
                }
            }
            RewardDislikeDialog.this.b();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, b.pc(i), b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            f.Hn().c(new AjcClosure1(new Object[]{this, adapterView, view, b.pc(i), b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$4, reason: invalid class name */
    class AnonymousClass4 implements AdapterView.OnItemClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$4$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass4.onItemClick_aroundBody0((AnonymousClass4) objArr2[0], (AdapterView) objArr2[1], (View) objArr2[2], b.bM(objArr2[3]), b.bN(objArr2[4]), (org.a.a.a) objArr2[5]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("RewardDislikeDialog.java", AnonymousClass4.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.bytedance.sdk.openadsdk.component.reward.view.RewardDislikeDialog$4", "android.widget.AdapterView:android.view.View:int:long", "arg0:arg1:arg2:arg3", "", "void"), 150);
        }

        AnonymousClass4() {
        }

        static final void onItemClick_aroundBody0(AnonymousClass4 anonymousClass4, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            if (RewardDislikeDialog.this.i != null) {
                try {
                    RewardDislikeDialog.this.i.a(i, (FilterWord) adapterView.getAdapter().getItem(i));
                } catch (Throwable unused) {
                }
            }
            RewardDislikeDialog.this.b();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, b.pc(i), b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            f.Hn().c(new AjcClosure1(new Object[]{this, adapterView, view, b.pc(i), b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void a() {
        if (this.f1562a.getParent() == null) {
            addView(this.f1562a);
        }
        e();
        setVisibility(0);
        this.j = true;
        a aVar = this.i;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void b() {
        setVisibility(8);
        this.j = false;
        a aVar = this.i;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void setCallback(a aVar) {
        this.i = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        View view = this.e;
        if (view != null) {
            view.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView = this.f1563b;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(0);
        }
        c.b bVar = this.g;
        if (bVar != null) {
            bVar.a();
        }
        TTDislikeListView tTDislikeListView2 = this.c;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        c.b bVar = this.g;
        if (bVar != null) {
            bVar.a(filterWord.getOptions());
        }
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        View view = this.e;
        if (view != null) {
            view.setVisibility(0);
        }
        TTDislikeListView tTDislikeListView = this.f1563b;
        if (tTDislikeListView != null) {
            tTDislikeListView.setVisibility(8);
        }
        TTDislikeListView tTDislikeListView2 = this.c;
        if (tTDislikeListView2 != null) {
            tTDislikeListView2.setVisibility(0);
        }
    }
}
