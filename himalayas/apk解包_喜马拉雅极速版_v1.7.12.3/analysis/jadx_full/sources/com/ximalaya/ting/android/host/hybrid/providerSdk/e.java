package com.ximalaya.ting.android.host.hybrid.providerSdk;

import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.l;
import com.ximalaya.ting.android.hybridview.p;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.hybridview.a {
    @Override // com.ximalaya.ting.android.hybridview.a, com.ximalaya.ting.android.hybridview.n
    public String b(l lVar, String str) {
        Component comp;
        if ((lVar instanceof p) && (comp = ((p) lVar).getComp()) != null) {
            return comp.getID();
        }
        return super.b(lVar, str);
    }

    @Override // com.ximalaya.ting.android.hybridview.a, com.ximalaya.ting.android.hybridview.n
    public void c(l lVar) {
        super.c(lVar);
        NativeHybridFragment nativeHybridFragment = (NativeHybridFragment) lVar.getAttachFragment();
        if (nativeHybridFragment != null) {
            nativeHybridFragment.Pa();
            nativeHybridFragment.dD(false);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.a, com.ximalaya.ting.android.hybridview.n
    public void d(l lVar) {
        super.d(lVar);
        NativeHybridFragment nativeHybridFragment = (NativeHybridFragment) lVar.getAttachFragment();
        if (nativeHybridFragment != null) {
            nativeHybridFragment.Pi();
            nativeHybridFragment.dD(true);
        }
    }
}
