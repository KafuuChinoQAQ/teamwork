package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.e.m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.e;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.t;

/* JADX INFO: loaded from: classes.dex */
public class FullRewardExpressView extends NativeExpressView implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f1561a;

    public FullRewardExpressView(Context context, k kVar, AdSlot adSlot, String str) {
        super(context, kVar, adSlot, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void a() {
        this.o = true;
        this.m = new FrameLayout(this.f);
        addView(this.m, new FrameLayout.LayoutParams(-1, -1));
        super.a();
        this.g.setBackgroundColor(0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void b() {
        super.b();
        this.h.a((e) this);
    }

    public void setExpressVideoListenerProxy(e eVar) {
        this.f1561a = eVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.f
    public void a(m mVar) {
        if (mVar != null && mVar.a()) {
            double d = mVar.d();
            double dE = mVar.e();
            double dF = mVar.f();
            double dG = mVar.g();
            int iA = (int) ai.a(this.f, (float) d);
            int iA2 = (int) ai.a(this.f, (float) dE);
            int iA3 = (int) ai.a(this.f, (float) dF);
            int iA4 = (int) ai.a(this.f, (float) dG);
            t.b("ExpressView", "videoWidth:" + dF);
            t.b("ExpressView", "videoHeight:" + dG);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.m.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(iA3, iA4);
            }
            layoutParams.width = iA3;
            layoutParams.height = iA4;
            layoutParams.topMargin = iA2;
            layoutParams.leftMargin = iA;
            this.m.setLayoutParams(layoutParams);
            this.m.removeAllViews();
        }
        super.a(mVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(boolean z) {
        t.b("FullRewardExpressView", "onMuteVideo,mute:" + z);
        e eVar = this.f1561a;
        if (eVar != null) {
            eVar.d(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void H() {
        t.b("FullRewardExpressView", "onSkipVideo");
        e eVar = this.f1561a;
        if (eVar != null) {
            eVar.H();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void d(int i) {
        t.b("FullRewardExpressView", "onChangeVideoState,stateType:" + i);
        e eVar = this.f1561a;
        if (eVar != null) {
            eVar.d(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public long I() {
        t.b("FullRewardExpressView", "onGetCurrentPlayTime");
        e eVar = this.f1561a;
        if (eVar != null) {
            return eVar.I();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public int J() {
        t.b("FullRewardExpressView", "onGetVideoState");
        e eVar = this.f1561a;
        if (eVar != null) {
            return eVar.J();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.e
    public void K() {
        e eVar = this.f1561a;
        if (eVar != null) {
            eVar.K();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.f
    public void a(int i, i iVar) {
        if (i != -1 && iVar != null && i == 3) {
            K();
        }
        super.a(i, iVar);
    }

    public FrameLayout getVideoFrameLayout() {
        return this.m;
    }
}
