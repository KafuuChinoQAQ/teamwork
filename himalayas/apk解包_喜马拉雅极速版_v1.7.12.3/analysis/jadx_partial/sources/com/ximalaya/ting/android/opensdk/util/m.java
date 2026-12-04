package com.ximalaya.ting.android.opensdk.util;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class m extends b {
    private static m cSD;

    public m(Context context, String str) {
        super(context, str);
    }

    public m(Context context, String str, int i) {
        super(context, str, i);
    }

    public static m fr(Context context) {
        if (cSD == null) {
            cSD = new m(context, "ting_data");
        }
        return cSD;
    }

    public static m fs(Context context) {
        cSD = new m(context, "ting_data");
        return cSD;
    }
}
