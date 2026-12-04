package com.ximalaya.ting.lite.main.base;

import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseFragmentInMain extends BaseFragment2 {
    protected boolean dkB;

    public BaseFragmentInMain() {
        this.dkB = false;
    }

    public BaseFragmentInMain(boolean z, SlideView.a aVar) {
        super(z, aVar);
        this.dkB = false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    public int Ns() {
        return com.ximalaya.ting.android.a.a.f.main_title_bar;
    }
}
