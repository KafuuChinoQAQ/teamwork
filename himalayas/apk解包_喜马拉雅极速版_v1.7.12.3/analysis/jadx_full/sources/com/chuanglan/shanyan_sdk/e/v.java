package com.chuanglan.shanyan_sdk.e;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class v {
    private static volatile v aJS;
    private a aJT;

    private v(Context context) {
        if (context != null) {
            context.getApplicationContext();
        }
    }

    public static v aB(Context context) {
        if (aJS == null) {
            synchronized (v.class) {
                if (aJS == null) {
                    aJS = new v(context);
                }
            }
        }
        return aJS;
    }

    public void b(a aVar) {
        this.aJT = aVar;
    }

    public a wR() {
        if (this.aJT == null) {
            this.aJT = new a.C0082a().wJ();
        }
        return this.aJT;
    }
}
