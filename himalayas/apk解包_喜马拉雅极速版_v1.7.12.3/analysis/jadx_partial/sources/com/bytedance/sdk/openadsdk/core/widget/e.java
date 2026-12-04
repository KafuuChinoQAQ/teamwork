package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.e.r;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f1933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f1934b;
    private Context c;
    private com.bytedance.sdk.openadsdk.core.video.nativevideo.d d;
    private b e;
    private boolean f = false;
    private r g;
    private ViewStub h;
    private View i;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return e.inflate_aroundBody0((e) objArr2[0], (LayoutInflater) objArr2[1], org.a.b.a.b.bM(objArr2[2]), (ViewGroup) objArr2[3], org.a.b.a.b.bO(objArr2[4]), (org.a.a.a) objArr2[5]);
        }
    }

    public enum a {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    public interface b {
        boolean h();

        void j();
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("VideoTrafficTipLayout.java", e.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 58);
    }

    public void a(Context context, View view) {
        if (context == null || !(view instanceof ViewGroup)) {
            return;
        }
        this.i = view;
        this.c = n.a().getApplicationContext();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int iF = ab.f(context, "tt_video_traffic_tip");
        ViewGroup viewGroup = (ViewGroup) view;
        this.h = (ViewStub) ((View) com.ximalaya.a.c.Hm().a(new AjcClosure1(new Object[]{this, layoutInflaterFrom, org.a.b.a.b.pc(iF), viewGroup, org.a.b.a.b.gJ(true), org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) layoutInflaterFrom, new Object[]{org.a.b.a.b.pc(iF), viewGroup, org.a.b.a.b.gJ(true)})}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING))).findViewById(ab.e(context, "tt_video_traffic_tip_layout_viewStub"));
    }

    static final View inflate_aroundBody0(e eVar, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    private void b(Context context, View view) {
        ViewStub viewStub;
        if (context == null || view == null || (viewStub = this.h) == null || viewStub.getParent() == null || this.f1933a != null) {
            return;
        }
        this.h.inflate();
        this.f1933a = view.findViewById(ab.e(context, "tt_video_traffic_tip_layout"));
        this.f1934b = (TextView) view.findViewById(ab.e(context, "tt_video_traffic_tip_tv"));
        view.findViewById(ab.e(context, "tt_video_traffic_continue_play_btn")).setOnClickListener(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.e$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.widget.e$1$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("VideoTrafficTipLayout.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.core.widget.e$1", "android.view.View", "arg0", "", "void"), 73);
        }

        AnonymousClass1() {
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            e.this.c();
            if (e.this.d != null) {
                e.this.d.a(a.START_VIDEO, (String) null);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void a(com.bytedance.sdk.openadsdk.core.video.nativevideo.d dVar, b bVar) {
        this.e = bVar;
        this.d = dVar;
    }

    private void b() {
        this.g = null;
    }

    public boolean a(int i, r rVar) {
        Context context = this.c;
        if (context == null || rVar == null) {
            return true;
        }
        b(context, this.i);
        this.g = rVar;
        switch (i) {
            case 1:
            case 2:
                return a(i);
            default:
                return true;
        }
    }

    private boolean a(int i) {
        b bVar;
        if (a() || this.f) {
            return true;
        }
        if (this.d != null && (bVar = this.e) != null) {
            if (bVar.h()) {
                this.d.e(null, null);
            }
            this.d.a(a.PAUSE_VIDEO, (String) null);
        }
        a(this.g, true);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.c == null) {
            return;
        }
        d();
    }

    public void a(boolean z) {
        if (z) {
            b();
        }
        d();
    }

    public boolean a() {
        View view = this.f1933a;
        return view != null && view.getVisibility() == 0;
    }

    private void d() {
        View view = this.f1933a;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private void a(r rVar, boolean z) {
        View view;
        String str;
        View view2;
        if (rVar == null || (view = this.f1933a) == null || this.c == null || view.getVisibility() == 0) {
            return;
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.j();
        }
        double dC = rVar.c();
        Double.isNaN(dC);
        int iCeil = (int) Math.ceil((dC * 1.0d) / 1048576.0d);
        if (z) {
            str = ab.a(this.c, "tt_video_without_wifi_tips") + iCeil + ab.a(this.c, "tt_video_bytesize_MB") + ab.a(this.c, "tt_video_bytesize");
        } else {
            str = ab.a(this.c, "tt_video_without_wifi_tips") + ab.a(this.c, "tt_video_bytesize");
        }
        ai.a(this.f1933a, 0);
        ai.a(this.f1934b, str);
        if (!ai.c(this.f1933a) || (view2 = this.f1933a) == null) {
            return;
        }
        view2.bringToFront();
    }
}
