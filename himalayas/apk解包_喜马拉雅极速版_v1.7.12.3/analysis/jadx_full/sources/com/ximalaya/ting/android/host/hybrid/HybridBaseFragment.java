package com.ximalaya.ting.android.host.hybrid;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.c.o;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.hybrid.provider.ui.DefaultTitleView;
import com.ximalaya.ting.android.host.hybrid.provider.ui.fadetitle.DefaultFadeTitleView;
import com.ximalaya.ting.android.hybridview.f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HybridBaseFragment extends BaseFragment2 {
    private static Context context = MainApplication.getMyApplicationContext();
    protected DefaultTitleView bMf;
    protected DefaultFadeTitleView bMg;
    protected View bMh;
    private boolean bMi;
    private int bMj;
    private int bMk;
    protected boolean bMl;
    protected boolean bMm;
    protected boolean bMn;
    protected int bMo;
    protected boolean bMp;
    protected boolean bMq;
    protected View bMr;
    protected boolean bMs;

    protected abstract View a(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public HybridBaseFragment() {
        this.bMj = 0;
        this.bMk = 0;
        this.bMo = -1;
        this.bMp = false;
        this.bMq = false;
    }

    public HybridBaseFragment(boolean z, int i, SlideView.a aVar, boolean z2) {
        super(z, i, aVar, z2);
        this.bMj = 0;
        this.bMk = 0;
        this.bMo = -1;
        this.bMp = false;
        this.bMq = false;
    }

    private void de(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (!m.but || view == null || (layoutParams = view.getLayoutParams()) == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        layoutParams.height += com.ximalaya.ting.android.framework.g.b.cq(context);
        view.setLayoutParams(layoutParams);
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + com.ximalaya.ting.android.framework.g.b.cq(context), view.getPaddingRight(), view.getPaddingBottom());
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        this.bMh = findViewById(com.ximalaya.ting.android.host.a.e.statusBarSpace);
        if (this.bMh == null) {
            return;
        }
        jW((this.bMl || this.bMm || this.bMn) ? 8 : 0);
        Pn();
    }

    private void Pn() {
        if (this.bMo == -1) {
            return;
        }
        if (this.bMi) {
            this.bMg.findViewById(com.ximalaya.ting.android.host.a.e.comp_fade_actionbar).setBackgroundColor(this.bMo);
        } else {
            this.bMf.findViewById(com.ximalaya.ting.android.host.a.e.comp_actionbar).setBackgroundColor(this.bMo);
        }
    }

    protected void dE(boolean z) {
        this.bMi = z;
        if (this.bMi) {
            this.bMj = f.aC("component_actionbar_for_fade", "layout");
            this.bMk = f.aC("component_content_for_fade", "layout");
        } else {
            this.bMj = f.aC("component_actionbar", "layout");
            this.bMk = f.aC("component_content", "layout");
        }
    }

    protected boolean Po() {
        return this.bMi;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public int Iy() {
        int i = this.bMk;
        return i == 0 ? f.aC("component_content", "layout") : i;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Exception {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        try {
            View viewA = a(layoutInflater, viewGroup);
            if (viewA == null) {
                k(new Exception("contentView == null"));
                return null;
            }
            if (this.bMi) {
                this.bMg = (DefaultFadeTitleView) viewOnCreateView.findViewById(f.aC("comp_fade_titleview", "id"));
                this.bMg.a(f.aC("component_actionbar_for_fade", "layout"), "", true, this);
                de(this.bMg);
                this.bMg.setVisibility(0);
                FrameLayout frameLayout = (FrameLayout) viewOnCreateView.findViewById(f.aC("comp_content_fade", "id"));
                frameLayout.addView(viewA, 0, new FrameLayout.LayoutParams(-1, -1));
                this.bMr = frameLayout;
            } else {
                this.bMf = (DefaultTitleView) viewOnCreateView.findViewById(f.aC("comp_titleview", "id"));
                this.bMf.a(f.aC("component_actionbar", "layout"), "", this);
                de(this.bMf);
                this.bMf.setVisibility(0);
                LinearLayout linearLayout = (LinearLayout) viewOnCreateView.findViewById(f.aC("comp_content", "id"));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
                layoutParams.weight = 1.0f;
                linearLayout.addView(viewA, layoutParams);
                this.bMr = linearLayout;
            }
            return viewOnCreateView;
        } catch (Exception e) {
            e.printStackTrace();
            k(e);
            return null;
        }
    }

    private void k(Exception exc) {
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
            throw new RuntimeException(exc);
        }
        o.O("Hybrid", exc.getMessage() + Constants.ACCEPT_TIME_SEPARATOR_SP + exc.getCause());
        this.bMq = true;
    }

    protected void Pp() {
        if (eY() != null) {
            if (eY().getClass().getName().contains("MainActivity")) {
                finish();
            } else {
                eY().finish();
            }
        }
    }

    private void jW(int i) {
        View view;
        View view2;
        boolean z = i == 0;
        if (this.bMi) {
            this.bMg.setVisibility(i);
            if (!this.bMm || z || (view2 = this.bMh) == null || this.bMn) {
                return;
            }
            view2.setVisibility(0);
            de(this.bMh);
            return;
        }
        this.bMf.setVisibility(i);
        if (!this.bMm || z || (view = this.bMh) == null || this.bMn) {
            return;
        }
        view.setVisibility(0);
        de(this.bMh);
    }

    protected void Pq() {
        if (eY() == null || getView() == null) {
            return;
        }
        ((InputMethodManager) eY().getSystemService("input_method")).hideSoftInputFromWindow(getView().getWindowToken(), 0);
    }
}
