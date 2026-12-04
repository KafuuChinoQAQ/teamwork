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
import com.bytedance.sdk.openadsdk.utils.ai;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class TopLayout1 extends FrameLayout implements a<TopLayout1> {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f1551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f1552b;
    private TextView c;
    private boolean d;
    private k e;
    private boolean f;
    private b g;

    public class AjcClosure1 extends org.a.b.a.a {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.a.b.a.a
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            return TopLayout1.inflate_aroundBody0((TopLayout1) objArr2[0], (LayoutInflater) objArr2[1], org.a.b.a.b.bM(objArr2[2]), (ViewGroup) objArr2[3], org.a.b.a.b.bO(objArr2[4]), (org.a.a.a) objArr2[5]);
        }
    }

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("TopLayout1.java", TopLayout1.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup:boolean", "resource:root:attachToRoot", "", "android.view.View"), 53);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setShowDislike(boolean z) {
    }

    public TopLayout1(Context context) {
        this(context, null);
    }

    public TopLayout1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TopLayout1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public TopLayout1 a(boolean z, k kVar) {
        int iF;
        this.d = z;
        this.e = kVar;
        if (this.d) {
            iF = ab.f(getContext(), "tt_top_reward_1");
        } else {
            iF = ab.f(getContext(), "tt_top_full_1");
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        if (this.d) {
            this.f1551a = (TextView) findViewById(ab.e(getContext(), "tt_top_countdown"));
            this.f1552b = (ImageView) findViewById(ab.e(getContext(), "tt_top_mute"));
            this.c = (TextView) findViewById(ab.e(getContext(), "tt_top_skip"));
        } else {
            this.f1551a = (TextView) findViewById(ab.e(getContext(), "tt_top_countdown"));
            this.f1552b = (ImageView) findViewById(ab.e(getContext(), "tt_top_mute"));
            this.c = (TextView) findViewById(ab.e(getContext(), "tt_top_skip"));
        }
        c();
        return this;
    }

    static final View inflate_aroundBody0(TopLayout1 topLayout1, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup, z);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayout1$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayout1$1$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("TopLayout1.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.reward.top.TopLayout1$1", "android.view.View", "arg0", "", "void"), 76);
        }

        AnonymousClass1() {
        }

        static final void onClick_aroundBody0(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            TopLayout1 topLayout1 = TopLayout1.this;
            topLayout1.f = !topLayout1.f;
            TopLayout1.this.f1552b.setImageResource(TopLayout1.this.f ? ab.d(TopLayout1.this.getContext(), "tt_mute") : ab.d(TopLayout1.this.getContext(), "tt_unmute"));
            if (TopLayout1.this.g != null) {
                TopLayout1.this.g.b(view);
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
        ImageView imageView = this.f1552b;
        if (imageView != null) {
            imageView.setOnClickListener(new AnonymousClass1());
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setOnClickListener(new AnonymousClass2());
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayout1$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.reward.top.TopLayout1$2$AjcClosure1 */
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
            org.a.b.b.b bVar = new org.a.b.b.b("TopLayout1.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.bytedance.sdk.openadsdk.component.reward.top.TopLayout1$2", "android.view.View", "arg0", "", "void"), 90);
        }

        AnonymousClass2() {
        }

        static final void onClick_aroundBody0(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (TopLayout1.this.g != null) {
                TopLayout1.this.g.a(view);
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
        ImageView imageView = this.f1552b;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setSoundMute(boolean z) {
        this.f = z;
        this.f1552b.setImageResource(this.f ? ab.d(getContext(), "tt_mute") : ab.d(getContext(), "tt_unmute"));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void setShowCountDown(boolean z) {
        TextView textView = this.f1551a;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.a
    public void a(CharSequence charSequence, CharSequence charSequence2) {
        if (this.f1551a != null && !TextUtils.isEmpty(charSequence)) {
            this.f1551a.setText(charSequence);
        }
        if (this.c == null || TextUtils.isEmpty(charSequence2)) {
            return;
        }
        this.c.setText(charSequence2);
        if (this.d) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        layoutParams.width = charSequence2.length() <= 2 ? (int) ai.a(getContext(), 53.0f) : (int) ai.a(getContext(), 96.0f);
        this.c.setLayoutParams(layoutParams);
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
        ImageView imageView = this.f1552b;
        if (imageView != null) {
            imageView.performClick();
        }
    }
}
