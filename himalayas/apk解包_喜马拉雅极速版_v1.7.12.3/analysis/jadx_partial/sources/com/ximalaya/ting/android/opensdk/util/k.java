package com.ximalaya.ting.android.opensdk.util;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class k extends b {
    private static m cSD;

    public static m fr(Context context) {
        if (cSD == null) {
            cSD = new m(context, "only_use_main_process_sp");
        }
        return cSD;
    }
}
