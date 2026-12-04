package com.ximalaya.ting.lite.main.base;

import android.support.v4.app.FragmentActivity;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.view.f;
import com.ximalaya.ting.android.host.view.other.RichWebView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseImageViewerFragment extends BaseFragment2 implements RichWebView.c {
    private f djH;

    public BaseImageViewerFragment() {
    }

    public BaseImageViewerFragment(boolean z, int i, SlideView.a aVar) {
        super(z, i, aVar);
    }

    @Override // com.ximalaya.ting.android.host.view.other.RichWebView.c
    public final void e(List<f.c> list, int i) {
        FragmentActivity fragmentActivityEY = eY();
        if (fragmentActivityEY == null) {
            return;
        }
        if (this.djH == null) {
            this.djH = new f(fragmentActivityEY);
        }
        this.djH.ak(list);
        this.djH.f(i, getView());
    }
}
