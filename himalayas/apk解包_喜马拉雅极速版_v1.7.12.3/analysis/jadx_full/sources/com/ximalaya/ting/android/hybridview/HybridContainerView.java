package com.ximalaya.ting.android.hybridview;

import android.content.Context;
import android.content.Intent;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ximalaya.ting.android.hybridview.component.CompPage;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.view.DefaultPageTipView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.lang.ref.WeakReference;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HybridContainerView extends FrameLayout implements p {
    private WeakReference<Fragment> cEg;
    private WeakReference<FragmentActivity> cEh;
    private Boolean cEi;
    private c.b cEj;
    private com.ximalaya.ting.android.hybridview.view.f cEk;
    private DefaultPageTipView cEl;
    private a cEm;

    public interface a {
        void a(int i, DefaultPageTipView defaultPageTipView);

        void a(int i, String str, DefaultPageTipView defaultPageTipView);

        void a(DefaultPageTipView defaultPageTipView);
    }

    protected abstract void reload();

    public HybridContainerView(Context context) {
        super(context);
        this.cEi = false;
    }

    public HybridContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cEi = false;
    }

    public HybridContainerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cEi = false;
    }

    public void a(Fragment fragment, c.b bVar) {
        if (bVar == null || fragment == null) {
            throw new IllegalArgumentException();
        }
        this.cEg = new WeakReference<>(fragment);
        FragmentActivity fragmentActivityEY = fragment.eY();
        if (fragmentActivityEY != null) {
            this.cEh = new WeakReference<>(fragmentActivityEY);
        }
        this.cEj = bVar;
        this.cEi = true;
    }

    public boolean aiT() {
        return this.cEi.booleanValue();
    }

    @Override // com.ximalaya.ting.android.hybridview.p, com.ximalaya.ting.android.hybridview.l
    public final void a(q qVar) {
        this.cEj.a(qVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public final void b(q qVar) {
        this.cEj.b(qVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public void d(boolean z, String str) {
        this.cEj.c(z, str);
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public final void eN(boolean z) {
        this.cEj.dF(z);
    }

    public View getContentView() {
        return this.cEj.getContentView();
    }

    @Override // com.ximalaya.ting.android.hybridview.l
    public final Set<q> getLifeCycleListeners() {
        return this.cEj.getLifeCycleListeners();
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public void a(Intent intent, p.a aVar) {
        try {
            this.cEj.a(intent, aVar);
        } catch (Exception unused) {
            Log.e(HybridView.TAG, "start new Page error!!!");
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public z n(Intent intent) {
        try {
            return this.cEj.n(intent);
        } catch (Exception unused) {
            Log.e(HybridView.TAG, "start Activity error!!!");
            return z.g(-1L, "cannot open page");
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public void eA(String str) {
        try {
            this.cEj.eA(str);
        } catch (Exception unused) {
            Log.e(HybridView.TAG, "post message error!!!");
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.p, com.ximalaya.ting.android.hybridview.l
    public final FragmentActivity getActivityContext() {
        if (this.cEi.booleanValue()) {
            return getAttachActivity();
        }
        if (FragmentActivity.class.isInstance(getContext())) {
            return (FragmentActivity) getContext();
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public final com.ximalaya.ting.android.hybridview.view.h getTitleView() {
        c.b bVar = this.cEj;
        if (bVar == null) {
            throw new IllegalStateException("attach ContainerEventHandler first!");
        }
        return bVar.getTitleView();
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public void close() {
        c.b bVar = this.cEj;
        if (bVar == null) {
            throw new IllegalStateException("attach ContainerEventHandler first!");
        }
        bVar.close();
    }

    @Override // com.ximalaya.ting.android.hybridview.p, com.ximalaya.ting.android.hybridview.l
    public final boolean aiU() {
        return c.L(getAttachFragment());
    }

    protected FragmentActivity getAttachActivity() {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        WeakReference<FragmentActivity> weakReference = this.cEh;
        if (weakReference != null && (fragmentActivity = weakReference.get()) != null) {
            return fragmentActivity;
        }
        WeakReference<Fragment> weakReference2 = this.cEg;
        if (weakReference2 == null || (fragment = weakReference2.get()) == null) {
            return null;
        }
        return fragment.eY();
    }

    @Override // com.ximalaya.ting.android.hybridview.p, com.ximalaya.ting.android.hybridview.l
    public final Fragment getAttachFragment() {
        Fragment fragment;
        WeakReference<Fragment> weakReference = this.cEg;
        if (weakReference == null || (fragment = weakReference.get()) == null) {
            return null;
        }
        return fragment;
    }

    protected final void setJsReady(boolean z) {
        c.b bVar = this.cEj;
        if (bVar != null) {
            bVar.dH(z);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.HybridContainerView$1, reason: invalid class name */
    class AnonymousClass1 implements com.ximalaya.ting.android.hybridview.view.f {
        @Override // com.ximalaya.ting.android.hybridview.view.f
        public void a(Component component, CompPage compPage, View.OnClickListener onClickListener) {
        }

        AnonymousClass1() {
        }

        @Override // com.ximalaya.ting.android.hybridview.view.f
        public void showLoading() {
            if (HybridContainerView.this.cEl != null) {
                HybridContainerView.this.cEl.showLoading();
            }
            if (HybridContainerView.this.cEm != null) {
                HybridContainerView.this.cEm.a(HybridContainerView.this.cEl);
            }
        }

        @Override // com.ximalaya.ting.android.hybridview.view.f
        public void F(int i, String str) {
            if (HybridContainerView.this.cEl != null) {
                HybridContainerView.this.cEl.F(i, str);
            }
            if (HybridContainerView.this.cEm != null) {
                HybridContainerView.this.cEm.a(HybridContainerView.this.cEl);
            }
        }

        @Override // com.ximalaya.ting.android.hybridview.view.f
        public void n(int i, long j) {
            if (HybridContainerView.this.cEl != null) {
                HybridContainerView.this.cEl.n(i, j);
            }
        }

        @Override // com.ximalaya.ting.android.hybridview.view.f
        public void dJ(int i) {
            if (HybridContainerView.this.cEl != null) {
                HybridContainerView.this.cEl.dJ(i);
            }
            if (HybridContainerView.this.cEm != null) {
                HybridContainerView.this.cEm.a(i, HybridContainerView.this.cEl);
            }
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.HybridContainerView$1$1, reason: invalid class name and collision with other inner class name */
        class ViewOnClickListenerC02661 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("HybridContainerView.java", ViewOnClickListenerC02661.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.hybridview.HybridContainerView$1$1", "android.view.View", "v", "", "void"), 277);
            }

            ViewOnClickListenerC02661() {
            }

            static final void a(ViewOnClickListenerC02661 viewOnClickListenerC02661, View view, org.a.a.a aVar) {
                Log.d(HybridView.TAG, "set click retry");
                AnonymousClass1.this.showLoading();
                HybridContainerView.this.reload();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        @Override // com.ximalaya.ting.android.hybridview.view.f
        public void j(String str, int i, int i2) {
            if (HybridContainerView.this.cEl != null) {
                HybridContainerView.this.cEl.a(str, i == 0 ? null : new ViewOnClickListenerC02661(), new AnonymousClass2(), i2);
            }
            if (HybridContainerView.this.cEm != null) {
                HybridContainerView.this.cEm.a(i2, str, HybridContainerView.this.cEl);
            }
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.HybridContainerView$1$2, reason: invalid class name */
        class AnonymousClass2 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("HybridContainerView.java", AnonymousClass2.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.hybridview.HybridContainerView$1$2", "android.view.View", "v", "", "void"), 285);
            }

            AnonymousClass2() {
            }

            static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
                HybridContainerView.this.close();
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }

        @Override // com.ximalaya.ting.android.hybridview.view.f
        public void aiV() {
            if (HybridContainerView.this.cEl != null) {
                HybridContainerView.this.cEl.aiV();
            }
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public com.ximalaya.ting.android.hybridview.view.f getTipView() {
        if (this.cEk == null) {
            this.cEk = new AnonymousClass1();
            DefaultPageTipView defaultPageTipView = new DefaultPageTipView(getContext());
            addView(defaultPageTipView, new FrameLayout.LayoutParams(-1, -1));
            defaultPageTipView.dJ(200);
            this.cEl = defaultPageTipView;
        }
        return this.cEk;
    }

    public void setTipViewListener(a aVar) {
        this.cEm = aVar;
    }
}
