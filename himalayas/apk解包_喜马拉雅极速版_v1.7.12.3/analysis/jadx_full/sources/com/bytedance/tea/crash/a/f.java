package com.bytedance.tea.crash.a;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static volatile f aGh;
    private final c aGf;

    public static f au(Context context) {
        if (aGh == null) {
            synchronized (f.class) {
                if (aGh == null) {
                    aGh = new f(context);
                }
            }
        }
        return aGh;
    }

    private f(Context context) {
        this.aGf = new c(context);
    }

    public void a() {
        this.aGf.a();
    }
}
