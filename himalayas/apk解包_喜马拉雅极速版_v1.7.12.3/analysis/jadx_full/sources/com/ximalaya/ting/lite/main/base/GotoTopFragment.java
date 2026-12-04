package com.ximalaya.ting.lite.main.base;

import android.view.View;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.b.g;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GotoTopFragment extends BaseFragmentInMain {
    private g.a dhn;

    public abstract void avW();

    public GotoTopFragment() {
        this.dhn = new AnonymousClass1();
    }

    public GotoTopFragment(boolean z, SlideView.a aVar) {
        super(z, aVar);
        this.dhn = new AnonymousClass1();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (Nz() != null) {
            Nz().a(this.dhn);
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (Nz() != null) {
            Nz().b(this.dhn);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.lite.main.base.GotoTopFragment$1, reason: invalid class name */
    class AnonymousClass1 implements g.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("GotoTopFragment.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.lite.main.base.GotoTopFragment$1", "android.view.View", "v", "", "void"), 60);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (GotoTopFragment.this.IH()) {
                GotoTopFragment.this.avW();
            }
        }

        @Override // com.ximalaya.ting.android.host.b.g.a
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            boolean z = this instanceof View.OnClickListener;
            if (z) {
                PluginAgent.aspectOf().onClick(aVarA);
            }
            if (z) {
                f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            } else {
                a(this, view, aVarA);
            }
        }
    }
}
