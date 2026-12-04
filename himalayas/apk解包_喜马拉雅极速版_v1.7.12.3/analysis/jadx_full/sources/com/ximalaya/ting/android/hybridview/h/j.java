package com.ximalaya.ting.android.hybridview.h;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static int M(Context context, int i) {
        if (context == null) {
            return 0;
        }
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
