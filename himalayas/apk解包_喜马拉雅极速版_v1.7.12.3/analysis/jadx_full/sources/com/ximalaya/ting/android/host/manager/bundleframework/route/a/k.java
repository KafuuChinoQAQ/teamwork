package com.ximalaya.ting.android.host.manager.bundleframework.route.a;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    private static volatile k caj;
    private Map<String, com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a> bVz = new HashMap();

    private k() {
    }

    public static k Va() {
        if (caj == null) {
            synchronized (k.class) {
                if (caj == null) {
                    caj = new k();
                }
            }
        }
        return caj;
    }

    public com.ximalaya.ting.android.host.manager.bundleframework.route.action.a.a Vb() {
        return this.bVz.get("funtion_action");
    }
}
