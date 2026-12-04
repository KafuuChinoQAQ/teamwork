package com.ximalaya.ting.android.framework.g;

import android.support.v4.app.Fragment;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    public static void o(Fragment fragment, boolean z) {
        android.support.v4.app.j jVarEZ;
        if (fragment == null || !fragment.isAdded() || (jVarEZ = fragment.eZ()) == null) {
            return;
        }
        if (z) {
            if (fragment.isHidden()) {
                return;
            }
            jVarEZ.fK().b(fragment).commitAllowingStateLoss();
        } else {
            if (fragment.isHidden()) {
                jVarEZ.fK().c(fragment).commitAllowingStateLoss();
            }
            if (fragment.getView() == null || fragment.getView().getVisibility() == 0) {
                return;
            }
            fragment.getView().setVisibility(0);
        }
    }
}
