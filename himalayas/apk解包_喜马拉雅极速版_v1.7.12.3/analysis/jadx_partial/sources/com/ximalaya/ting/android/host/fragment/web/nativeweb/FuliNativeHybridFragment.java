package com.ximalaya.ting.android.host.fragment.web.nativeweb;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.configurecenter.base.IConfigureCenter;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.hybrid.PullToRefreshHybridView;
import com.ximalaya.ting.android.host.manager.l.j;
import com.ximalaya.ting.android.hybridview.HybridContainerView;
import com.ximalaya.ting.android.hybridview.HybridView;
import com.ximalaya.ting.android.hybridview.view.DefaultPageTipView;

/* JADX INFO: loaded from: classes2.dex */
public class FuliNativeHybridFragment extends NativeHybridFragment implements IConfigureCenter.ConfigFetchCallback {
    public static String bKZ = "-1";
    private boolean bLa = false;
    private boolean bLb = false;
    private boolean bLc = false;
    private Runnable bLd = new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.FuliNativeHybridFragment.1
        @Override // java.lang.Runnable
        public void run() {
            if (FuliNativeHybridFragment.this.bLb) {
                return;
            }
            com.ximalaya.ting.android.host.c.e.log("福利页===超时了===");
            FuliNativeHybridFragment.this.OO();
        }
    };

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nj() {
        return false;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
    public void onRequestError() {
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.ximalaya.ting.android.configurecenter.d.Hu().registerConfigFetchCallback(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment, com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        super.loadData();
        OL();
    }

    private void OL() {
        if (bKZ.equals(getUrl())) {
            try {
                com.ximalaya.ting.android.xmutil.d.d("福利页面", "链接为空了====请求一次配置中心");
                com.ximalaya.ting.android.configurecenter.d.Hu().update(this.mActivity, "ximalaya_lite");
            } catch (com.ximalaya.ting.android.configurecenter.a.c e) {
                e.printStackTrace();
                com.ximalaya.ting.android.xmutil.d.d("福利页面", "链接为空了====error");
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment, com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.hybrid.HybridBaseFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        super.B(bundle);
        OM();
    }

    private void OM() {
        HybridView hybridViewPt = Pt();
        if (hybridViewPt == null) {
            return;
        }
        hybridViewPt.setTipViewListener(new HybridContainerView.a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.FuliNativeHybridFragment.2
            @Override // com.ximalaya.ting.android.hybridview.HybridContainerView.a
            public void a(int i, DefaultPageTipView defaultPageTipView) {
            }

            @Override // com.ximalaya.ting.android.hybridview.HybridContainerView.a
            public void a(DefaultPageTipView defaultPageTipView) {
            }

            @Override // com.ximalaya.ting.android.hybridview.HybridContainerView.a
            public void a(int i, String str, DefaultPageTipView defaultPageTipView) {
                TextView backBtn;
                if (defaultPageTipView == null || (backBtn = defaultPageTipView.getBackBtn()) == null) {
                    return;
                }
                backBtn.setVisibility(8);
                TextView tipBtn = defaultPageTipView.getTipBtn();
                if (tipBtn == null) {
                    return;
                }
                tipBtn.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_bg_rect_stroke_0d000000_radius_4);
                tipBtn.setText("点击重试");
                tipBtn.setTextColor(android.support.v4.content.a.m(FuliNativeHybridFragment.this.mActivity, com.ximalaya.ting.android.host.a.b.host_color_666666));
                ViewGroup.LayoutParams layoutParams = tipBtn.getLayoutParams();
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.gravity = 17;
                    layoutParams2.weight = 0.0f;
                    layoutParams2.leftMargin = 0;
                    layoutParams2.rightMargin = 0;
                    layoutParams2.width = com.ximalaya.ting.android.framework.g.b.d(FuliNativeHybridFragment.this.mActivity, 120.0f);
                    layoutParams2.height = com.ximalaya.ting.android.framework.g.b.d(FuliNativeHybridFragment.this.mActivity, 40.0f);
                    tipBtn.setLayoutParams(layoutParams2);
                }
            }
        });
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
    public void onUpdateSuccess() {
        if (this.bLa) {
            return;
        }
        String string = com.ximalaya.ting.android.configurecenter.d.Hu().getString("ximalaya_lite", "taskCenterUrl", bKZ);
        if (TextUtils.isEmpty(string) || bKZ.equals(string)) {
            return;
        }
        this.bLa = true;
        com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(this);
        setUrl(string);
        j(new Runnable() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.FuliNativeHybridFragment.3
            @Override // java.lang.Runnable
            public void run() {
                FuliNativeHybridFragment.this.loadData();
            }
        });
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment, com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        OL();
        if (this.bLc && gF(getUrl())) {
            a(BaseFragment.a.LOADING);
            loadData();
        }
        j.Wl().ei(true);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment, com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        j.Wl().ei(false);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        j.Wl().ei(false);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.ximalaya.ting.android.configurecenter.d.Hu().unRegisterConfigFetchCallback(this);
    }

    public void ON() {
        PullToRefreshHybridView pullToRefreshHybridViewPs = Ps();
        if (pullToRefreshHybridViewPs != null) {
            pullToRefreshHybridViewPs.setVisibility(0);
            a(BaseFragment.a.OK);
            this.bLc = false;
        }
    }

    public void OO() {
        PullToRefreshHybridView pullToRefreshHybridViewPs = Ps();
        if (pullToRefreshHybridViewPs != null) {
            pullToRefreshHybridViewPs.setVisibility(4);
            a(BaseFragment.a.NETWOEKERROR);
            this.bLc = true;
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment, com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        OR();
        j.Wl().ei(false);
    }

    public void gD(String str) {
        com.ximalaya.ting.android.host.c.e.log("福利页===loadPageFinished===");
        if (gF(str)) {
            OR();
            ON();
        }
    }

    public void gE(String str) {
        com.ximalaya.ting.android.host.c.e.log("福利页===loadPageStart===");
        if (gF(str)) {
            OQ();
        }
    }

    public void OP() {
        com.ximalaya.ting.android.host.c.e.log("福利页===loadPageReceivedError===");
    }

    private boolean gF(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http") || str.startsWith("https");
    }

    private void OQ() {
        OR();
        this.bLb = false;
        com.ximalaya.ting.android.host.manager.p.a.d(this.bLd, 8000L);
        com.ximalaya.ting.android.host.c.e.log("福利页===startTimeOutTimer===");
    }

    private void OR() {
        com.ximalaya.ting.android.host.c.e.log("福利页===stopTimeOutTimer===");
        this.bLb = true;
        com.ximalaya.ting.android.host.manager.p.a.removeCallbacks(this.bLd);
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment
    public com.ximalaya.ting.android.host.fragment.web.a.c OS() {
        return new a(this);
    }
}
