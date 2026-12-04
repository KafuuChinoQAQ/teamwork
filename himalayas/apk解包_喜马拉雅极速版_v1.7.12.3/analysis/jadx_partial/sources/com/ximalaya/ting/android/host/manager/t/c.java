package com.ximalaya.ting.android.host.manager.t;

import android.os.Bundle;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.opensdk.model.PlayableModel;

/* JADX INFO: loaded from: classes2.dex */
public class c implements a {
    public Class Ud() {
        try {
            return i.UU().UE().Ud();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ximalaya.ting.android.host.manager.t.a
    public BaseFragment a(PlayableModel playableModel, Bundle bundle) {
        try {
            BaseFragment baseFragment = (BaseFragment) i.UU().UE().Ud().newInstance();
            baseFragment.bse = 29;
            baseFragment.setArguments(bundle);
            return baseFragment;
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
