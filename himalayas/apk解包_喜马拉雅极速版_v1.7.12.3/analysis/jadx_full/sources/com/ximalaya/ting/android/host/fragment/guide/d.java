package com.ximalaya.ting.android.host.fragment.guide;

import android.support.v4.app.Fragment;
import android.support.v4.app.j;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.ximalaya.ting.android.host.adapter.a {
    private GuideUserForYuzhuangItemFramgment.a bHX;

    @Override // com.ximalaya.ting.android.host.adapter.a, android.support.v4.view.o
    public int getCount() {
        return 3;
    }

    public d(j jVar) {
        super(jVar);
    }

    public void a(GuideUserForYuzhuangItemFramgment.a aVar) {
        this.bHX = aVar;
    }

    @Override // com.ximalaya.ting.android.host.adapter.a, android.support.v4.app.n
    public Fragment bi(int i) {
        GuideUserForYuzhuangItemFramgment guideUserForYuzhuangItemFramgmentJR = GuideUserForYuzhuangItemFramgment.jR(i);
        guideUserForYuzhuangItemFramgmentJR.a(this.bHX);
        return guideUserForYuzhuangItemFramgmentJR;
    }
}
