package com.bytedance.sdk.openadsdk.core;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes.dex */
public class l extends Dialog {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f1768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1769b;
    private ImageView c;
    private ImageView d;
    private ImageView e;
    private TextView f;
    private FrameLayout g;
    private a h;
    private boolean i;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return l.inflate_aroundBody0((l) objArr2[0], (LayoutInflater) objArr2[1], org.a.b.a.b.bM(objArr2[2]), (ViewGroup) objArr2[3], (org.a.a.a) objArr2[4]);
        }
    }

    public interface a {
        void a(View view);

        void a(ImageView imageView, ImageView imageView2, FrameLayout frameLayout);
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("InsertAdDialog.java", l.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 65);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    public l(Context context) {
        this(context, 0);
    }

    public l(Context context, int i) {
        super(context, i == 0 ? ab.g(context, "tt_wg_insert_dialog") : i);
        this.i = false;
        this.f1769b = context;
    }

    public void a(boolean z, a aVar) {
        this.i = z;
        this.h = aVar;
        a();
        a aVar2 = this.h;
        if (aVar2 != null) {
            aVar2.a(this.c, this.d, this.g);
        }
    }

    private void a() {
        setCancelable(false);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1769b);
        int iF = ab.f(this.f1769b, "tt_insert_ad_layout");
        this.f1768a = (View) com.ximalaya.a.c.Hm().a(new AjcClosure1(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(iF), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflaterFrom, org.a.b.a.b.pc(iF), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
        setContentView(this.f1768a);
        this.c = (ImageView) this.f1768a.findViewById(ab.e(this.f1769b, "tt_insert_ad_img"));
        this.d = (ImageView) this.f1768a.findViewById(ab.e(this.f1769b, "tt_insert_dislike_icon_img"));
        this.e = (ImageView) this.f1768a.findViewById(ab.e(this.f1769b, "tt_insert_ad_logo"));
        this.f = (TextView) this.f1768a.findViewById(ab.e(this.f1769b, "tt_insert_ad_text"));
        this.g = (FrameLayout) this.f1768a.findViewById(ab.e(this.f1769b, "tt_insert_express_ad_fl"));
        int iC = ai.c(this.f1769b);
        int i = iC / 3;
        this.c.setMaxWidth(iC);
        this.c.setMinimumWidth(i);
        this.c.setMinimumHeight(i);
        this.g.setMinimumWidth(i);
        this.g.setMinimumHeight(i);
        this.c.setVisibility(this.i ? 8 : 0);
        this.d.setVisibility(0);
        this.e.setVisibility(this.i ? 8 : 0);
        this.f.setVisibility(this.i ? 8 : 0);
        this.g.setVisibility(this.i ? 0 : 8);
        int iA = (int) ai.a(this.f1769b, 15.0f);
        ai.a(this.d, iA, iA, iA, iA);
        this.d.setOnClickListener(new AnonymousClass1());
    }

    static final View inflate_aroundBody0(l lVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.l$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.l$1$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("InsertAdDialog.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.l$1", "android.view.View", "arg0", "", "void"), 98);
        }

        AnonymousClass1() {
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (l.this.h != null) {
                l.this.h.a(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }
}
