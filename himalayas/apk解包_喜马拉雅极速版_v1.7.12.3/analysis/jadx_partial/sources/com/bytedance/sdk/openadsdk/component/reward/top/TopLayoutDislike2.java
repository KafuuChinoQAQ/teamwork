package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class TopLayoutDislike2 extends FrameLayout implements a<TopLayoutDislike2> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f1555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f1556b;
    private TextView c;
    private boolean d;
    private k e;
    private boolean f;
    private b g;
    private CharSequence h;
    private CharSequence i;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return TopLayoutDislike2.inflate_aroundBody0((TopLayoutDislike2) objArr2[0], (LayoutInflater) objArr2[1], org.a.b.a.b.bM(objArr2[2]), (ViewGroup) objArr2[3], org.a.b.a.b.bO(objArr2[4]), (org.a.a.a) objArr2[5]);
        }
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("TopLayoutDislike2.java", TopLayoutDislike2.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 52);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setShowCountDown(boolean z) {
    }

    public TopLayoutDislike2(Context context) {
        this(context, null);
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayoutDislike2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = "";
        this.i = "";
    }

    public TopLayoutDislike2 a(boolean z, k kVar) {
        this.d = z;
        this.e = kVar;
        int iF = ab.f(getContext(), "tt_top_reward_dislike_2");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.f1555a = findViewById(ab.e(getContext(), "tt_top_dislike"));
        this.f1556b = (ImageView) findViewById(ab.e(getContext(), "tt_top_mute"));
        this.c = (TextView) findViewById(ab.e(getContext(), "tt_top_skip"));
        this.c.setVisibility(0);
        this.c.setText("");
        this.c.setEnabled(false);
        this.c.setClickable(false);
        c();
        return this;
    }

    static final View inflate_aroundBody0(TopLayoutDislike2 topLayoutDislike2, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$1$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("TopLayoutDislike2.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$1", "android.view.View", "arg0", "", "void"), 73);
        }

        AnonymousClass1() {
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (TopLayoutDislike2.this.g != null) {
                TopLayoutDislike2.this.g.c(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private void c() {
        View view = this.f1555a;
        if (view != null) {
            view.setOnClickListener(new AnonymousClass1());
        }
        ImageView imageView = this.f1556b;
        if (imageView != null) {
            imageView.setOnClickListener(new AnonymousClass2());
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setOnClickListener(new AnonymousClass3());
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$2$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("TopLayoutDislike2.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$2", "android.view.View", "arg0", "", "void"), 83);
        }

        AnonymousClass2() {
        }

        static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            TopLayoutDislike2 topLayoutDislike2 = TopLayoutDislike2.this;
            topLayoutDislike2.f = !topLayoutDislike2.f;
            TopLayoutDislike2.this.f1556b.setImageResource(TopLayoutDislike2.this.f ? ab.d(TopLayoutDislike2.this.getContext(), "tt_mute") : ab.d(TopLayoutDislike2.this.getContext(), "tt_unmute"));
            if (TopLayoutDislike2.this.g != null) {
                TopLayoutDislike2.this.g.b(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$3$AjcClosure1 */
        public class AjcClosure1 extends org.a.b.a.a {
            public AjcClosure1(Object[] objArr) {
                super(objArr);
            }

            @Override // org.a.b.a.a
            public Object run(Object[] objArr) {
                Object[] objArr2 = this.state;
                AnonymousClass3.onClick_aroundBody0((AnonymousClass3) objArr2[0], (View) objArr2[1], (org.a.a.a) objArr2[2]);
                return null;
            }
        }

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("TopLayoutDislike2.java", AnonymousClass3.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2$3", "android.view.View", "arg0", "", "void"), 97);
        }

        AnonymousClass3() {
        }

        static final void onClick_aroundBody0(AnonymousClass3 anonymousClass3, View view, org.a.a.a aVar) {
            if (TopLayoutDislike2.this.g != null) {
                TopLayoutDislike2.this.g.a(view);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new AjcClosure1(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setShowSkip(boolean z) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setSkipEnable(boolean z) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setEnabled(z);
            this.c.setClickable(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setShowSound(boolean z) {
        ImageView imageView = this.f1556b;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setSoundMute(boolean z) {
        this.f = z;
        this.f1556b.setImageResource(this.f ? ab.d(getContext(), "tt_mute") : ab.d(getContext(), "tt_unmute"));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void a(CharSequence charSequence, CharSequence charSequence2) {
        if (!TextUtils.isEmpty(charSequence)) {
            this.h = charSequence;
        }
        if (!TextUtils.isEmpty(charSequence2)) {
            this.i = charSequence2;
        }
        if (this.c != null) {
            CharSequence charSequence3 = this.h;
            if (!TextUtils.isEmpty(this.i)) {
                charSequence3 = ((Object) charSequence3) + " | " + ((Object) this.i);
            }
            this.c.setText(charSequence3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setShowDislike(boolean z) {
        View view = this.f1555a;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setListener(b bVar) {
        this.g = bVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void a() {
        TextView textView = this.c;
        if (textView != null) {
            textView.performClick();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void b() {
        ImageView imageView = this.f1556b;
        if (imageView != null) {
            imageView.performClick();
        }
    }
}
