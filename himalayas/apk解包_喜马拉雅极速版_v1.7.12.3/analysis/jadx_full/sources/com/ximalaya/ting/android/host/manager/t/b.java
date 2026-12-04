package com.ximalaya.ting.android.host.manager.t;

import android.os.Bundle;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;

/* JADX INFO: loaded from: classes2.dex */
public class b implements a {
    public Class Ud() {
        try {
            return i.UU().UE().kn(37);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.t.a
    public BaseFragment a(PlayableModel playableModel, Bundle bundle) {
        try {
            return i.UU().UE().Uf();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.t.a
    public boolean a(BaseFragment baseFragment, PlayableModel playableModel, Bundle bundle) {
        return baseFragment != null && baseFragment.getClass() == Ud();
    }
}
