package com.ximalaya.ting.lite.adapter;

import android.support.v4.app.Fragment;
import com.ximalaya.ting.lite.fragment.base.BaseSearchSubFragment;
import com.ximalaya.ting.lite.fragment.base.j;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c extends com.ximalaya.ting.android.framework.adapter.c {
    private j ddD;

    public c(android.support.v4.app.j jVar, List<com.ximalaya.ting.android.framework.adapter.c.a> list) {
        super(jVar, list);
    }

    @Override // com.ximalaya.ting.android.framework.adapter.c, android.support.v4.app.n
    public Fragment bi(int i) {
        Fragment fragmentBi = super.bi(i);
        if (fragmentBi != null && (fragmentBi instanceof BaseSearchSubFragment)) {
            BaseSearchSubFragment baseSearchSubFragment = (BaseSearchSubFragment) fragmentBi;
            baseSearchSubFragment.a(this.ddD);
            baseSearchSubFragment.a(i, baseSearchSubFragment);
        }
        return fragmentBi;
    }

    public void a(j jVar) {
        this.ddD = jVar;
    }
}
