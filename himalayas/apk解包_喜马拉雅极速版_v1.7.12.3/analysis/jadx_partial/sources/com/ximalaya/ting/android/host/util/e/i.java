package com.ximalaya.ting.android.host.util.e;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    public static void a(int i, View... viewArr) {
        if (viewArr != null) {
            for (View view : viewArr) {
                if (view != null && view.getVisibility() != i) {
                    view.setVisibility(i);
                }
            }
        }
    }
}
